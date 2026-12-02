package s06.Q5b;

import java.io.*;
import java.nio.file.*;

public class LogFile implements AutoCloseable {

    // James: Yes - this works...can explain why in supervision
    private final Writer writer;

    public LogFile(Path path) throws IOException {
        writer = Files.newBufferedWriter(path);
    }

    public void writeLine(String line) throws IOException {
        writer.write(line);
        writer.write(System.lineSeparator());
    }

    @Override
    public void close() throws IOException {
        writer.close();
    }
}