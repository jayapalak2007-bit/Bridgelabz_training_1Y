package Com.GLA.Abstarct;

public class Main {
    public static void main(String[] args) {
        PartTime p1 = new PartTime("Jaya",27,0,"CS");
        p1.employeInfo();
        double paid = p1.CalculateSalary(3,1000);
        System.out.println(paid);
        p1.employeInfo();
        System.out.println("----------------------------------------------");
        Employee e1 = new PartTime("Jay Sharama",207,0,"CS");
        p1.employeInfo();
        double paid2 = e1.CalculateSalary(3,1000);
        System.out.println(paid2);
        p1.employeInfo();

    }
}
