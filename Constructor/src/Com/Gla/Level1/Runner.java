package Com.Gla.Level1;

public class Runner {
    public static void main(String[] args) {
        System.out.println("--------------------------------------------Book------------------------------------------------");
        Book b1 = new Book();
        b1.display();
        System.out.println("---------------------------------------------Circle--------------------------------------------");
        Circle c2 = new Circle(5);
        c2.display();
        System.out.println("----------------------------------------------Person--------------------------------------------");
        Person p1 = new Person("Jaya", 19);
        p1.display();
        System.out.println("----------------------------------------Hotel Booking-------------------------------------------");
        HotelBooking h2 = new HotelBooking("Jaya", "Deluxe", 3);
        h2.display();
        System.out.println("----------------------------------------Library Book--------------------------------------------");
        LibraryBook b = new LibraryBook("Percy Jackson & The Olympians", "Rick Riordan", 593, true);
        b.display();
        b.borrowBook();
        System.out.println("----------------------------------------Car Rental-----------------------------------------------");
        CarRental c = new CarRental("Jaya", "WRV", 3);
        c.display();
        System.out.println("----------------------------------------THE END--------------------------------------------------");
    }
}
