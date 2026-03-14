package Com.Gla.Level2.InstancevsClassandVariablesandMethods;

public class Runner {
    public static void main(String[] args) {
        System.out.println("-----------------------------------Product-------------------------------");
        Product p1 = new Product("Laptop", 50000);
        Product p2 = new Product("Phone", 20000);
        p1.displayProductDetails();
        p2.displayProductDetails();
        Product.displayTotalProducts();
        System.out.println("-----------------------------------COURSE--------------------------------");
        Course c1 = new Course("English Learning", 3, 5000);
        c1.displayCourseDetails();
        Course.updateInstituteName("XYZ Institute");
        Course c2 = new Course("Computer", 2, 4000);
        c2.displayCourseDetails();
        System.out.println("----------------------------------VEHICLE--------------------------------");
        Vehicle v1 = new Vehicle("Piyush", "Car");
        v1.displayVehicleDetails();
        Vehicle.updateRegistrationFee(1500);
        Vehicle v2 = new Vehicle("Jay", "Bike");
        v2.displayVehicleDetails();
    }
}
