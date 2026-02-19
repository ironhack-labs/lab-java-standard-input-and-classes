package com.ironhack;

public class Intern extends Employee {

    public static final double MAX_SALARY = 20000;

    public Intern(String name, String email, int age, double salary) {
        super(name, email, age, salary);
        validateSalary(salary);
    }

    public void setSalary(double salary) {
        validateSalary(salary);
        super.setSalary(salary);
    }

    private void validateSalary(double salary) {
        if (salary > MAX_SALARY) {
            throw new IllegalArgumentException(
                    "Intern salary cannot exceed " + MAX_SALARY);
        }
    }
}

