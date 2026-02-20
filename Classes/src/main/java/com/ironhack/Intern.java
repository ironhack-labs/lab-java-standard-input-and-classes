package com.ironhack;

public class Intern extends Employee{
    public static double maxSalary=20000;

    public Intern(String name, String email, int age, double salary) {
        super(name, email, age, salary);
        validateSalary(salary);
    }

    public void setSalary(double salary) {
        validateSalary(salary);
        super.setSalary(salary);
    }

    private void validateSalary(double salary) {
        if (salary > maxSalary) {
           System.err.println("Intern salary cannot exceed " + maxSalary);
        }
    }
}
