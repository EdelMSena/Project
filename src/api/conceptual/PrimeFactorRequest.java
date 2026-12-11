package api.conceptual;

public class PrimeFactorRequest implements DataRequest {
    private final String input;
    private final String outputLocation;
    private final String delimiter;

    public PrimeFactorRequest(String input, String outputLocation, String delimiter) {
        this.input = input;
        this.outputLocation = outputLocation;
        this.delimiter = delimiter;
    }

    @Override
    public String getInput() {
        return input;
    }

    @Override
    public String getOutputLocation() {
        return outputLocation;
    }

    @Override
    public String getDelimiter() {
        return delimiter;
    }
}