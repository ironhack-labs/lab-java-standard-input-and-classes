package com.ironhack;

public class Employee {
    String name;
    String emailAddress;
    int age;
    double salary;

    public Employee(String name,String emailAddress,int age,double salary){
        this.age=age;
        this.salary=salary;
        this.name=name;
        this.emailAddress=emailAddress;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return emailAddress;
    }

    public void setEmail(String email) {
        this.emailAddress = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
