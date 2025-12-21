package ua.project.restaurant.model;

public class Waiter extends Employee {

    public Waiter(String name, double salary) {
        super(name, salary);
    }

    @Override
    public String getRole() {
        return "Waiter";
    }
}
