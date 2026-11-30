package api.network;

public final class Job {
    private static final String DEFAULT_OUTPUT_SUFFIX = ".out";

    private final String inputPath;
    private final String outputPath;

    public Job(String inputPath) {
        this(inputPath, inputPath + DEFAULT_OUTPUT_SUFFIX);
    }

    public Job(String inputPath, String outputPath) {
        this.inputPath = inputPath;
        this.outputPath = outputPath;
    }

    public String getInputPath() {
        return inputPath;
    }

    public String getOutputPath() {
        return outputPath;
    }
}