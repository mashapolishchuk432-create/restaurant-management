package ua.project.restaurant.model;

public abstract class Employee {

    protected int id;
    protected String name;
    protected double salary;
    protected boolean active;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.active = true;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        active = false;
    }

    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + " | " + name + " | $" + salary;
    }
}
