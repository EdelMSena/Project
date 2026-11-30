package api.process;

public interface StorageVal {
    String getValue();

    /** The file path the value is written to. */
    String getLocation();
}