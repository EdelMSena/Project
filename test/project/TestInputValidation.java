package project;

import api.conceptual.ConceptualImp;
import api.conceptual.PrimeFactorRequest;
import api.network.Job;
import api.network.JobStatus;
import api.network.NetworkImp;
import api.process.FileStorageVal;
import api.process.ProcessImp;
import java.util.Arrays;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import project.infrastructure.TestInMemoryDataStoreAPI;

public class TestInputValidation {

    private final ProcessImp processImp = new ProcessImp();
    private final NetworkImp networkImp = new NetworkImp(new ConceptualImp(processImp));
    private final ConceptualImp conceptualImp =
            new ConceptualImp(new TestInMemoryDataStoreAPI(Arrays.asList(1)));

    @Test
    public void testNullJobIsRejected() {
        Assertions.assertEquals(JobStatus.FAILURE, networkImp.submitJob(null).getStatus());
    }

    @Test
    public void testBlankJobValueIsRejected() {
        Assertions.assertEquals(JobStatus.FAILURE,
                networkImp.submitJob(new Job(" ", "out.txt")).getStatus());
    }

    @Test
    public void testBlankOutputPathIsRejected() {
        Assertions.assertEquals(JobStatus.FAILURE,
                networkImp.submitJob(new Job("25", " ")).getStatus());
    }

    @Test
    public void testValidJobIsAccepted() {
        NetworkImp network = new NetworkImp(
                new ConceptualImp(new TestInMemoryDataStoreAPI(Arrays.asList(1))));
        Assertions.assertEquals(JobStatus.SUCCESS, network.submitJob(new Job("25")).getStatus());
    }

    // ---- computation component (ConceptualImp) ----

    @Test
    public void testNullRequestIsRejected() {
        Assertions.assertFalse(conceptualImp.getSourceDetails(null, null).isSuccess());
    }

    @Test
    public void testBlankInputIsRejected() {
        Assertions.assertFalse(conceptualImp
                .getSourceDetails(new PrimeFactorRequest(" ", "out.txt", ","), null).isSuccess());    }

    @Test
    public void testZeroIsRejected() {
        Assertions.assertFalse(conceptualImp
                .getSourceDetails(new PrimeFactorRequest("0", "out.txt", ","), null).isSuccess());    }

    // ---- data storage component (ProcessImp) ----

    @Test
    public void testReadOfNullRequestReturnsNull() {
        Assertions.assertNull(processImp.readStore(null));
    }

    @Test
    public void testReadOfMissingFileReturnsNull() {
        Assertions.assertNull(processImp.readStore(() -> "no-such-file.txt"));
    }

    @Test
    public void testWriteOfNullRequestReturnsNull() {
        Assertions.assertNull(processImp.writeStore(null));
    }

    @Test
    public void testWriteIntoMissingFolderReturnsNull() {
        Assertions.assertNull(
                processImp.writeStore(new FileStorageVal("no-such-folder/out.txt", "text")));
    }
}