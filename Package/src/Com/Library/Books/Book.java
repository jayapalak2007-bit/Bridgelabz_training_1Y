package Com.Library.Books;

public class Book {
    String title;


    public Book(String title) {
        this.title = title;
    }

    public void addBook() {
        System.out.println("Book Added: " + title);
    }
}
