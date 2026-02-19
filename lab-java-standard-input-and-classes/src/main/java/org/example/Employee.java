package org.example;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Employee {
    private static String name;
    private static String email;
    private static int age;
    private static double salary;

    Employee(String name, String email, int age, double salary){
        this.name = name;
        this.email = email;
        this.age = age;
        this.salary = salary;
    }
    public void setAge(int age){
        if (age <= 18){
            System.err.println("Age must be 18 or over!");
            return;
        }
        this.age = age;
    }
    public void setSalary(double salary){
        if (salary < 0){
            System.err.println("Salary must be positive!");
            return;
        }
        this.salary = salary;
    }
    public void setTitle(String name){
        if(name == null || name.isBlank()){
            System.out.println(" [REJECTED] Name cannot be null or blank.");
            return;
        }
        this.name = name;
    }
    public void setEmail(String email){
        if(isValidEmail(email)){
            System.out.println(" [REJECTED] Please enter a valid email adress.");
            return;
        }
        this.email = email;
    }
    public static int getAge(){
        return age;
    }
    public static String getEmail(){
        return email;
    }
    public static String getName(){
        return name;
    }
    public static double getSalary(){
        return salary;
    }
    public static boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        Pattern pattern = Pattern.compile(emailRegex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }
}
