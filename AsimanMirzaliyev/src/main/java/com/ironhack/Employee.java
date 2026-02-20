package com.ironhack;

import org.xml.sax.DTDHandler;

public class Employee {
    private String  name ;
    private String email;
    private int age ;
    private double salary;

    public Employee(String name , String email , int age,double salary){
        this.name = name;
        this.email = email;
        this.age = age;
        this.salary = salary;
    }

    public void setName(String name ){
        this.name= name;
    }

    public String getName(){
        return name;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getEmail(){
        return email;
    }

    public void setAge(int age){
        this.age = age;
    }

    public int getAge(){
        return age;
    }

    public void setSalary(double salary){
        this.salary=salary;
    }

    public double getSalary(){
        return salary;
    }

}

