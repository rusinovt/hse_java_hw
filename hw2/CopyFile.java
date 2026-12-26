import java.io.*;
import java.nio.file.Path;

public class CopyFile {
    private static long copy(Path source, Path destination, boolean buffered) throws IOException {
        long start = System.nanoTime();
        try (InputStream input = buffered
                ? new BufferedInputStream(new FileInputStream(source.toFile()))
                : new FileInputStream(source.toFile());
             OutputStream output = buffered
                ? new BufferedOutputStream(new FileOutputStream(destination.toFile()))
                : new FileOutputStream(destination.toFile())) {
            int b;
            while ((b = input.read()) != -1) {
                output.write(b);
            }
        }
        return System.nanoTime() - start;
    }

    public static void main(String[] args) throws IOException {
        Path source = Path.of(args[0]);
        long normal = copy(source, Path.of(args[1]), false);
        long buffered = copy(source, Path.of(args[2]), true);

        System.out.printf("Без буфера: %.3f мс%n", normal / 1e6);
        System.out.printf("С буфером: %.3f мс%n", buffered / 1e6);
        System.out.printf("Ускорение: %.2f раза%n", (double) normal / buffered);
    }
}
// С буфером в 7.71 раза быстрее.
