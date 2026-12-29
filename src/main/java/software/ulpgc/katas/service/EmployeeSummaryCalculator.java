package software.ulpgc.katas.service;

import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.model.Gender;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class EmployeeSummaryCalculator {

    public Map<Gender, Long> countByGender(List<Employee> employees) {
        Map<Gender, Long> summary = new TreeMap<>();
        for (Employee employee : employees) {
            summary.merge(employee.gender(), 1L, Long::sum);
        }
        return summary;
    }
}