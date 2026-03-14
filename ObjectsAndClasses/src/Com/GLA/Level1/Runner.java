package Com.GLA.Level1;

import Com.GLA.Level1.Circle;
import Com.GLA.Level1.Employe;
import Com.GLA.Level1.Item;
import Com.GLA.Level1.MobilePhone;

public class Runner {
    public static void main(String[] args) {

        Employe emp = new Employe("Jaya", 101, 50000);
        emp.displayDetails();


        Circle c = new Circle(7);

        c.calculateArea();
        c.calculateCircumference();


        Item item = new Item(1, "Pen", 10);

        item.displayDetails();
        item.calculateTotalCost(5);


        MobilePhone phone = new MobilePhone("Samsung", "Galaxy S21", 60000);

        phone.displayDetails();

    }
}



