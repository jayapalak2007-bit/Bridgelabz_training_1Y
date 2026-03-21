package Com.GLA.Abstarct;

public abstract class Employee {
    int id;
    String name;
    double Salary;

    public Employee(String name, int id, double salary){
        this.name=name;
        this.id=id;
        this.Salary=salary;
    }
    public abstract double CalculateSalary(int h,double r);
    public void employeInfo(){
        System.out.println("Name:- " +name);
        System.out.println("id:- " +id);
        System.out.println("Salary:- " +Salary);
    }
}
