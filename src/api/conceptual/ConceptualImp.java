package api.conceptual;

import api.process.DataStorageKey;
import api.process.FileReadVal;
import api.process.FileStorageVal;
import api.process.ReadVal;
import java.util.ArrayList;
import java.util.List;

public class ConceptualImp implements ComputeInputData {
    private final DataStorageKey dataStorageKey;
    private final PrimeFactorizer primeFactorizer = new PrimeFactorizer();
    private final InputParser inputParser = new InputParser();
    private final ResultFormatter resultFormatter = new ResultFormatter();

    public ConceptualImp(DataStorageKey dataStorageKey) {
        this.dataStorageKey = dataStorageKey;
    }

    @Override
    public InputDataResponse getSourceDetails(
            DataRequest dataRequest,
            FactorsLoading factors) {
        try {
            if (dataStorageKey == null || !isValidRequest(dataRequest)) {
                return PrimeFactorResponse.failure();
            }
            String rawInput = loadRawInput(dataRequest.getInput());
            if (rawInput == null) {
                return PrimeFactorResponse.failure();
            }
            List<Integer> numbers = inputParser.parse(rawInput);
            List<List<PrimeFactor>> factorizations = factorAll(numbers);
            if (!writeResults(dataRequest.getOutputLocation(), dataRequest.getDelimiter(), factorizations)) {
                return PrimeFactorResponse.failure();
            }
            return new PrimeFactorResponse(factorizations);
        } catch (RuntimeException e) {
            return PrimeFactorResponse.failure();
        }
    }

    private boolean isValidRequest(DataRequest dataRequest) {
        return dataRequest != null
                && !isBlank(dataRequest.getInput())
                && !isBlank(dataRequest.getOutputLocation())
                && !isBlank(dataRequest.getDelimiter());
    }

    private boolean isBlank(String text) {
        return text == null || text.trim().isEmpty();
    }

    private String loadRawInput(String input) {
        if (inputParser.containsOnlyNumbers(input)) {
            return input;
        }
        ReadVal read = dataStorageKey.readStore(new FileReadVal(input));
        return read == null ? null : read.getValue();
    }

    private List<List<PrimeFactor>> factorAll(List<Integer> numbers) {
        List<List<PrimeFactor>> factorizations = new ArrayList<>();
        for (int number : numbers) {
            factorizations.add(primeFactorizer.findPrimeFactors(number));
        }
        return factorizations;
    }

    private boolean writeResults(
            String outputLocation,
            String delimiter,
            List<List<PrimeFactor>> factorizations) {
        String outputText = resultFormatter.formatAll(factorizations, delimiter);
        return dataStorageKey.writeStore(new FileStorageVal(outputLocation, outputText)) != null;
    }
}