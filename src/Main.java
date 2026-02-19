import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[10];


        employees[0] = new Employee("Alice", "alice@example.com", 30, 50000);
        employees[1] = new Employee("Bob", "bob@example.com", 28, 45000);
        employees[2] = new Employee("Charlie", "charlie@example.com", 35, 55000);
        employees[3] = new Employee("David", "david@example.com", 40, 60000);
        employees[4] = new Employee("Eva", "eva@example.com", 25, 40000);
        employees[5] = new Employee("Frank", "frank@example.com", 32, 52000);
        employees[6] = new Employee("Grace", "grace@example.com", 29, 48000);
        employees[7] = new Employee("Helen", "helen@example.com", 31, 51000);


        employees[8] = new Intern("Ivy", "ivy@example.com", 22, 25000); // salary will be capped at 20000
        employees[9] = new Intern("Jack", "jack@example.com", 23, 18000);

        try (FileWriter writer = new FileWriter("employees.txt")) {
            for (Employee emp : employees) {
                writer.write(emp.Refactoring()+ "\n");
            }
            System.out.println("Employee data written to employees.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
