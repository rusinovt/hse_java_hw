import java.io.*;
import java.net.InetSocketAddress;
import java.nio.channels.Channels;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;

public class NioEchoServer {
    public static void main(String[] args) throws IOException {
        int port = args.length == 0 ? 8080 : Integer.parseInt(args[0]);

        try (ServerSocketChannel server = ServerSocketChannel.open()) {
            server.bind(new InetSocketAddress(port));
            System.out.println("Server started: " + port);

            while (true) {
                try (SocketChannel client = server.accept();
                     BufferedReader in = new BufferedReader(Channels.newReader(client, StandardCharsets.UTF_8));
                     PrintWriter out = new PrintWriter(Channels.newWriter(client, StandardCharsets.UTF_8), true)) {
                    String text;
                    while ((text = in.readLine()) != null) {
                        out.println(text.toUpperCase());
                    }
                }
            }
        }
    }
}
