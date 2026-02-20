package org.example;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee("Susan", "susan@gmail.com", 23, 55000);
        System.out.println(employee);

        Intern intern = new Intern("Alice", "alice@gmail.com", 19, 25000);
        System.out.println(intern);

        Employee[] employees = {
                new Employee("Alice Smith", "alice@example.com", 30, 70000),
                new Employee("Bob Jones", "bob@example.com", 35, 80000),
                new Employee("Charlie Brown", "charlie@example.com", 28, 60000),
                new Employee("Dana White", "dana@example.com", 40, 75000),
                new Employee("Eve Adams", "eve@example.com", 45, 90000),
                new Employee("Frank Wright", "frank@example.com", 50, 85000),
                new Employee("Grace Lee", "grace@example.com", 32, 72000),
                new Employee("Harry Styles", "harry@example.com", 27, 68000),
                new Intern("Ivy Green", "ivy@example.com", 22, 20000), // Intern
                new Intern("Jack Frost", "jack@example.com", 24, 15000), // Intern
        };
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("employees.txt"))) {
            for (Employee emp : employees) {
                writer.write(emp.toString() + "\n");
            }
        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }
}