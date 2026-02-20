public class Intern extends Employee{

    public static final double MAX_SALARY = 2000.0;

    public Intern(String name, String email, int age, double salary) {
        super(name, email, age, salary);
    }

    @Override
    public void setSalary(double salary) {
        super.setSalary(validateSalary(salary));
    }

    private static double validateSalary(double salary) {
        if (salary > MAX_SALARY) {
            throw new IllegalArgumentException("Intern salary cannot exceed " + MAX_SALARY);
        }
        return salary;
    }
}
