package api.network;

public final class Job {
    private static final String DEFAULT_OUTPUT_SUFFIX = ".out";

    private final String inputPath;
    private final String outputPath;

    /** Writes results next to the input file, with ".out" added to its name. */
    public Job(String inputPath) {
        this(inputPath, inputPath + DEFAULT_OUTPUT_SUFFIX);
    }

    public Job(String inputPath, String outputPath) {
        this.inputPath = inputPath;
        this.outputPath = outputPath;
    }

    /** Location the integers are read from. */
    public String getInputPath() {
        return inputPath;
    }

    /** Location the results are written to. */
    public String getOutputPath() {
        return outputPath;
    }
}