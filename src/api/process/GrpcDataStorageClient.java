package api.process;

import api.generated.DataStorageServiceGrpc;
import api.generated.ReadRequest;
import api.generated.ReadResponse;
import api.generated.WriteRequest;
import api.generated.WriteResponse;
import io.grpc.Channel;
import java.util.concurrent.TimeUnit;

public class GrpcDataStorageClient implements DataStorageKey {
    private static final long TIMEOUT_SECONDS = 10;

    private final DataStorageServiceGrpc.DataStorageServiceBlockingStub stub;

    public GrpcDataStorageClient(Channel channel) {
        this.stub = channel == null ? null : DataStorageServiceGrpc.newBlockingStub(channel);
    }

    @Override
    public ReadVal readStore(ReadVal read) {
        try {
            if (stub == null || read == null || read.getValue() == null) {
                return null;
            }
            ReadRequest request = ReadRequest.newBuilder().setLocation(read.getValue()).build();
            ReadResponse response = withDeadline().read(request);
            return response.getSuccess() ? new FileReadVal(response.getContents()) : null;
        } catch (RuntimeException e) {
            return null;
        }
    }

    @Override
    public StorageVal writeStore(StorageVal store) {
        try {
            if (stub == null || store == null
                    || store.getLocation() == null || store.getValue() == null) {
                return null;
            }
            WriteRequest request = WriteRequest.newBuilder()
                    .setLocation(store.getLocation())
                    .setContents(store.getValue())
                    .build();
            WriteResponse response = withDeadline().write(request);
            return response.getSuccess() ? store : null;
        } catch (RuntimeException e) {
            return null;
        }
    }

    private DataStorageServiceGrpc.DataStorageServiceBlockingStub withDeadline() {
        return stub.withDeadlineAfter(TIMEOUT_SECONDS, TimeUnit.SECONDS);
    }
}