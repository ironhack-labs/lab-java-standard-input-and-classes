package org.ironhack.envsetup;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Alice", "alice@email.com", 30, 50000));
        employees.add(new Employee("Bob", "bob@email.com", 28, 48000));
        employees.add(new Intern("Charlie", "charlie@email.com", 22, 25000));
        employees.add(new Intern("Daisy", "daisy@email.com", 21, 18000));
        // Add more employees/interns until you reach 10

        try (PrintWriter writer = new PrintWriter(new FileWriter("employees.txt"))) {
            for (Employee emp : employees) {
                writer.println(emp);
            }
            System.out.println("Employees written to employees.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}