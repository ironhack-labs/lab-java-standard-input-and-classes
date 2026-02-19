package org.example;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[10];

        employees[0] = new Employee("Alice Johnson", "alice@company.com", 28, 55000);
        employees[1] = new Employee("Bob Smith", "bob@company.com", 35, 72000);
        employees[2] = new Employee("Carol Davis", "carol@company.com", 24, 48000);
        employees[3] = new Employee("David Brown", "david@company.com", 41, 98000);
        employees[4] = new Employee("Eve Wilson", "eve@company.com", 30, 65000);
        employees[5] = new Employee("Frank Miller", "frank@company.com", 27, 52000);
        employees[6] = new Employee("Grace Taylor", "grace@company.com", 33, 81000);
        employees[7] = new Employee("Hank Anderson", "hank@company.com", 29, 60000);
        employees[8] = new Employee("Ivy Thomas", "ivy@company.com", 26, 51000);
        employees[9] = new Employee("Jack Moore", "jack@company.com", 38, 90000);

        Intern[] internList = new Intern[5];
        Intern intern = new Intern("Test", "test@company.com", 20, 25000);


        try (BufferedWriter writer = new BufferedWriter(new FileWriter("employees.txt"))) {
            for (Employee e : employees) {
                writer.write(
                        "Name: " + e.getName() +
                                ", Email: " + e.getEmail() +
                                ", Age: " + e.getAge() +
                                ", Salary: " + e.getSalary()
                );
                writer.newLine();
            }
        } catch (IOException ex) {
            throw new RuntimeException("Failed to write employees.txt", ex);
        }

    }
}