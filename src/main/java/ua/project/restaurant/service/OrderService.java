package ua.project.restaurant.service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import ua.project.restaurant.model.Dish;
import ua.project.restaurant.model.Order;

public class OrderService {

    private ObservableList<Order> orders = FXCollections.observableArrayList();
    private Order currentOrder = new Order();

    public void addToCurrentOrder(Dish item) {
        currentOrder.addItem(item);
    }

    public void confirmOrder() {
        orders.add(currentOrder);
        currentOrder = new Order();
    }

    public ObservableList<Order> getOrders() {
        return orders;
    }

    public Order getCurrentOrder() {
        return currentOrder;
    }
}
