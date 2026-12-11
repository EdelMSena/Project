package api.network;

import api.conceptual.ComputeInputData;

public class NetworkImp extends AbstractNetworkImp implements InputSource {

    public NetworkImp(ComputeInputData computeInputData) {
        super(computeInputData);
    }

    @Override
    public OutputResponse submitJob(Job job) {
        return runJob(job);
    }
}