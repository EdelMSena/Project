package api.network;

public class JobOutputResponse implements OutputResponse {
    private final JobStatus status;

    public JobOutputResponse(JobStatus status) {
        this.status = status;
    }

    @Override
    public JobStatus getStatus() {
        return status;
    }
}