import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[] {
                new Employee("Alice Johnson", "alice@company.com", 28, 52000),
                new Employee("Bob Smith", "bob@company.com", 35, 68000),
                new Employee("Cathy Brown", "cathy@company.com", 24, 47000),
                new Employee("David Lee", "david@company.com", 41, 82000),
                new Employee("David Lee", "david@company.com", 41, 82000),
                new Employee("David Lee", "david@company.com", 41, 82000),
                new Employee("David Lee", "david@company.com", 41, 82000),
                new Employee("David Lee", "david@company.com", 41, 82000),
                new Employee("David Lee", "david@company.com", 41, 82000),
                new Employee("David Lee", "david@company.com", 41, 82000),

        };

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("employees.txt"))) {
            for (Employee e : employees) {
                writer.write("Name: " + e.getName() + " "
                        + "Email: " + e.getEmail() + " "
                        + "Age: " + e.getAge() + " "
                        + "Salary: " + e.getSalary());
                writer.newLine();
            }
        } catch (IOException ex) {
            System.err.println("Failed to write employees.txt: " + ex.getMessage());
        }
        }
    }