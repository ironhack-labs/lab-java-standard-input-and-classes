package com.ironhack;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        Employee[] employees = new Employee[10];
        employees[0] = new Employee("John Doe", "john.doe@example.com", 30, 60000.0);
        employees[1] = new Employee("Jane Smith", "jane.smith@example.com", 28, 55000.0);
        employees[2] = new Employee("Peter Jones", "peter.jones@example.com", 35, 75000.0);
        employees[3] = new Employee("Mary Williams", "mary.williams@example.com", 42, 80000.0);
        employees[4] = new Employee("David Brown", "david.brown@example.com", 25, 50000.0);
        employees[5] = new Employee("Laura Johnson", "laura.johnson@example.com", 31, 62000.0);
        employees[6] = new Employee("Michael Davis", "michael.davis@example.com", 38, 70000.0);
        employees[7] = new Employee("Sarah Miller", "sarah.miller@example.com", 29, 58000.0);
        employees[8] = new Employee("James Wilson", "james.wilson@example.com", 45, 90000.0);
        employees[9] = new Employee("Karen Moore", "karen.moore@example.com", 33, 65000.0);
        try (
             FileWriter writer = new FileWriter("result.txt", false)) {
                for(Employee employee:employees){
                    writer.write("Name: "+employee.getName()+", email: "+employee.getEmail()+", age"+employee.getAge()+", salary: "+employee.getSalary()+"\n");
                }
        }
    }
}