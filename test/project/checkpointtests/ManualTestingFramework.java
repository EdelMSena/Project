package project.checkpointtests;

import api.conceptual.ComputeInputData;
import api.conceptual.ConceptualImp;
import api.network.InputSource;
import api.network.Job;
import api.network.NetworkImp;
import api.process.DataStorageKey;
import api.process.FileStorageVal;
import api.process.ProcessImp;
import api.process.ReadVal;
import api.process.StorageVal;

public class ManualTestingFramework {

    public static final String INPUT = "manualTestInput.txt";
    public static final String OUTPUT = "manualTestOutput.txt";
    private static final String DELIMITER = ",";

    public static void main(String[] args) {
        DataStorageKey dataStore = new DelimitedFileStore(new ProcessImp(), DELIMITER);
        ComputeInputData computeEngine = new ConceptualImp(dataStore);
        InputSource network = new NetworkImp(computeEngine);

        network.submitJob(new Job(INPUT, OUTPUT));
    }

    private static class DelimitedFileStore implements DataStorageKey {
        private final DataStorageKey fileStore;
        private final String delimiter;

        DelimitedFileStore(DataStorageKey fileStore, String delimiter) {
            this.fileStore = fileStore;
            this.delimiter = delimiter;
        }

        @Override
        public ReadVal readStore(ReadVal read) {
            return fileStore.readStore(read);
        }

        @Override
        public StorageVal writeStore(StorageVal store) {
            String delimitedText = store.getValue().replace("\n", delimiter);
            return fileStore.writeStore(new FileStorageVal(store.getLocation(), delimitedText));
        }
    }
}