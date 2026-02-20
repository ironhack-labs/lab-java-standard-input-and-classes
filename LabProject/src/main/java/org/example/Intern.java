package org.example;

public class Intern extends Employee {
    private boolean isIntern;
    public static final double LIMIT = 20000;

    public Intern(String name, String email, int age, double salary) {
        super(name, email, age, salary);
        if (salary > LIMIT) {
            throw new IllegalArgumentException("Intern salary can not be more than " + LIMIT);
        }
    }

    @Override
    public void setSalary(double salary){
        if (salary > LIMIT) {
            throw new IllegalArgumentException("Intern salary can not be more than " + LIMIT);
        }
        super.setSalary(salary);
    }

}