package ua.project.restaurant.model;

public class Waiter extends Employee {

    private int tablesAssigned;

    public Waiter(int id, String name, double salary) {
        super(id, name, salary);
        this.tablesAssigned = 0;
    }

    public void assignTable() {
        tablesAssigned++;
    }

    public void releaseTable() {
        if (tablesAssigned > 0) {
            tablesAssigned--;
        }
    }

    public boolean isAvailable() {
        return tablesAssigned < 5;
    }

    @Override
    public String getRole() {
        return "Офіціант";
    }
}
