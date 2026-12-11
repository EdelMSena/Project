package project.checkpointtests;

import api.conceptual.ComputeInputData;
import api.conceptual.ConceptualImp;
import api.network.InputSource;
import api.network.Job;
import api.network.NetworkImp;
import api.process.DataStorageKey;
import api.process.ProcessImp;

public class ManualTestingFramework {

    public static final String INPUT = "manualTestInput.txt";
    public static final String OUTPUT = "manualTestOutput.txt";
    private static final String DELIMITER = ",";

    public static void main(String[] args) {
        DataStorageKey dataStore = new ProcessImp();
        ComputeInputData computeEngine = new ConceptualImp(dataStore);
        InputSource network = new NetworkImp(computeEngine);

        network.submitJob(new Job(INPUT, OUTPUT, DELIMITER));
    }
}