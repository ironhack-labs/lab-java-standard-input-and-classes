package az.tanz;

public class Employee {

    protected String name, email;
    protected int age, salary;

    Employee(String name,String email,int age,int salary){
        this.name=name;
        this.email=email;
        this.age=age;
        this.salary=salary;
    }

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
        this.age = age;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getAllInformation(){
//        System.out.println("Informations of:"+this.name);
//        System.out.println("-- Email:"+this.email);
//        System.out.println("-- Age:"+this.age);
//        System.out.println("-- Salary:"+this.salary);

        String rtn = "Informations of:"+this.name + "-- Email:"+this.email + "-- Age:"+this.age + "-- Salary:"+this.salary;
        return rtn;



    }
}
