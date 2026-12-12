package project;

import api.conceptual.ConceptualImp;
import api.generated.ComputeServiceGrpc;
import api.generated.JobRequest;
import api.generated.ResultStatus;
import api.network.ComputeServiceImpl;
import api.network.InputSource;
import api.network.NetworkImp;
import api.process.DataStorageServiceImpl;
import api.process.GrpcDataStorageClient;
import api.process.ProcessImp;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class GrpcEndToEndTest {
    private Server dataStoreServer;
    private Server computeServer;
    private ManagedChannel storageChannel;
    private ManagedChannel clientChannel;

    @BeforeEach
    public void startAllThreeLayers() throws IOException {
        dataStoreServer = ServerBuilder.forPort(0)
                .addService(new DataStorageServiceImpl(new ProcessImp()))
                .build().start();
        storageChannel = ManagedChannelBuilder
                .forAddress("localhost", dataStoreServer.getPort()).usePlaintext().build();
        InputSource coordinator =
                new NetworkImp(new ConceptualImp(new GrpcDataStorageClient(storageChannel)));
        computeServer = ServerBuilder.forPort(0)
                .addService(new ComputeServiceImpl(coordinator))
                .build().start();
        clientChannel = ManagedChannelBuilder
                .forAddress("localhost", computeServer.getPort()).usePlaintext().build();
    }

    @AfterEach
    public void stopAllThreeLayers() {
        clientChannel.shutdownNow();
        computeServer.shutdownNow();
        storageChannel.shutdownNow();
        dataStoreServer.shutdownNow();
    }

    @Test
    public void testFileInputAndFileOutputWithCustomDelimiter(@TempDir Path tempDir) throws IOException {
        Path input = tempDir.resolve("input.txt");
        Path output = tempDir.resolve("output.txt");
        Files.write(input, "1,15,10,5,2,3,8".getBytes());

        Assertions.assertEquals(ResultStatus.SUCCESS,
                submit(input.toString(), output.toString(), ";"));
        Assertions.assertEquals("1;3*5;2*5;5;2;3;2*2*2", new String(Files.readAllBytes(output)));
    }

    @Test
    public void testTypedNumbersUseTheDefaultDelimiter(@TempDir Path tempDir) throws IOException {
        Path output = tempDir.resolve("output.txt");

        Assertions.assertEquals(ResultStatus.SUCCESS, submit("360,7", output.toString(), ""));
        Assertions.assertEquals("2*2*2*3*3*5,7", new String(Files.readAllBytes(output)));
    }

    @Test
    public void testMissingInputFileGivesFailureNotAnException(@TempDir Path tempDir) {
        Path output = tempDir.resolve("output.txt");

        Assertions.assertEquals(ResultStatus.FAILURE,
                submit(tempDir.resolve("no-such-file.txt").toString(), output.toString(), ""));
        Assertions.assertFalse(Files.exists(output));
    }

    @Test
    public void testBlankOutputPathGivesFailure() {
        Assertions.assertEquals(ResultStatus.FAILURE, submit("25", " ", ""));
    }

    @Test
    public void testDataStoreBeingDownGivesFailure(@TempDir Path tempDir) throws InterruptedException {
        dataStoreServer.shutdownNow().awaitTermination();

        Assertions.assertEquals(ResultStatus.FAILURE,
                submit("25", tempDir.resolve("output.txt").toString(), ""));
    }

    private ResultStatus submit(String value, String outputPath, String delimiter) {
        JobRequest request = JobRequest.newBuilder()
                .setValue(value)
                .setOutputPath(outputPath)
                .setDelimiter(delimiter)
                .build();
        return ComputeServiceGrpc.newBlockingStub(clientChannel).submitJob(request).getStatus();
    }
}
