package s06.Q5b;

import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {

        try (LogFile log = new LogFile(Path.of("log.txt"))) {
            log.writeLine("Application started");
            log.writeLine("User logged in");
        }

    }
}
