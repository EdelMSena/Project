package api.process;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ProcessImp implements DataStorageKey {

    public ProcessImp() {

    }

    @Override
    public ReadVal readStore(ReadVal read) {
        try {
            if (!isValidReadRequest(read)) {
                return null;
            }
            Path path = Paths.get(read.getValue());
            String contents = new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
            return new FileReadVal(contents);
        } catch (IOException e) {
            return null;
        } catch (RuntimeException e) {
            return null;
        }
    }

    @Override
    public StorageVal writeStore(StorageVal store) {
        try {
            if (!isValidWriteRequest(store)) {
                return null;
            }
            Path path = Paths.get(store.getLocation());
            Files.write(path, store.getValue().getBytes(StandardCharsets.UTF_8));
            return store;
        } catch (IOException e) {
            return null;
        } catch (RuntimeException e) {
            return null;
        }
    }

    private boolean isValidReadRequest(ReadVal read) {
        if (read == null || isBlank(read.getValue())) {
            return false;
        }
        Path path = Paths.get(read.getValue());
        return Files.isRegularFile(path) && Files.isReadable(path);
    }

    private boolean isValidWriteRequest(StorageVal store) {
        if (store == null || store.getValue() == null || isBlank(store.getLocation())) {
            return false;
        }
        Path path = Paths.get(store.getLocation());
        Path parentFolder = path.toAbsolutePath().getParent();
        return !Files.isDirectory(path) && (parentFolder == null || Files.isDirectory(parentFolder));
    }

    private boolean isBlank(String text) {
        return text == null || text.trim().isEmpty();
    }
}