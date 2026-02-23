package org.ironhack.envsetup;
public class Intern extends Employee {
    public static final double SALARY_LIMIT = 20000;

    public Intern(String name, String email, int age, double salary) {
        super(name,email,age,validateSalary(salary));
    }

    private static double validateSalary(double salary) {
        if (salary > SALARY_LIMIT) {
            System.out.println("Salary exceeds intern limit. Setting to " + SALARY_LIMIT);
            return SALARY_LIMIT;
        }
        return salary;
    }

    @Override
    public void setSalary(double salary) {
        super.setSalary(validateSalary(salary));
    }
}