package api.process;

import api.generated.DataStorageServiceGrpc;
import api.generated.ReadRequest;
import api.generated.ReadResponse;
import api.generated.WriteRequest;
import api.generated.WriteResponse;
import io.grpc.stub.StreamObserver;

public class DataStorageServiceImpl extends DataStorageServiceGrpc.DataStorageServiceImplBase {
    private final DataStorageKey dataStore;

    public DataStorageServiceImpl(DataStorageKey dataStore) {
        this.dataStore = dataStore;
    }

    @Override
    public void read(ReadRequest request, StreamObserver<ReadResponse> responseObserver) {
        ReadResponse.Builder response = ReadResponse.newBuilder().setSuccess(false);
        try {
            ReadVal result = dataStore.readStore(new FileReadVal(request.getLocation()));
            if (result != null && result.getValue() != null) {
                response.setSuccess(true).setContents(result.getValue());
            }
        } catch (RuntimeException e) {
            response.setSuccess(false);
        }
        send(responseObserver, response.build());
    }

    @Override
    public void write(WriteRequest request, StreamObserver<WriteResponse> responseObserver) {
        boolean success = false;
        try {
            success = dataStore.writeStore(
                    new FileStorageVal(request.getLocation(), request.getContents())) != null;
        } catch (RuntimeException e) {
            success = false;
        }
        send(responseObserver, WriteResponse.newBuilder().setSuccess(success).build());
    }

    private <T> void send(StreamObserver<T> responseObserver, T response) {
        try {
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        } catch (RuntimeException e) {
            //something
        }
    }
}