package com.ironhack;

//package com.ironhack.envsetup;
import java.io.File;
import java.util.Scanner;

public class Employee {
        private String name ;
        private String email ;
        private int age;
        private double salary;
        public double salaryLimit;

        public Employee() {
        }//bu hisse constructordu (yeqin)

        public Employee(String name, String email, int age,double salary) {

            this.name= name;
            this.email = email;
            this.age = age;
            this.salary = salary;

        }

        //burda objecti yaratmaliyam (employee list ucun)

        File myObj = new File("employees.txt");
        public static void main(String[] args) {
            try (Scanner scanner = new Scanner(System.in)) {
                System.out.println("Please enter your name:");
                String name = scanner.nextLine();
                System.out.println("Name is: " + name);

                System.out.println("Now enter your age: ");
                int age = scanner.nextInt();
                System.out.println("Age is: " + age);

                System.out.println("Enter your salary: " );
                double salary = scanner.nextDouble();
                System.out.println("Salary is: " + salary);

                if (salary <= 20000) {
                    System.out.println("Welcome to the company!");
                } else {
                    System.err.println(" Your salary cannot be over limit. Salary limit: 20000 ");
                }
            }
        }
    public double getsalaryLimit(){
        return 20000;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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




