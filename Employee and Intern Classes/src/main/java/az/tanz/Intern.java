package az.tanz;

public class Intern extends Employee {
    private static final int SALARY_LIMIT = 20000;

    Intern(String name, String email, int age, int salary) {
        super(name, email, age, validateSalary(salary));
    }

    public void setSalary(int salary) {
        if (salary > SALARY_LIMIT) {
            throw new IllegalArgumentException(
                    "Intern salary can't be more than " + SALARY_LIMIT
            );
        }else {
            this.salary = SALARY_LIMIT;

        }
    }

    private static int validateSalary(int salary) {
        if (salary > SALARY_LIMIT) {
            throw new IllegalArgumentException(
                    "Intern salary can't be more than " + SALARY_LIMIT
            );
        }
        return SALARY_LIMIT;
    }
}
