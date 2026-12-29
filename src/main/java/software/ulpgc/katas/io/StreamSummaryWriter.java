package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Gender;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class StreamSummaryWriter implements SummaryWriter {
    private final OutputStream outputStream;

    public StreamSummaryWriter(OutputStream outputStream) {
        if (outputStream == null) {
            throw new IllegalArgumentException("OutputStream must not be null");
        }
        this.outputStream = outputStream;
    }

    @Override
    public void write(Map<Gender, Long> summary) {
        try {
            Writer writer = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
            long total = summary.values().stream().mapToLong(Long::longValue).sum();
            writer.write("Employee Gender Summary (total=" + total + ")\n");
            for (Map.Entry<Gender, Long> entry : summary.entrySet()) {
                writer.write(entry.getKey() + ": " + entry.getValue() + "\n");
            }
            writer.flush();
        } catch (IOException e) {
            throw new IllegalStateException("Error writing summary to stream: " + e.getMessage(), e);
        }
    }
}