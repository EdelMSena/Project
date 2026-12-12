package api.network;

import api.conceptual.ConceptualImp;
import api.process.DataStorageKey;
import api.process.GrpcDataStorageClient;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import java.io.IOException;

public class ComputeServerMain {
    private static final int DEFAULT_PORT = 50051;
    private static final String DEFAULT_STORAGE_HOST = "localhost";
    private static final int DEFAULT_STORAGE_PORT = 50052;

    public static void main(String[] args) throws IOException, InterruptedException {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : DEFAULT_PORT;
        String storageHost = args.length > 1 ? args[1] : DEFAULT_STORAGE_HOST;
        int storagePort = args.length > 2 ? Integer.parseInt(args[2]) : DEFAULT_STORAGE_PORT;

        ManagedChannel storageChannel = ManagedChannelBuilder
                .forAddress(storageHost, storagePort).usePlaintext().build();
        DataStorageKey dataStore = new GrpcDataStorageClient(storageChannel);
        InputSource coordinator = new MultiThreadedNetworkImp(new ConceptualImp(dataStore));

        Server server = ServerBuilder.forPort(port)
                .addService(new ComputeServiceImpl(coordinator))
                .build()
                .start();
        System.out.println("Compute server listening on port " + server.getPort()
                + ", data store at " + storageHost + ":" + storagePort);
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            server.shutdown();
            storageChannel.shutdown();
        }));
        server.awaitTermination();
    }
}