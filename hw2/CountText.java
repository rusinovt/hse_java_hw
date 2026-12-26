import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public class CountText {
    public static void main(String[] args) throws Exception {
        var lines = Files.readAllLines(Path.of(args[0]), StandardCharsets.UTF_8);
        int words = 0;
        int letters = 0;

        for (String line : lines) {
            if (!line.isBlank()) {
                words += line.trim().split("\\s+").length;
            }
            for (char c : line.toCharArray()) {
                if (Character.isLetter(c)) {
                    letters++;
                }
            }
        }

        System.out.println("Строк: " + lines.size());
        System.out.println("Слов: " + words);
        System.out.println("Букв: " + letters);
    }
}
