package api.process;

/**
 * Used for reads. As a request, the value is the file path to read.
 * As a response, the value is the text contents of that file.
 */
public class FileReadVal implements ReadVal {
    private final String value;

    public FileReadVal(String value) {
        this.value = value;
    }

    @Override
    public String getValue() {
        return value;
    }
}