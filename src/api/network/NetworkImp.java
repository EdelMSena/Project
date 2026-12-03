package api.network;

import api.conceptual.ComputeInputData;
import api.conceptual.DataRequest;
import api.conceptual.PrimeFactorRequest;

public class NetworkImp implements InputSource {
    private final ComputeInputData computeInputData;

    public NetworkImp(ComputeInputData computeInputData) {
        this.computeInputData = computeInputData;
    }

    @Override
    public OutputResponse submitJob(Job job) {
        DataRequest request = new PrimeFactorRequest(job.getValue(), job.getOutputPath());
        // The FactorsLoading parameter is not needed by this computation.
        computeInputData.getSourceDetails(request, null);
        return new JobOutputResponse(JobStatus.SUCCESS);
    }
}