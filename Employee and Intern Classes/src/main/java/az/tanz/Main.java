package az.tanz;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException {

        Intern[] interns = {
                new Intern("Farid", "farid@gmail.com", 19, 1000),
                new Intern("Ayan", "ayan@gmail.com", 20, 1500),
                new Intern("Leyla", "leyla@gmail.com", 21, 1800),
                new Intern("Kamran", "kamran@gmail.com", 22, 2000),
                new Intern("Nihat", "nihat@gmail.com", 23, 1700),
                new Intern("Sabina", "sabina@gmail.com", 18, 1200),
                new Intern("Orxan", "orxan@gmail.com", 24, 2200),
                new Intern("Emil", "emil@gmail.com", 20, 1600),
                new Intern("Gunel", "gunel@gmail.com", 19, 1400),
                new Intern("Rauf", "rauf@gmail.com", 22, 1900)
        };

        try (FileWriter employeesfile = new FileWriter("employees.txt")) {
            for (Intern intern : interns) {
                employeesfile.write(intern.getAllInformation() + "\n");
            }
            System.out.println("File written successfully!");
        }

//        employeesfile.close();



    }
}
