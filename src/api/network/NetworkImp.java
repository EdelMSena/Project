package api.network;

import api.conceptual.ComputeInputData;
import api.conceptual.DataRequest;
import api.conceptual.InputDataResponse;
import api.conceptual.PrimeFactorRequest;

public class NetworkImp implements InputSource {
    private final ComputeInputData computeInputData;

    public NetworkImp(ComputeInputData computeInputData) {
        this.computeInputData = computeInputData;
    }

    @Override
    public OutputResponse submitJob(Job job) {
        try {
            if (computeInputData == null || !isValidJob(job)) {
                return new JobOutputResponse(JobStatus.FAILURE);
            }
            DataRequest request = new PrimeFactorRequest(job.getValue(), job.getOutputPath());
            InputDataResponse response = computeInputData.getSourceDetails(request, null);
            if (response == null || !response.isSuccess()) {
                return new JobOutputResponse(JobStatus.FAILURE);
            }
            return new JobOutputResponse(JobStatus.SUCCESS);
        } catch (RuntimeException e) {
            return new JobOutputResponse(JobStatus.FAILURE);
        }
    }

    private boolean isValidJob(Job job) {
        return job != null
                && !isBlank(job.getValue())
                && !isBlank(job.getOutputPath());
    }

    private boolean isBlank(String text) {
        return text == null || text.trim().isEmpty();
    }
}