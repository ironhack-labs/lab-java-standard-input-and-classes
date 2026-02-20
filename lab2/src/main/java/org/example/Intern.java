package org.example;
import org.example.Employee;


public class Intern extends Employee  {
    private static final double SALARY_LIMIT=2000;

    public Intern(String name,String email,int age,double salary) {
        super(name,email,age,validateSalary(salary));
    }

    private static double validateSalary(double salary){
        if(salary>SALARY_LIMIT){
            System.err.println("Salary Limit Exceeded");
            return SALARY_LIMIT;
        }
        return salary;
    }

    @Override
    public void setSalary(double salary) {
        if(salary>SALARY_LIMIT){
            super.setSalary(SALARY_LIMIT);
        }
        else{
            super.setSalary(salary);
        }
    }
}
