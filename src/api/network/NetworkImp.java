package api.network;

import api.conceptual.ComputeInputData;
import api.conceptual.InputDataResponse;
import api.conceptual.PrimeFactorRequest;
import api.process.DataStorageKey;
import api.process.FileReadVal;
import api.process.FileStorageVal;
import java.util.List;

/** Coordination component: reads the input, computes, and writes the output. */
public class NetworkImp implements InputSource {
    private final ComputeInputData computeInputData;
    private final DataStorageKey dataStorage;
    private final InputParser inputParser = new InputParser();
    private final ResultFormatter resultFormatter = new ResultFormatter();

    public NetworkImp(ComputeInputData computeInputData) {
        this.computeInputData = computeInputData;
        this.dataStorage = dataStorage;
    }

    @Override
    public OutputResponse submitJob(Job job) {
        List<Integer> numbers = readNumbers(job.getInputPath());
        String outputText = computeOutputText(numbers);
        writeOutput(job.getOutputPath(), outputText);
        return new JobOutputResponse(JobStatus.SUCCESS);
    }

    /** Asks the data storage component for the file contents and parses them. */
    private List<Integer> readNumbers(String inputPath) {
        String rawInput = dataStorage.readStore(new FileReadVal(inputPath)).getValue();
        return inputParser.parse(rawInput);
    }

    /** Passes the numbers to the computation component and formats its answer. */
    private String computeOutputText(List<Integer> numbers) {
        // The FactorsLoading parameter is not needed by this computation.
        InputDataResponse response =
                computeInputData.getSourceDetails(new PrimeFactorRequest(numbers), null);
        return resultFormatter.formatAll(response.getFactorizations());
    }

    /** Asks the data storage component to write the results. */
    private void writeOutput(String outputPath, String outputText) {
        dataStorage.writeStore(new FileStorageVal(outputPath, outputText));
    }
}