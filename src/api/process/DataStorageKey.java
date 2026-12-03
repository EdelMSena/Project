package api.process;

import project.annotations.ProcessAPI;

@ProcessAPI
public interface DataStorageKey {
    ReadVal readStore(ReadVal read);
    void writeStore(StorageVal store);
}