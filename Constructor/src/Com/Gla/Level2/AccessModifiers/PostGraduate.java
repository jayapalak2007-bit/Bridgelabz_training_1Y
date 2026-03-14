package Com.Gla.Level2.AccessModifiers;

public class PostGraduate extends Student {

    void display() {
        System.out.println("Roll No: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("CGPA: " + getCGPA());
    }
}