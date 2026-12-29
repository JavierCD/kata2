package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.model.Gender;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class StreamEmployeeReader implements EmployeeReader {
    private final InputStream inputStream;

    public StreamEmployeeReader(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalArgumentException("InputStream must not be null");
        }
        this.inputStream = inputStream;
    }

    @Override
    public List<Employee> readAll() {
        try {
            return loadFrom(inputStream);
        } catch (IOException e) {
            throw new IllegalStateException("Error reading employees from stream: " + e.getMessage(), e);
        }
    }

    private List<Employee> loadFrom(InputStream is) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            return loadFrom(reader);
        }
    }

    private List<Employee> loadFrom(BufferedReader reader) {
        return loadFrom(reader.lines().toList());
    }

    private List<Employee> loadFrom(List<String> lines) {
        if (lines.isEmpty()) {
            throw new IllegalArgumentException("Input data is empty");
        }
        List<Employee> list = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            if (!lines.get(i).isBlank()) {
                list.add(loadFrom(lines.get(i)));
            }
        }
        return list;
    }

    private Employee loadFrom(String line) {
        return loadFrom(line.split("\t", -1));
    }

    private Employee loadFrom(String[] fields) {
        if (fields.length < 6) {
            throw new IllegalArgumentException("Malformed row: expected at least 6 columns");
        }
        return new Employee(fields[0].trim(), genderOf(fields[5]));
    }

    private Gender genderOf(String field) {
        return field.isBlank() ? Gender.Unknown : Gender.valueOf(field.trim());
    }
}