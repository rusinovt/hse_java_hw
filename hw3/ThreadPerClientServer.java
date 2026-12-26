import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPerClientServer {
    private static void handle(Socket client) {
        try (client;
             BufferedReader input = new BufferedReader(
                     new InputStreamReader(client.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter output = new PrintWriter(
                     new OutputStreamWriter(client.getOutputStream(), StandardCharsets.UTF_8), true)) {
            output.println("Connected");
            String line;
            while ((line = input.readLine()) != null) {
                output.println(line);
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    public static void main(String[] args) throws IOException {
        int port = args.length == 0 ? 8080 : Integer.parseInt(args[0]);
        ExecutorService pool = Executors.newFixedThreadPool(2);

        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Server started: " + port);
            while (true) {
                Socket client = server.accept();
                pool.submit(() -> handle(client));
            }
        } finally {
            pool.shutdown();
        }
    }
}

// Клиенты A и B обслуживаются сразу, а клиент C ждёт в очереди.
// После отключения A освободившийся поток начинает обслуживать C,
// поскольку размер пула ограничен двумя потоками.