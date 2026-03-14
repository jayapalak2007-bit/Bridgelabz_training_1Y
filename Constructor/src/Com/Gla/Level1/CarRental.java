package Com.Gla.Level1;

public class CarRental {

    String customerName;
    String carModel;
    int rentalDays;
    int costPerDay = 1000;

    CarRental(String c, String m, int d) {
        customerName = c;
        carModel = m;
        rentalDays = d;
    }

    int calculateTotalCost() {
        return rentalDays * costPerDay;
    }

    void display() {
        System.out.println("Customer Name: " +customerName);
        System.out.println("Car Model: " +carModel);
        System.out.println("Rental Days: " +rentalDays);
        System.out.println("Total cost: " +calculateTotalCost());

    }
}
