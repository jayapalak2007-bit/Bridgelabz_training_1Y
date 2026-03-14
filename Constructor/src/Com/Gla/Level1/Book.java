package Com.Gla.Level1;

public class Book {

    String title;
    String author;
    double price;

    Book() {
        title = "Harry Potter And The Chamber Of Secrets";
        author = "J.K Rowling";
        price = 599;
    }

    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    void display() {
        System.out.println( "Tittle: " +title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }


}
