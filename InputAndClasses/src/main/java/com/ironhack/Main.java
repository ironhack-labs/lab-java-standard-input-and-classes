package com.ironhack;

import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[10];

        employees[0] = new Employee("Name1", "name1@gmail.com", 20, 10000);
        employees[1] = new Employee("Name2", "name2@gmail.com", 21, 20000);
        employees[2] = new Employee("Name3", "name3@gmail.com", 22, 30000);
        employees[3] = new Employee("Name4", "name4@gmail.com", 23, 40000);
        employees[4] = new Employee("Name5", "name5@gmail.com", 24, 50000);
        employees[5] = new Employee("Name6", "name6@gmail.com", 25, 60000);
        employees[6] = new Employee("Name7", "name7@gmail.com", 26, 70000);
        employees[7] = new Employee("Name8", "name8@gmail.com", 27, 80000);
        employees[8] = new Employee("Name9", "name9@gmail.com", 28, 90000);
        employees[9] = new Employee("Name10", "name10@gmail.com", 29, 100000);

        try {
            FileWriter writer = new FileWriter("employee.txt");

            for (Employee emp : employees) {
                writer.write(emp.toString());
                writer.write("\n");
            }

            writer.close();

        }catch (IOException exception){
            System.out.println(exception.getMessage());
        }
    }
}