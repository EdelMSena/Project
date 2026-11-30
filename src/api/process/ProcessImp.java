package api.process;

import java.io.IOException;
import java.io.UncheckedIOException;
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
            Path path = Paths.get(read.getValue());
            String contents = new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
            return new FileReadVal(contents);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public void writeStore(StorageVal store) {
        try {
            Path path = Paths.get(store.getLocation());
            Files.write(path, store.getValue().getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}