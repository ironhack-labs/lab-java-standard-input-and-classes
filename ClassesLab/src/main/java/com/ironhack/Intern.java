package com.ironhack;

public class Intern extends Employee {
    private static final int SALARY_LIMIT = 20000;

    public Intern(String name, String email, int age, int salary){
        super(name, email, age, salary);
    }

    @Override
    public void setSalary(int salary){
        if(salary > SALARY_LIMIT){
            System.err.println("ERROR: Salary limit exceeded for an Intern named: " + this.getName() + " , Salary set to max value (" + SALARY_LIMIT + ")");

            this.salary = SALARY_LIMIT;
            return;
        }
        this.salary = salary;
    }
}
