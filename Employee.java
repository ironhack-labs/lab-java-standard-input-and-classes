import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents an employee of the company with basic personal and salary information.
 * Provides getters, setters with validation, and proper string representation.
 */
public class Employee {

    private String name;
    private String email;
    private int age;
    private double salary;

    /**
     * Default constructor - creates an employee with placeholder values
     */
    public Employee() {
        this("Unknown", "unknown@company.com", 18, 0.0);
    }

    /**
     * Parameterized constructor with input validation
     *
     * @param name   full name of the employee (cannot be empty)
     * @param email  email address (must contain @)
     * @param age    age in years (must be >= 16)
     * @param salary monthly salary (must be >= 0)
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Employee(String name, String email, int age, double salary) {
        setName(name);
        setEmail(email);
        setAge(age);
        setSalary(salary);
    }

    // ─── Getters ────────────────────────────────────────────────────────────────

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    // ─── Setters with validation ────────────────────────────────────────────────

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name.trim();
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@") || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email must be valid and contain '@'");
        }
        this.email = email.trim().toLowerCase();
    }

    public void setAge(int age) {
        if (age < 16) {
            throw new IllegalArgumentException("Employee must be at least 16 years old");
        }
        this.age = age;
    }

    /**
     * Sets the salary. Overridable by subclasses to add extra constraints.
     *
     * @param salary new salary value
     * @throws IllegalArgumentException if salary is negative
     */
    public void setSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        this.salary = salary;
    }

    /**
     * Returns a formatted string representation suitable for both console and file output
     */
    @Override
    public String toString() {
        return String.format("%-24s %-30s %3d   %10.2f ₼",
                name, email, age, salary);
    }

    /**
     * Returns the header line for file output (aligned with toString format)
     */
    public static String getOutputHeader() {
        return "Name                      Email                           Age    Salary (₼)";
    }

    // =============================================================================
    //                            Intern subclass
    // =============================================================================

    /**
     * Represents an intern – a special kind of employee with a strict salary cap.
     */
    static class Intern extends Employee {

        /** Maximum allowed monthly salary for any intern */
        public static final double MAX_SALARY = 20000.0;

        /**
         * Creates a new intern with salary validation
         */
        public Intern(String name, String email, int age, double salary) {
            super(name, email, age, 0);   // temporary zero
            setSalary(salary);            // will apply intern limit
        }

        /**
         * Overrides salary setter to enforce the intern salary limit
         *
         * @throws IllegalArgumentException if salary exceeds MAX_SALARY
         */
        @Override
        public void setSalary(double salary) {
            if (salary > MAX_SALARY) {
                throw new IllegalArgumentException(
                        String.format("Intern salary cannot exceed %.2f ₼ (attempted: %.2f)",
                                MAX_SALARY, salary));
            }
            super.setSalary(salary);
        }

        @Override
        public String toString() {
            return super.toString() + "  [Intern]";
        }
    }

    // =============================================================================
    //                                 Main program
    // =============================================================================

    /**
     * Creates 10+ Employee and Intern objects and writes their details to employees.txt
     */
    public static void main(String[] args) {

        List<Employee> staff = new ArrayList<>();

        // Regular employees
        staff.add(new Employee("Aysel Mammadova",   "aysel.m@company.az",     27,  3800.00));
        staff.add(new Employee("Elvin Hasanov",     "elvin.h@company.az",     34,  5400.75));
        staff.add(new Employee("Leyla Aliyeva",     "leyla.a@company.az",     23,  2950.50));
        staff.add(new Employee("Rufat Ismayilov",   "rufat.i@company.az",     41,  6200.00));
        staff.add(new Employee("Nigar Rahimova",    "nigar.r@company.az",     21,  2650.25));

        // Interns – demonstrating salary limit
        staff.add(new Intern("Zaur Abbasov",        "zaur@intern.company.az",   20, 14500.00));
        staff.add(new Intern("Gunel Taghiyeva",     "gunel@intern.company.az",  19, 18000.00));
        staff.add(new Intern("Emil Novruzov",       "emil@intern.company.az",   22, 19950.00));
        staff.add(new Intern("Aylin Karimova",      "aylin@intern.company.az",  20, 12000.00));
        staff.add(new Intern("Tural Ahmadov",       "tural@intern.company.az",  21, 16500.00));

        // Bonus: one more intern just below and one that would fail (commented)
        // staff.add(new Intern("Invalid Case", "test@intern.az", 20, 25000)); // ← would throw exception

        String outputFile = "employees.txt";

        try (PrintWriter writer = new PrintWriter(
                new BufferedWriter(new FileWriter(outputFile)))) {

            // Header
            writer.println(getOutputHeader());
            writer.println("-".repeat(80));

            // All records
            for (Employee person : staff) {
                writer.println(person);
            }

            System.out.printf("Success! %d records written to %s%n", staff.size(), outputFile);

        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Validation failed: " + e.getMessage());
        }
    }
}