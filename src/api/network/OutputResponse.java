package api.network;

public interface OutputResponse {

    /** Whether the job completed successfully. */
    JobStatus getStatus();
}