import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class EmployeeFileWriter {
    public static void main(String[] args) {
        // Crear un array con 10 empleados de ejemplo
        Employee[] employees = {
                new Employee("Juan Pérez", "juan.perez@empresa.com", 32, 15000.0),
                new Employee("María García", "maria.garcia@empresa.com", 28, 18000.0),
                new Employee("Carlos López", "carlos.lopez@empresa.com", 45, 41000.0),
                new Employee("Ana Martínez", "ana.martinez@empresa.com", 29, 16000.0),
                new Employee("Luis Rodríguez", "luis.rodriguez@empresa.com", 38, 11000.0),
                new Employee("Sofía Hernández", "sofia.hernandez@empresa.com", 31, 17000.0),
                new Employee("Pedro Díaz", "pedro.diaz@empresa.com", 42, 15000.0),
                new Employee("Laura Sánchez", "laura.sanchez@empresa.com", 27, 14000.0),
                new Employee("Jorge Ramírez", "jorge.ramirez@empresa.com", 35, 19000.0),
                new Employee("Elena Flores", "elena.flores@empresa.com", 40, 13000.0)
        };

        // Escribir los empleados en el archivo
        try (FileWriter fileWriter = new FileWriter("employees.txt");
             PrintWriter printWriter = new PrintWriter(fileWriter)) {

            // Escribir encabezado
            printWriter.println("Lista de Empleados");
            printWriter.println("==================");
            printWriter.println();

            // Escribir cada empleado
            for (Employee emp : employees) {
                printWriter.println("Nombre: " + emp.getName());
                printWriter.println("Email: " + emp.getEmail());
                printWriter.println("Edad: " + emp.getAge());
                printWriter.println("Salario: " + emp.getSalary());
                printWriter.println("------------------");
            }

            System.out.println("Los datos de los empleados se han guardado en employees.txt");

        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }
}
