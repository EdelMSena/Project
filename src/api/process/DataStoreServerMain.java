package api.process;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import java.io.IOException;

public class DataStoreServerMain {
    private static final int DEFAULT_PORT = 50052;

    public static void main(String[] args) throws IOException, InterruptedException {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : DEFAULT_PORT;
        Server server = ServerBuilder.forPort(port)
                .addService(new DataStorageServiceImpl(new ProcessImp()))
                .build()
                .start();
        System.out.println("Data store listening on port " + server.getPort());
        Runtime.getRuntime().addShutdownHook(new Thread(server::shutdown));
        server.awaitTermination();
    }
}
