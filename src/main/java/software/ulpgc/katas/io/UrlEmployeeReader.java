package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Employee;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class UrlEmployeeReader implements EmployeeReader {
    private final URL url;


    public UrlEmployeeReader(URL url) {
        this.url = url;
    }

    @Override
    public List<Employee> readAll(){
        try {
            return loadFrom(url.openStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Employee> loadFrom(InputStream in) throws IOException {
        try (Reader reader = new InputStreamReader(in)) {
            return loadFrom(reader);
        }
    }

    private List<Employee> loadFrom(Reader reader) throws IOException {
        return loadFrom(reader.readAllLines());
    }

    private List<Employee> loadFrom(List<String> strings) {
        List<Employee> employees = new ArrayList<>();
        for (String string : strings) {
            list
        }
    }
}
