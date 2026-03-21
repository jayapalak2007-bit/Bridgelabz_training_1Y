package Com.GLA.polymorphism;

public class Main {
    public static void main(String[] args) {
     Animal a;
        System.out.println("Grandpa:-");
     a = new Animal();
     a.sound();


        System.out.println("Father:-");
     a = new Dog();
     a.sound();


        System.out.println("Child:-");
     a = new Puppy();
     a.sound();
    }
}
