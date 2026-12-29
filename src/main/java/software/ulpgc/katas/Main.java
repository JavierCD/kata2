package software.ulpgc.katas;

import software.ulpgc.katas.io.EmployeeReader;
import software.ulpgc.katas.io.FileEmployeeReader;
import software.ulpgc.katas.io.StreamSummaryWriter;
import software.ulpgc.katas.io.SummaryWriter;
import software.ulpgc.katas.io.UrlEmployeeReader;
import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.model.Gender;
import software.ulpgc.katas.service.EmployeeSummaryCalculator;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

public class Main {
    private static final String DATASET_URL =
            "https://raw.githubusercontent.com/sachin365123/CSV-files-for-Data-Science-and-Machine-Learning/refs/heads/main/Employee%20Dataset%20-%20TSV.txt";

    public static void main(String[] args) {
        EmployeeSummaryCalculator calculator = new EmployeeSummaryCalculator();

        // 1) Origen: fichero local -> Destino: consola (System.out)
        System.out.println("=== Source: Local File -> Output: Console ===");
        EmployeeReader fileReader = new FileEmployeeReader(new File("src/main/resources/employees.tsv"));
        Map<Gender, Long> fileSummary = calculator.countByGender(fileReader.readAll());
        SummaryWriter consoleWriter = new StreamSummaryWriter(System.out);
        consoleWriter.write(fileSummary);

        // 2) Origen: URL -> Destino: memoria (ByteArrayOutputStream)
        System.out.println("\n=== Source: URL -> Output: Memory (ByteArrayOutputStream) ===");
        EmployeeReader urlReader = new UrlEmployeeReader(DATASET_URL);
        List<Employee> remoteEmployees = urlReader.readAll();
        Map<Gender, Long> urlSummary = calculator.countByGender(remoteEmployees);
        ByteArrayOutputStream memoryOutput = new ByteArrayOutputStream();
        new StreamSummaryWriter(memoryOutput).write(urlSummary);
        System.out.print(memoryOutput.toString(StandardCharsets.UTF_8));

        // 3) Error controlado (fichero inexistente)
        System.out.println("\n=== Controlled Error Demo ===");
        try {
            new FileEmployeeReader(new File("non-existent.tsv")).readAll();
        } catch (RuntimeException e) {
            System.out.println("Handled error -> " + e.getMessage());
        }
    }
}