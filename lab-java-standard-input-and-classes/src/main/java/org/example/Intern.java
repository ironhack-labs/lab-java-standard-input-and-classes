package org.example;

public class Intern extends Employee{
    private static final double MAX_SALARY = 20000;

    public Intern(String name, String email, int age, double salary) {
        super(name, email, age, validateSalary(salary));
    }

    public static double validateSalary(double salary){
        if (salary < 0){
            throw new IllegalArgumentException("Salary must be positive1");
        } else if (salary > MAX_SALARY) {
            throw new IllegalArgumentException("Salary exceeds the maximum intern salary limit of " + MAX_SALARY);
        }
        return salary;
    }
}
