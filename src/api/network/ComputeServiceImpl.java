package api.network;

import api.generated.ComputeServiceGrpc;
import api.generated.JobRequest;
import api.generated.JobResponse;
import api.generated.ResultStatus;
import io.grpc.stub.StreamObserver;

public class ComputeServiceImpl extends ComputeServiceGrpc.ComputeServiceImplBase {
    private final InputSource inputSource;

    public ComputeServiceImpl(InputSource inputSource) {
        this.inputSource = inputSource;
    }

    @Override
    public void submitJob(JobRequest request, StreamObserver<JobResponse> responseObserver) {
        ResultStatus status;
        try {
            status = runJob(request);
        } catch (RuntimeException e) {
            status = ResultStatus.FAILURE;
        }
        try {
            responseObserver.onNext(JobResponse.newBuilder().setStatus(status).build());
            responseObserver.onCompleted();
        } catch (RuntimeException e) {
            //also something
        }
    }

    private ResultStatus runJob(JobRequest request) {
        if (inputSource == null) {
            return ResultStatus.FAILURE;
        }
        OutputResponse response = inputSource.submitJob(toJob(request));
        boolean succeeded = response != null && response.getStatus() == JobStatus.SUCCESS;
        return succeeded ? ResultStatus.SUCCESS : ResultStatus.FAILURE;
    }

    private Job toJob(JobRequest request) {
        if (request.getDelimiter().isEmpty()) {
            return new Job(request.getValue(), request.getOutputPath());
        }
        return new Job(request.getValue(), request.getOutputPath(), request.getDelimiter());
    }
}
