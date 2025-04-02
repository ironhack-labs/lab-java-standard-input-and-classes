public class Employee {
    // Campos privados
    private String name;
    private String email;
    private int age;
    private double salary;

    // Constructor
    public Employee(String name, String email, int age, double salary) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.salary = salary;
    }

    // Getters y Setters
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
        if (age >= 18) {  // Validación básica: edad mínima 18
            this.age = age;
        } else {
            System.out.println("Error: La edad debe ser al menos 18 años");
        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary >= 0) {  // Validación básica: salario no negativo
            this.salary = salary;
        } else {
            System.out.println("Error: El salario no puede ser negativo");
        }
    }

    // Método toString para representación como cadena
    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                '}';
    }
}