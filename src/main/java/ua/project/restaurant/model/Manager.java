package ua.project.restaurant.model;

public class Manager extends Employee {

    public Manager(int id, String name, double salary) {
        super(id, name, salary);
    }

    public void approveReservation() {
        // логіка може бути розширена
    }

    @Override
    public String getRole() {
        return "Менеджер";
    }
}
