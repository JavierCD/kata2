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
        if (inputStream == null) throw new IllegalArgumentException("inputStream is null");

        this.inputStream = inputStream;
    }

    @Override
    public List<Employee> readAll() {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            return loadFrom(reader);
        } catch (IOException e) {
            throw new IllegalStateException("Error reading employee from stream: " + e.getMessage(), e);
        }
    }

    private List<Employee> loadFrom(BufferedReader reader) throws IOException {
        String header = reader.readLine();
        if (header == null) throw new IllegalStateException("header is null");

        List<Employee> employees = new ArrayList<>();
        String line;
        int lineNumber = 1;
        while ((line = reader.readLine()) != null) {
            lineNumber++;
            if (line.isBlank()) continue;
            employees.add(parseLine(line,lineNumber));
        }
        return employees;
    }

    private Employee parseLine(String line, int lineNumber) {
        String[] fields = line.split("\t", -1);
        if(fields.length < 6) {
            throw new IllegalArgumentException("Malformed row at line " + lineNumber +
                    ": expected at least 6 columns");
        }
        String name = fields[0].trim();
        Gender gender = genderOf(fields[5].trim());
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Employee name is empty at line " + lineNumber);
        }
        return new Employee(name, gender);
    }

    private Gender genderOf(String field) {
        return field.isEmpty() ? Gender.Unknown : Gender.valueOf(field.trim());
    }
}
