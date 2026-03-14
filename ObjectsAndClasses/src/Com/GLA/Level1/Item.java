package Com.GLA.Level1;

public class Item {

    private int itemCode;
    private String itemName;
    private double price;

    public Item(int itemCode, String itemName, double price) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Item Code: " + itemCode);
        System.out.println("Item Name: " + itemName);
        System.out.println("Price: " + price);
    }

    public void calculateTotalCost(int quantity) {
        double total = price * quantity;
        System.out.println("Total Cost: " + total);
    }
}



