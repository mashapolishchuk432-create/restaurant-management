package ua.project.restaurant.ui;

import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import ua.project.restaurant.model.Dish;
import ua.project.restaurant.model.Order;
import ua.project.restaurant.service.OrderService;

public class MainWindow {

    private VBox root = new VBox(10);
    private OrderService orderService = new OrderService();

    public MainWindow() {

        // ===== МЕНЮ =====
        TextField dishName = new TextField();
        dishName.setPromptText("Назва страви");

        TextField price = new TextField();
        price.setPromptText("Ціна");

        Button addToOrder = new Button("Додати в замовлення");

        ListView<String> currentOrderView = new ListView<>();

        addToOrder.setOnAction(e -> {
            try {
                Dish item = new Dish(
                        dishName.getText(),
                        Double.parseDouble(price.getText())
                );
                orderService.addToCurrentOrder(item);
                currentOrderView.getItems().add(item.toString());
            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, "Некоректні дані").show();
            }
        });

        // ===== ПІДТВЕРДЖЕННЯ =====
        Button confirmOrder = new Button("Підтвердити замовлення");

        ListView<String> ordersView = new ListView<>();

        confirmOrder.setOnAction(e -> {
            Order order = orderService.getCurrentOrder();
            if (order.getTotal() == 0) return;

            orderService.confirmOrder();
            ordersView.getItems().add(order.toDetailedString());
            currentOrderView.getItems().clear();
        });

        // ===== ОПЛАТА =====
        Button pay = new Button("Оплатити замовлення");

        pay.setOnAction(e -> {
            int index = ordersView.getSelectionModel().getSelectedIndex();
            if (index >= 0) {
                ordersView.getItems().set(index,
                        ordersView.getItems().get(index) + " ✔ ОПЛАЧЕНО");
            }
        });

        root.getChildren().addAll(
                new Label("Менеджер ресторану"),

                new Label("Меню / Додавання"),
                dishName, price, addToOrder,

                new Label("Поточне замовлення"),
                currentOrderView,
                confirmOrder,

                new Label("Всі замовлення"),
                ordersView,
                pay
        );
    }

    public Parent getRoot() {
        return root;
    }
}
