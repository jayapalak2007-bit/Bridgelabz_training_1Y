package Com.GLA.Abstarct;

public  class PartTime extends Employee {
    String dep;

    public PartTime(String name, int id, double Salary, String dep) {
        super(name, id, Salary);
        this.dep = dep;
    }

    @Override
    public void employeInfo() {
        System.out.println(dep);
        }

    @Override
    public double CalculateSalary(int h, double r) {
        return 0;
    }
}



