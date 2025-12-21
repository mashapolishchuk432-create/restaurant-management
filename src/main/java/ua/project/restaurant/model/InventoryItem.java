package ua.project.restaurant.model;

public class InventoryItem {
    private String name;
    private int quantity;

    public InventoryItem(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public void decrease(int amount) {
        quantity -= amount;
    }

    public String toString() {
        return name + ": " + quantity;
    }
}
