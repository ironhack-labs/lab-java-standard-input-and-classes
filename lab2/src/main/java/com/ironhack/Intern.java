package com.ironhack;

public class Intern extends Employee {

    private double salaryLimit;
    public Intern(String name, int age, String email, double salary, int salaryLimit) throws Exception {
        super(name,email,age,salary);
        this.salaryLimit(salaryLimit);
        if (salary > salaryLimit){
            throw new Exception("Intern's salary can not be higher than the 20000");
        }
        this.setSalary(salary);

    }
    public double getsalaryLimit() {
        return salaryLimit();
    }


    public double salaryLimit() {
        return 20000;
    }

    public void salaryLimit(int i) {
    }
    public String getInfo(){
        return getName() + " " + getEmail() + " " + getAge() + " " + getSalary() + " " + getsalaryLimit();
    }
}

