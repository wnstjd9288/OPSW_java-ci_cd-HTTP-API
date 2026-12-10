package example;

import java.io.IOException;

public class ServerMain {
    public static void main(String[] args) throws IOException {
        StudentServer server = new StudentServer(8080);
        Runtime.getRuntime().addShutdownHook(new Thread(server::close));
        System.out.println("Listening on " + server.baseUri().resolve("/hello"));
    }
}