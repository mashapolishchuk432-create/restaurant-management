package ua.project.restaurant.model;

public class Manager extends Employee {

    public Manager(String name, double salary) {
        super(name, salary);
    }

    @Override
    public String getRole() {
        return "Manager";
    }
}
