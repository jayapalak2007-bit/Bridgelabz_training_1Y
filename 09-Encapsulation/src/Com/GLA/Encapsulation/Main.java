package Com.GLA.Encapsulation;

public  class Main {
    public static void main(String[] args) {
        Student s = new Student();

        s.setName("Jaya");
        s.setAge(20);

        System.out.println("Name: " + s.getName());
        System.out.println("Age: " + s.getAge());
    }
}