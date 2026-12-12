package client;

import api.generated.ComputeServiceGrpc;
import api.generated.JobRequest;
import api.generated.JobResponse;
import api.generated.ResultStatus;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.StatusRuntimeException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class ComputeClient {
    private static final String DEFAULT_HOST = "localhost";
    private static final int DEFAULT_PORT = 50051;
    private static final long TIMEOUT_SECONDS = 60;
    private static final String CHOICE_TYPE_NUMBERS = "1";
    private static final String CHOICE_USE_FILE = "2";

    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : DEFAULT_HOST;
        int port = args.length > 1 ? parsePort(args[1]) : DEFAULT_PORT;
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress(host, port).usePlaintext().build();
        try {
            JobRequest request = promptForJob(new Scanner(System.in));
            if (request != null) {
                submit(channel, request);
            }
        } finally {
            channel.shutdown();
        }
    }

    private static int parsePort(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("'" + text + "' is not a port number; using " + DEFAULT_PORT);
            return DEFAULT_PORT;
        }
    }

    private static JobRequest promptForJob(Scanner scanner) {
        String input = promptForInput(scanner);
        if (input == null) {
            return null;
        }
        String outputPath = ask(scanner, "Output file: ");
        if (outputPath.isEmpty()) {
            System.out.println("An output file is required.");
            return null;
        }
        String delimiter = ask(scanner, "Delimiter for the output (press Enter for ','): ");
        return JobRequest.newBuilder()
                .setValue(input)
                .setOutputPath(outputPath)
                .setDelimiter(delimiter)
                .build();
    }

    private static String promptForInput(Scanner scanner) {
        String choice = ask(scanner, "Enter 1 to type numbers, or 2 to use a file of numbers: ");
        if (CHOICE_TYPE_NUMBERS.equals(choice)) {
            return ask(scanner, "Numbers (separated by commas or spaces): ");
        }
        if (CHOICE_USE_FILE.equals(choice)) {
            return readNumbersFile(ask(scanner, "Input file: "));
        }
        System.out.println("Please enter 1 or 2.");
        return null;
    }

    private static String readNumbersFile(String path) {
        try {
            return new String(Files.readAllBytes(Paths.get(path)), StandardCharsets.UTF_8);
        } catch (IOException | RuntimeException e) {
            System.out.println("Could not read the file '" + path + "'.");
            return null;
        }
    }

    private static String ask(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.hasNextLine() ? scanner.nextLine().trim() : "";
    }

    private static void submit(ManagedChannel channel, JobRequest request) {
        try {
            JobResponse response = ComputeServiceGrpc.newBlockingStub(channel)
                    .withDeadlineAfter(TIMEOUT_SECONDS, TimeUnit.SECONDS)
                    .submitJob(request);
            if (response.getStatus() == ResultStatus.SUCCESS) {
                System.out.println("Job complete: SUCCESS. Results are in "
                        + request.getOutputPath() + " (on the data store's machine).");
            } else {
                System.out.println("Job complete: FAILED. Check the numbers and the file names.");
            }
        } catch (StatusRuntimeException e) {
            System.out.println("Could not reach the compute server: " + e.getStatus().getCode());
        }
    }
}