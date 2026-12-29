package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Employee;

import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.List;

public class UrlEmployeeReader implements EmployeeReader {
    private final String url;

    public UrlEmployeeReader(String url) {
        this.url = url;
    }

    @Override
    public List<Employee> readAll() {
        try {
            URL target = URI.create(url).toURL();
            return new StreamEmployeeReader(target.openStream()).readAll();
        } catch (IllegalArgumentException | IOException e) {
            throw new IllegalStateException("Cannot load employees from URL (" + url + "): " + e.getMessage(), e);
        }
    }
}