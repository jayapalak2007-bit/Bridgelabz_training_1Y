package Com.GLA.GP;

public class Myself {

    // private info (encapsulation + naming convention)
    private String name;
    private int age;

    // Constructor
    public Myself(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getting  methods
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Method to display My info
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

