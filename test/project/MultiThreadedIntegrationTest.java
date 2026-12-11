package project;

import api.conceptual.ConceptualImp;
import api.network.Job;
import api.network.JobStatus;
import api.network.MultiThreadedNetworkImp;
import api.network.NetworkImp;
import api.network.OutputResponse;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import api.process.ProcessImp;
import project.infrastructure.TestInMemoryDataStoreAPI;

public class MultiThreadedIntegrationTest {

    @Test
    public void testBothCoordinatorsGiveTheSameResultWithInMemoryStore() {
        // One job at a time, because the in-memory store is not thread safe
        TestInMemoryDataStoreAPI singleStore = new TestInMemoryDataStoreAPI(Arrays.asList(1));
        NetworkImp singleThreaded = new NetworkImp(new ConceptualImp(singleStore));
        TestInMemoryDataStoreAPI multiStore = new TestInMemoryDataStoreAPI(Arrays.asList(1));
        MultiThreadedNetworkImp multiThreaded =
                new MultiThreadedNetworkImp(new ConceptualImp(multiStore));

        Assertions.assertEquals(JobStatus.SUCCESS, singleThreaded.submitJob(new Job("25")).getStatus());
        Assertions.assertEquals(JobStatus.SUCCESS, multiThreaded.submitJob(new Job("25")).getStatus());

        Assertions.assertEquals(Arrays.asList("5*5"), singleStore.getOutputValues());
        Assertions.assertEquals(Arrays.asList("5*5"), multiStore.getOutputValues());
        multiThreaded.shutdown();
    }

    @Test
    public void testSubmitJobsKeepsResultsInJobOrder(@TempDir Path tempDir) throws IOException {
        Path input = tempDir.resolve("input.txt");
        Files.write(input, "1,15,10,5,2,3,8".getBytes());
        Path firstOutput = tempDir.resolve("first.out");
        Path thirdOutput = tempDir.resolve("third.out");
        MultiThreadedNetworkImp network =
                new MultiThreadedNetworkImp(new ConceptualImp(new ProcessImp()));

        List<OutputResponse> responses = network.submitJobs(Arrays.asList(
                new Job(input.toString(), firstOutput.toString(), ","),
                new Job(" ", tempDir.resolve("second.out").toString(), ","),   // invalid on purpose
                new Job(input.toString(), thirdOutput.toString(), ";")));

        Assertions.assertEquals(JobStatus.SUCCESS, responses.get(0).getStatus());
        Assertions.assertEquals(JobStatus.FAILURE, responses.get(1).getStatus());
        Assertions.assertEquals(JobStatus.SUCCESS, responses.get(2).getStatus());
        Assertions.assertEquals("1,3*5,2*5,5,2,3,2*2*2",
                new String(Files.readAllBytes(firstOutput)));
        Assertions.assertEquals("1;3*5;2*5;5;2;3;2*2*2",
                new String(Files.readAllBytes(thirdOutput)));
        network.shutdown();
    }
}