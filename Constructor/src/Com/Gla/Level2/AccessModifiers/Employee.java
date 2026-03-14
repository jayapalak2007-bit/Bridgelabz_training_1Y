package Com.Gla.Level2.AccessModifiers;

public class Employee {

    public int employeeID;
    protected String department;
    private double salary;

    public void setSalary(double s) {
        salary = s;
    }
    public double getSalary() {
        return salary;
    }
}

