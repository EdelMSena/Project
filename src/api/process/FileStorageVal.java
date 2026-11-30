package api.process;

public class FileStorageVal implements StorageVal {
    private final String location;
    private final String value;

    public FileStorageVal(String location, String value) {
        this.location = location;
        this.value = value;
    }

    @Override
    public String getLocation() {
        return location;
    }

    @Override
    public String getValue() {
        return value;
    }
}