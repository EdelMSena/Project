package api.network;

public final class Job {
    private static final String DEFAULT_OUTPUT_SUFFIX = ".out";

    private final String value;
    private final String outputPath;

    public Job(String value) {
        this(value, value + DEFAULT_OUTPUT_SUFFIX);
    }

    public Job(String value, String outputPath) {
        this.value = value;
        this.outputPath = outputPath;
    }

    public String getValue() {
        return value;
    }

    public String getOutputPath() {
        return outputPath;
    }
}