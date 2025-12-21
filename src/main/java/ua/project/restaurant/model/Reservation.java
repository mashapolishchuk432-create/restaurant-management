package ua.project.restaurant.model;

public class Reservation {
    private String customerName;
    private int tableNumber;

    public Reservation(String customerName, int tableNumber) {
        this.customerName = customerName;
        this.tableNumber = tableNumber;
    }

    public String toString() {
        return customerName + " (table " + tableNumber + ")";
    }
}
