package co.edu.umanizales.soccerteam_api.logging;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@Service
public class CsvRequestLogger {
    private static final DateTimeFormatter TS_FMT = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
    private final Lock lock = new ReentrantLock();
    private final Path filePath;

    public CsvRequestLogger() {
        this.filePath = Paths.get("logs", "requests.csv");
        try {
            Files.createDirectories(this.filePath.getParent());
            if (!Files.exists(this.filePath)) {
                String header = String.join(",",
                        "timestamp","method","path","query","contentType","body");
                Files.write(this.filePath, (header + System.lineSeparator()).getBytes(StandardCharsets.UTF_8),
                        StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void log(String method, String path, String query, String contentType, String body) {
        String ts = TS_FMT.format(OffsetDateTime.now());
        String line = String.join(",",
                escape(ts),
                escape(method),
                escape(path),
                escape(query == null ? "" : query),
                escape(contentType == null ? "" : contentType),
                escape(body == null ? "" : body));
        lock.lock();
        try {
            Files.write(filePath, (line + System.lineSeparator()).getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

    private String escape(String value) {
        String v = value.replace("\r", " ").replace("\n", " ");
        boolean needsQuotes = v.contains(",") || v.contains("\"") || v.contains("\n") || v.contains("\r");
        v = v.replace("\"", "\"\"");
        return needsQuotes ? "\"" + v + "\"" : v;
    }
}
