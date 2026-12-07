package project;

import api.conceptual.ConceptualImp;
import api.network.Job;
import api.network.JobStatus;
import api.network.NetworkImp;
import api.process.DataStorageKey;
import api.process.ReadVal;
import api.process.StorageVal;
import java.util.Arrays;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import project.infrastructure.TestInMemoryDataStoreAPI;

public class ExceptionHandlingIntegrationTest {

    @Test
    public void testExceptionWhileReadingBecomesFailureStatus() {
        NetworkImp network = new NetworkImp(new ConceptualImp(storeThatThrows()));

        Assertions.assertDoesNotThrow(() -> network.submitJob(new Job("input.txt")));
        Assertions.assertEquals(JobStatus.FAILURE, network.submitJob(new Job("input.txt")).getStatus());
    }

    @Test
    public void testExceptionWhileWritingBecomesFailureStatus() {
        NetworkImp network = new NetworkImp(new ConceptualImp(storeThatThrows()));

        Assertions.assertDoesNotThrow(() -> network.submitJob(new Job("25")));
        Assertions.assertEquals(JobStatus.FAILURE, network.submitJob(new Job("25")).getStatus());
    }

    @Test
    public void testFailedStoreOperationsBecomeFailureStatus() {
        NetworkImp network = new NetworkImp(new ConceptualImp(storeThatReturnsNull()));

        Assertions.assertEquals(JobStatus.FAILURE, network.submitJob(new Job("input.txt")).getStatus());
        Assertions.assertEquals(JobStatus.FAILURE, network.submitJob(new Job("25")).getStatus());
    }

    @Test
    public void testExceptionInComputationBecomesFailureStatus() {
        NetworkImp network = new NetworkImp(
                new ConceptualImp(new TestInMemoryDataStoreAPI(Arrays.asList(1))));

        Assertions.assertEquals(JobStatus.FAILURE,
                network.submitJob(new Job("99999999999")).getStatus());
    }

    private DataStorageKey storeThatThrows() {
        return new DataStorageKey() {
            @Override
            public ReadVal readStore(ReadVal read) {
                throw new IllegalStateException("simulated read failure");
            }

            @Override
            public StorageVal writeStore(StorageVal store) {
                throw new IllegalStateException("simulated write failure");
            }
        };
    }

    private DataStorageKey storeThatReturnsNull() {
        return new DataStorageKey() {
            @Override
            public ReadVal readStore(ReadVal read) {
                return null;
            }

            @Override
            public StorageVal writeStore(StorageVal store) {
                return null;
            }
        };
    }
}