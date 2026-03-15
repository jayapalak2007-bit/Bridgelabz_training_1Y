package Com.MainApp;

import Com.GLA.College.Faculty.Faculty;
import Com.GLA.College.Student.Student;
import Com.Library.Books.Book;
import Com.Library.Members.Members;
import Com.Library.Transaction.Transaction;
import Com.University.Department.CSE.Course;

import java.lang.reflect.Member;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("-------------------------------Creating and Using User Defined Packages-----------------------------------------------");
        Student s = new Student("Jaya Dixit", 27);
        Faculty f = new Faculty("Tanmay", "Java");
        s.display();
        f.display();

        System.out.println("------------------------------------------------Hierarchy------------------------------------------------------------");

        Course c = new Course();
        c.showCourse();

        System.out.println("------------------------------------------------Real Life Scenario------------------------------------------------------------");

        Book b = new Book("Java Programming");
        Members m = new Members("Jaya");
        Transaction t = new Transaction();

        b.addBook();
        m.register();
        t.issueBook();
    }
}
