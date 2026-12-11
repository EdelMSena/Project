package api.network;

import api.conceptual.ComputeInputData;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

public class MultiThreadedNetworkImp extends AbstractNetworkImp implements InputSource {

    public static final int MAX_THREADS = 8;

    private final ExecutorService threadPool;

    public MultiThreadedNetworkImp(ComputeInputData computeInputData) {
        super(computeInputData);
        this.threadPool = Executors.newFixedThreadPool(MAX_THREADS, MultiThreadedNetworkImp::newDaemonThread);
    }

    @Override
    public OutputResponse submitJob(Job job) {
        return resultOf(submitToPool(job));
    }

    public List<OutputResponse> submitJobs(List<Job> jobs) {
        List<OutputResponse> responses = new ArrayList<>();
        if (jobs == null) {
            return responses;
        }
        List<Future<OutputResponse>> futures = new ArrayList<>();
        for (Job job : jobs) {
            futures.add(submitToPool(job));
        }
        for (Future<OutputResponse> future : futures) {
            responses.add(resultOf(future));
        }
        return responses;
    }

    public void shutdown() {
        threadPool.shutdown();
    }

    private Future<OutputResponse> submitToPool(Job job) {
        try {
            return threadPool.submit(() -> runJob(job));
        } catch (RejectedExecutionException e) {
            return null;
        }
    }

    private OutputResponse resultOf(Future<OutputResponse> future) {
        if (future == null) {
            return failed();
        }
        try {
            return future.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return failed();
        } catch (ExecutionException e) {
            return failed();
        }
    }

    private static Thread newDaemonThread(Runnable task) {
        Thread thread = new Thread(task);
        thread.setDaemon(true);
        return thread;
    }
}