package api.network;

import api.conceptual.ComputeInputData;
import api.conceptual.DataRequest;
import api.conceptual.InputDataResponse;
import api.conceptual.PrimeFactorRequest;

public abstract class AbstractNetworkImp {
    private final ComputeInputData computeInputData;

    protected AbstractNetworkImp(ComputeInputData computeInputData) {
        this.computeInputData = computeInputData;
    }

    protected OutputResponse runJob(Job job) {
        try {
            if (computeInputData == null || !isValidJob(job)) {
                return failed();
            }
            DataRequest request = new PrimeFactorRequest(
                    job.getValue(), job.getOutputPath(), job.getDelimiter());
            InputDataResponse response = computeInputData.getSourceDetails(request, null);
            if (response == null || !response.isSuccess()) {
                return failed();
            }
            return new JobOutputResponse(JobStatus.SUCCESS);
        } catch (RuntimeException e) {
            return failed();
        }
    }

    protected OutputResponse failed() {
        return new JobOutputResponse(JobStatus.FAILURE);
    }

    private boolean isValidJob(Job job) {
        return job != null
                && !isBlank(job.getValue())
                && !isBlank(job.getOutputPath())
                && !isBlank(job.getDelimiter());
    }

    private boolean isBlank(String text) {
        return text == null || text.trim().isEmpty();
    }
}
