package com.ironhack;

import java.io.FileWriter;
import java.io.IOException;


public class Main {
    public static void main(String[] args) throws IOException {
        Intern intern1 = new Intern("Nihad", "nihads@mail.com", 19, 21000);
        Intern intern2 = new Intern("Rashad", "rashad@mail.ru", 26, 5000);
        Intern intern3 = new Intern("Ulvi", "Ulvi@mail.com", 20, 6000);
        Intern intern4 = new Intern("Ruzi", "ruzi@mail.com", 20, 7000);
        Intern intern5 = new Intern("Yaqut", "yaqut@mail.com", 20, 5000);

        Employee employee1 = new Employee("Joao", "joao@mail.com", 40, 100000);
        Employee employee2 = new Employee("Elshad", "elshad@mail.com", 28, 10000);
        Employee employee3 = new Employee("Justin", "Justin@mail.com", 30, 15000);
        Employee employee4 = new Employee("Antoan", "antoan@mail.com", 25, 20000);
        Employee employee5 = new Employee("Max", "max@mail.com", 30, 10000);

        try(FileWriter writer = new FileWriter("employees.txt", true)){
            int employeeCount = Employee.getEmployeeCount();
            writer.write(intern1.getInfo());
            writer.write(intern2.getInfo());
            writer.write(intern3.getInfo());
            writer.write(intern4.getInfo());
            writer.write(intern5.getInfo());

            writer.write(employee1.getInfo());
            writer.write(employee2.getInfo());
            writer.write(employee3.getInfo());
            writer.write(employee4.getInfo());
            writer.write(employee5.getInfo());
        }
    }
}