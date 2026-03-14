package Com.GLA.Level2;

public class CartItem {
    String itemName;
    int price;
    int quantity;

    CartItem(String itemName, int price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    void addItem(int q) {
        quantity += q;
    }

    void removeItem(int q) {
        quantity -= q;
    }

    void displayTotalCost() {
        int total = price * quantity;
        System.out.println("Item: " + itemName);
        System.out.println("Total Cost: " + total);
    }
}

