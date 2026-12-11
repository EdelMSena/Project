package api.network;

public final class Job {
    private static final String DEFAULT_OUTPUT_SUFFIX = ".out";
    private static final String DEFAULT_DELIMITER = ",";

    private final String value;
    private final String outputPath;
    private final String delimiter;

    public Job(String value) {
        this(value, value + DEFAULT_OUTPUT_SUFFIX);
    }

    public Job(String value, String outputPath) {
        this(value, outputPath, DEFAULT_DELIMITER);
    }

    public Job(String value, String outputPath, String delimiter) {
        this.value = value;
        this.outputPath = outputPath;
        this.delimiter = delimiter;
    }

    public String getValue() {
        return value;
    }

    public String getOutputPath() {
        return outputPath;
    }

    public String getDelimiter() {
        return delimiter;
    }
}