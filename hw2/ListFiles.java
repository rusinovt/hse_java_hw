import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class ListFiles {
    public static void main(String[] args) throws IOException {
        long total = 0;

        try (Stream<Path> paths = Files.list(Path.of(args[0]))) {
            for (Path path : paths.toList()) {
                if (Files.isRegularFile(path)) {
                    long size = Files.size(path);
                    System.out.println(path.getFileName() + ": " + size + " байт");
                    total += size;
                }
            }
        }

        System.out.println("Всего: " + total + " байт");
    }
}
