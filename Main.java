import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

class Employee {
    private String name;
    private String email;
    private int age;
    private double salary;
    public Employee(String name, String email, int age, double salary) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.salary = salary;
    }
    public String getDetails() {
        return String.format("Ad: %s, Email: %s, Yaş: %d, Maaş: %.2f", name, email, age, salary);
    }
    public double getSalary() {
        return salary;
    }
}
class Intern extends Employee {
    private static final double MAX_INTERN_SALARY = 20000.0;
    public Intern(String name, String email, int age, double salary) {
        super(name, email, age, Math.min(salary, MAX_INTERN_SALARY));
    }
}
public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[10];
        // I added 10 employees, some of them are interns with salary limits
        employees[0] = new Employee("Elvin", "elvin@test.com", 30, 25000);
        employees[1] = new Intern("Aysel", "aysel@test.com", 21, 25000); // Maaş limitlənəcək
        employees[2] = new Employee("Murad", "murad@test.com", 35, 30000);
        employees[3] = new Intern("Leyla", "leyla@test.com", 20, 15000);
        employees[4] = new Employee("Səbinə", "sabina@test.com", 28, 22000);
        employees[5] = new Employee("Anar", "anar@test.com", 32, 27000);
        employees[6] = new Intern("Nərgiz", "nargiz@test.com", 19, 12000);
        employees[7] = new Employee("Tural", "tural@test.com", 40, 45000);
        employees[8] = new Intern("Fidan", "fidan@test.com", 22, 28000); // Maaş limitlənəcək
        employees[9] = new Employee("Rəşad", "reshad@test.com", 27, 24000);

        try (PrintWriter writer = new PrintWriter(new FileWriter("employees.txt"))) {
            for (Employee e : employees) {
                if (e != null) {
                    writer.println(e.getDetails());
                }
            }
            System.out.println("Fayl uğurla yaradıldı!");
        } catch (IOException e) {
            System.err.println("Xəta baş verdi: " + e.getMessage());
        }
    }
}