package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Employee;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.List;

public class FileEmployeeReader implements EmployeeReader {
    private final File file;

    public FileEmployeeReader(File file) {
        this.file = file;
    }

    @Override
    public List<Employee> readAll() {
        try {
            return new StreamEmployeeReader(new FileInputStream(file)).readAll();

        } catch (FileNotFoundException e) {
            throw new IllegalStateException("File not found: " + file.getPath(), e);
        }
    }
}
