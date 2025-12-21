package ua.project.restaurant.model;

public class Payment {
    private double amount;
    private boolean paid;

    public Payment(double amount) {
        this.amount = amount;
        this.paid = false;
    }

    public void pay() {
        paid = true;
    }

    public boolean isPaid() {
        return paid;
    }
}
