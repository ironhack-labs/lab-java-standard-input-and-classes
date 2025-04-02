public class Intern extends Employee {
    // Constante para el límite de salario
    public  static final double SALARY_LIMIT = 20000.0;

    // Constructor
    public Intern(String name, String email, int age, double salary) {
        super(name, email, age, salary);
        validateSalary(salary);
    }

    // Sobrescribir el setter de salario para aplicar el límite
    @Override
    public void setSalary(double salary) {
        validateSalary(salary);
        super.setSalary(salary);
    }

    // Método privado para validar el salario
    private void validateSalary(double salary) {
        if (salary > SALARY_LIMIT) {
            throw new IllegalArgumentException("El salario de un interno no puede exceder " + SALARY_LIMIT);
        }
        if (salary < 0) {
            throw new IllegalArgumentException("El salario no puede ser negativo");
        }
    }

    // Método toString específico para Intern
    @Override
    public String toString() {
        return "Intern{" +
                "name='" + super.getName() + '\'' +
                ", email='" + super.getEmail() + '\'' +
                ", age=" + super.getAge() +
                ", salary=" + super.getSalary() +
                ", salaryLimit=" + SALARY_LIMIT +
                '}';
    }
}