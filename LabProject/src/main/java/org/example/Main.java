package org.example;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = createEmployees();
        Path outputPath = Path.of("employees.txt");

        try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(outputPath))) {
            for (Employee employee : employees) {
                writer.println(employee.toFileLine());
            }
        } catch (IOException e) {
            System.err.println("Failed to write employees file: " + e.getMessage());
        }
    }

    private static List<Employee> createEmployees() {
        List<Employee> employees = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            employees.add(new Employee("Employee " + i, "employee" + i + "@company.com", 20 + i, 30000 + (i * 1000)));
        }
        return employees;
    }
}