package com.ironhack;

import java.io.FileWriter;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException {

        Employee [] employees = new Employee[10];

        employees [0] = new Employee("Asiman" , "a@email.com" , 22 , 2000);
        employees [1] = new Employee("Asiman" , "a@email.com" , 22 , 2000);
        employees [2] = new Employee("Asiman" , "a@email.com" , 26 , 2000);
        employees [3] = new Employee("Asiman" , "a@email.com" , 21 , 2000);
        employees [4] = new Employee("Asiman" , "a@email.com" , 22 , 2000);
        employees [5] = new Employee("Asiman" , "a@email.com" , 22 , 2000);
        employees [6] = new Employee("Asiman" , "a@email.com" , 22 , 2000);
        employees [7] = new Employee("Asiman" , "a@email.com" , 22 , 2000);
        employees [8] = new Employee("Asiman" , "a@email.com" , 22 , 2000);
        employees [9] = new Employee("Asiman" , "a@email.com" , 22 , 2000);

        try (FileWriter writer = new FileWriter("employees.txt")){
            for (Employee emp: employees){
                writer.write(
                        "Name : " +emp.getName() +
                            "Email : " + emp.getEmail()+
                            "Age : " + emp.getAge() +
                            "Salary : " + emp.getSalary() + "\n");

            }
        }


    }
}
