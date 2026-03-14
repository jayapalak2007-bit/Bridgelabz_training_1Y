package Com.Gla.Level2.AccessModifiers;

public class Ebook extends Book {

    void display() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + getAuthor());
    }
}
