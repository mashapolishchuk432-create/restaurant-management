package ua.project.restaurant.model;


import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Dish> items = new ArrayList<>();

    public void addItem(Dish item) {
        items.add(item);
    }

    public double getTotal() {
        return items.stream().mapToDouble(Dish::getPrice).sum();
    }

    public String toString() {
        return "Order (" + getTotal() + " грн)";
    }
    public String toDetailedString() {
        StringBuilder sb = new StringBuilder();
        items.forEach(i -> sb.append(i).append(", "));
        sb.append(" | Сума: ").append(getTotal()).append(" грн");
        return sb.toString();
    }
}
