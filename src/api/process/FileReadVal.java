package api.process;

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