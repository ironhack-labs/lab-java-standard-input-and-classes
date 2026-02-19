public class Employee {
    private String name;
    private String email;
    private  int age;
    private double salary;

    public Employee(String name,String email,int age,double salary){
        this.name=name;
        this.age=age;
        this.email=email;
        this.salary=salary;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public int getAge(){
        return age;
    }
    public double getSalary(){
        return salary;
    }
    public void setName(String name){
        if(name==null){
            System.err.println("Name cannot be null");
        }
        else{
          this.name=name;
        }
    }
    public void setEmail(String email){
        if(email==null || !email.contains("@")){
            System.err.println("Invalid email ");
        }
        else{
            this.email=email;
        }
    }
    public void setAge(int age){
        if(age<1){
            System.err.println("age cannot be less than 1");

        }
        else{
            this.age=age;
        }
    }
    public void setSalary(double salary){
        if(salary<1){
            System.err.println("salary cannot be less than 1");
        }
        else{
            this.salary=salary;
        }
    }

   public String Refactoring(){
       return
               " name='" + name +
       ", email='" + email +
       ", age=" + age + ", salary=" + salary + "\n";


   }
}
