package com.ironhack;

public class Intern extends Employee{

    private static final double MAX_SALARY = 20000.00;

    public Intern(String name, String email, int age, double salary) {
        super(name, email, age, 0);
        setSalary(salary);
    }

    @Override
    public void setSalary(double salary) {
        if(salary > MAX_SALARY){
            System.err.println("Salary cant be greater than max salary for intern");
        }
        super.setSalary(salary);
    }
}
