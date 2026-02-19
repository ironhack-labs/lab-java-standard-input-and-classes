package org.example;

public class Intern extends Employee {
    public static final double SALARY_LIMIT = 20000.0;

    public Intern() {
        super();
    }

    public Intern(String name, String email, int age, double salary) {
        super(name, email, age, validateSalary(salary));
    }

    private static double validateSalary(double salary) {
        if (salary > SALARY_LIMIT) {
            throw new IllegalArgumentException("Intern salary cannot exceed " + SALARY_LIMIT);
        }
        return salary;
    }
}
