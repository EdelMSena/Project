package api.conceptual;

import api.process.DataStorageKey;
import api.process.FileReadVal;
import api.process.FileStorageVal;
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
        String rawInput = loadRawInput(dataRequest.getInput());
        List<Integer> numbers = inputParser.parse(rawInput);
        List<List<PrimeFactor>> factorizations = factorAll(numbers);
        writeResults(dataRequest.getOutputLocation(), factorizations);
        return new PrimeFactorResponse(factorizations);
    }

    private String loadRawInput(String input) {
        if (inputParser.containsOnlyNumbers(input)) {
            return input;
        }
        return dataStorageKey.readStore(new FileReadVal(input)).getValue();
    }

    private List<List<PrimeFactor>> factorAll(List<Integer> numbers) {
        List<List<PrimeFactor>> factorizations = new ArrayList<>();
        for (int number : numbers) {
            factorizations.add(primeFactorizer.findPrimeFactors(number));
        }
        return factorizations;
    }

    private void writeResults(String outputLocation, List<List<PrimeFactor>> factorizations) {
        String outputText = resultFormatter.formatAll(factorizations);
        dataStorageKey.writeStore(new FileStorageVal(outputLocation, outputText));
    }
}