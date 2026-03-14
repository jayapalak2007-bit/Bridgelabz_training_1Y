package Com.Gla.Level2.AccessModifiers;

public class Manger extends Employee {

    void display() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + getSalary());
    }
}
