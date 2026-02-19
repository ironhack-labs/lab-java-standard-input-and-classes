public class Intern extends Employee {
    private static final double Maxsalary=200000;
    public Intern(String name, String email, int age, double salary) {
        super(name, email, age, salary);
        if(salary>Maxsalary){
            System.err.println("Salary cannot be more than 2000 euros");
        }
    }
    @Override
    public void setSalary(double salary) {
        if (salary > Maxsalary) {
            System.err.println("Intern salary cannot exceed " + Maxsalary + ". Salary unchanged.");
        } else {
            super.setSalary(salary);
        }
    }
}