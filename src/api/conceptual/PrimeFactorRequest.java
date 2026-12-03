package api.conceptual;

public class PrimeFactorRequest implements DataRequest {
    private final String input;
    private final String outputLocation;

    public PrimeFactorRequest(String input, String outputLocation) {
        this.input = input;
        this.outputLocation = outputLocation;
    }

    @Override
    public String getInput() {
        return input;
    }

    @Override
    public String getOutputLocation() {
        return outputLocation;
    }
}