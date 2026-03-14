package Com.Gla.Level1;

public class LibraryBook {

    String title;
    String author;
    double price;
    boolean availability;

    LibraryBook(String t, String a, double p, boolean av) {
        title = t;
        author = a;
        price = p;
        availability = av;
    }

    void borrowBook() {
        availability = false;
    }

    void display() {
        System.out.println( "Tittle: " +title );
        System.out.println("Author: " +author);
        System.out.println("Price: " +price);
        System.out.println("Availability: " +availability);
    }
}
