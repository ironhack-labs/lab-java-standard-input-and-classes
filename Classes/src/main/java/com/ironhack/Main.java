package com.ironhack;


import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.List;

public class Main {
    static void main() throws IOException {
        List<Employee> employees = List.of(
                new Employee("Ali", "ali@mail.com", 30, 50000),
                new Employee("Veli", "veli@mail.com", 28, 45000),
                new Employee("Aysel", "aysel@mail.com", 25, 40000),
                new Employee("Ali", "ali@mail.com", 30, 50000),
                new Employee("Veli", "veli@mail.com", 28, 45000),
                new Employee("Aysel", "aysel@mail.com", 25, 40000)
        );

        try (FileWriter writer = new FileWriter("employees.txt")) {

            for (Employee emp : employees) {
                writer.write(emp.toString()+ "\n");
            }
        }
    }
}
