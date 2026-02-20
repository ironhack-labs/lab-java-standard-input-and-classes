package com.ironhack;

public class Employee {
    private static int employeeCount = 0;
    private String name;
    private String email;
    private int age;
    protected int salary;

    public Employee(String name, String email, int age, int salary){
        this.name = name;
        this.email = email;
        this.age = age;
        setSalary(salary);
        employeeCount++;
    }

    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getEmail(){
        return this.email;
    }
    public void setEmail(String email){
        this.email = email;
    }

    public int getAge(){
        return this.age;
    }
    public void setAge(int age){
        this.age = age;
    }

    public int getSalary(){
        return this.salary;
    }
    public void setSalary(int salary){
        this.salary = salary;
    }

    public String getInfo(){
        return "Name: " + this.name + " | Email: " + this.email + " | Age: " + this.age + " | Salary: " + this.salary + "\n";
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }
}
