package org.example;
import java.io.FileWriter;
import java.util.Scanner;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        Employee[] employees = new Employee[10];
        employees[0] = new Employee("Ali", "ali@mail.com", 25, 1500);
        employees[1] = new Employee("Veli", "veli@mail.com", 30, 2000);
        employees[2] = new Employee("Aysel", "aysel@mail.com", 28, 1800);
        employees[3] = new Employee("Murad", "murad@mail.com", 35, 2500);
        employees[4] = new Employee("Nigar", "nigar@mail.com", 22, 1200);
        employees[5] = new Employee("Rauf", "rauf@mail.com", 40, 3000);
        employees[6] = new Employee("Leyla", "leyla@mail.com", 27, 1700);
        employees[7] = new Employee("Tural", "tural@mail.com", 33, 2200);
        employees[8] = new Employee("Sabina", "sabina@mail.com", 29, 1900);
        employees[9] = new Employee("Kamran", "kamran@mail.com", 31, 2100);

        try(FileWriter writer=new FileWriter("employees.txt")){
            for(int i=0;i<employees.length;i++){
                writer.write(employees[i].getName()+",");
                writer.write(employees[i].getEmail()+",");
                writer.write(employees[i].getAge()+",");
                writer.write(employees[i].getSalary()+"\n");
            }
            System.out.println("Employees have been created");
        }
        catch(IOException e){
            System.out.println("Error while writing to file");
        }

    }
}
