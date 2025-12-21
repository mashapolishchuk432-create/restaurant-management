package ua.project.restaurant.ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import ua.project.restaurant.model.*;
import ua.project.restaurant.service.EmployeeService;
import ua.project.restaurant.service.OrderService;
import ua.project.restaurant.service.PaymentService;
import ua.project.restaurant.service.ReservationService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class MainWindow {

    private final Stage stage;
    private final Restaurant restaurant;

    public MainWindow(Stage stage, Restaurant restaurant) {
        this.stage = stage;
        this.restaurant = restaurant;
        initUI();
    }

    private void initUI() {
        TabPane tabs = new TabPane();

        tabs.getTabs().addAll(
                createReservationTab(),
                createEmployeeTab(),
                createOrderTab()
        );

        Scene scene = new Scene(tabs, 950, 600);
        stage.setTitle("Restaurant Management System");
        stage.setScene(scene);
        stage.show();
    }

    // ===================== ORDERS (ЗАМОВЛЕННЯ ТА МЕНЮ) =====================

    private Tab createOrderTab() {
        OrderService orderService = restaurant.getOrderService();
        PaymentService paymentService = restaurant.getPaymentService();

        // --- ЛІВА ЧАСТИНА: МЕНЮ ---
        ListView<Dish> menuList = new ListView<>();
        // Початкові дані
        menuList.getItems().addAll(
                new Dish("Борщ", 120.00),
                new Dish("Вареники", 95.00),
                new Dish("Цезар", 180.00),
                new Dish("Кава", 50.00)
        );

        // Поля для додавання нової страви
        TextField newDishName = new TextField();
        newDishName.setPromptText("Назва страви");

        TextField newDishPrice = new TextField();
        newDishPrice.setPromptText("Ціна");

        Button addDishBtn = new Button("Додати страву в меню");
        Button removeDishBtn = new Button("Видалити з меню");
        Button addToOrderBtn = new Button("Додати в кошик ->");

        // Логіка додавання нової страви в меню
        addDishBtn.setOnAction(e -> {
            try {
                String name = newDishName.getText();
                double price = Double.parseDouble(newDishPrice.getText());

                if (name.isBlank() || price <= 0) {
                    showAlert("Помилка", "Некоректна назва або ціна");
                    return;
                }

                menuList.getItems().add(new Dish(name, price));
                newDishName.clear();
                newDishPrice.clear();
            } catch (NumberFormatException ex) {
                showAlert("Помилка", "Ціна має бути числом");
            }
        });

        // Логіка видалення страви з меню
        removeDishBtn.setOnAction(e -> {
            Dish selected = menuList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                menuList.getItems().remove(selected);
            }
        });

        // --- ПРАВА ЧАСТИНА: КОШИК ---
        ListView<String> currentOrderView = new ListView<>();
        Label totalLabel = new Label("Сума: 0.00 грн");

        ComboBox<String> paymentMethod = new ComboBox<>();
        paymentMethod.getItems().addAll("Готівка", "Картка");
        paymentMethod.setValue("Готівка");

        Button payBtn = new Button("Оплатити замовлення");

        // Логіка додавання в кошик
        addToOrderBtn.setOnAction(e -> {
            Dish selectedDish = menuList.getSelectionModel().getSelectedItem();
            if (selectedDish != null) {
                orderService.addToCurrentOrder(selectedDish);
                currentOrderView.getItems().add(selectedDish.toString());
                totalLabel.setText("Сума: " + orderService.getCurrentOrder().getTotal() + " грн");
            }
        });

        // Логіка оплати
        payBtn.setOnAction(e -> {
            if (currentOrderView.getItems().isEmpty()) {
                showAlert("Помилка", "Кошик порожній");
                return;
            }

            double amount = orderService.getCurrentOrder().getTotal();

            // Використовуємо PaymentService
            Payment payment = paymentService.createPayment(amount);

            if (payment.isPaid()) {
                orderService.confirmOrder(); // Зберігаємо історію

                String method = paymentMethod.getValue();
                showAlert("Успіх", "Оплата " + amount + " грн пройшла успішно (" + method + ")");

                // Очищення
                currentOrderView.getItems().clear();
                totalLabel.setText("Сума: 0.00 грн");
            }
        });

        // --- КОМПОНОВКА (LAYOUT) ---

        // Панель редагування меню
        VBox menuEditBox = new VBox(5, newDishName, newDishPrice, addDishBtn, removeDishBtn);

        VBox leftSide = new VBox(10,
                new Label("Меню ресторану:"),
                menuList,
                menuEditBox,
                new Separator(),
                addToOrderBtn
        );

        VBox rightSide = new VBox(10,
                new Label("Поточне замовлення:"),
                currentOrderView,
                totalLabel,
                new Label("Спосіб оплати:"),
                paymentMethod,
                payBtn
        );

        // Розтягування
        VBox.setVgrow(menuList, Priority.ALWAYS);
        VBox.setVgrow(currentOrderView, Priority.ALWAYS);
        HBox.setHgrow(leftSide, Priority.ALWAYS);
        HBox.setHgrow(rightSide, Priority.ALWAYS);

        HBox root = new HBox(20, leftSide, rightSide);
        root.setPadding(new Insets(10));

        return new Tab("Замовлення", root);
    }

    // ===================== RESERVATIONS =====================

    private Tab createReservationTab() {
        ReservationService service = restaurant.getReservationService();

        TextField nameField = new TextField();
        nameField.setPromptText("Імʼя клієнта");

        TextField tableField = new TextField();
        tableField.setPromptText("№ столика");

        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("Дата");

        TextField timeField = new TextField();
        timeField.setPromptText("Час (HH:mm)");

        Button reserveBtn = new Button("Зарезервувати");
        Button cancelBtn = new Button("Скасувати");

        ListView<Reservation> list = new ListView<>();
        refreshReservations(list);

        reserveBtn.setOnAction(e -> {
            try {
                String name = nameField.getText();
                int table = Integer.parseInt(tableField.getText());
                LocalDate date = datePicker.getValue();
                LocalTime startTime = LocalTime.parse(timeField.getText());

                if (name.isBlank() || date == null) {
                    throw new IllegalArgumentException();
                }

                if (startTime.isBefore(LocalTime.of(10, 0)) ||
                        startTime.isAfter(LocalTime.of(22, 0))) {
                    showAlert("Помилка", "Ресторан працює з 10:00 до 22:00");
                    return;
                }

                LocalTime endTime = startTime.plusHours(2);
                boolean success = service.reserveTable(table, name, date, startTime, endTime);

                if (!success) {
                    showAlert("Зайнято", "Цей столик уже зарезервований або час некоректний");
                    return;
                }

                refreshReservations(list);
                clearFields(nameField, tableField, timeField);
                datePicker.setValue(null);

            } catch (NumberFormatException | DateTimeParseException ex) {
                showAlert("Формат", "Перевір формат даних (Час: HH:mm)");
            } catch (IllegalArgumentException ex) {
                showAlert("Помилка", "Заповніть усі поля");
            }
        });

        cancelBtn.setOnAction(e -> {
            Reservation selected = list.getSelectionModel().getSelectedItem();
            if (selected != null) {
                service.cancelReservation(selected.getId());
                refreshReservations(list);
            }
        });

        VBox form = new VBox(10,
                nameField, tableField, datePicker, timeField,
                reserveBtn, cancelBtn
        );

        HBox root = new HBox(20, form, list);
        root.setPadding(new Insets(10));

        return new Tab("Резервації", root);
    }

    private void refreshReservations(ListView<Reservation> list) {
        list.getItems().setAll(
                restaurant.getReservationService().getAllReservations()
        );
    }

    // ===================== EMPLOYEES =====================

    private Tab createEmployeeTab() {
        EmployeeService service = restaurant.getEmployeeService();

        TextField nameField = new TextField();
        nameField.setPromptText("Імʼя");

        TextField salaryField = new TextField();
        salaryField.setPromptText("Зарплата");

        ComboBox<String> roleBox = new ComboBox<>();
        roleBox.getItems().addAll("Офіціант", "Менеджер");
        roleBox.setValue("Офіціант");

        Button addBtn = new Button("Додати");
        Button removeBtn = new Button("Видалити");

        ListView<Employee> list = new ListView<>();
        refreshEmployees(list);

        addBtn.setOnAction(e -> {
            try {
                String name = nameField.getText();
                double salary = Double.parseDouble(salaryField.getText());

                if (name.isBlank() || salary <= 0) {
                    throw new IllegalArgumentException();
                }

                int id = service.generateId();
                Employee emp;

                if (roleBox.getValue().equals("Офіціант")) {
                    emp = new Waiter(id, name, salary);
                } else {
                    emp = new Manager(id, name, salary);
                }

                service.addEmployee(emp);
                refreshEmployees(list);
                nameField.clear();
                salaryField.clear();

            } catch (Exception ex) {
                showAlert("Помилка", "Некоректні дані працівника");
            }
        });

        removeBtn.setOnAction(e -> {
            Employee selected = list.getSelectionModel().getSelectedItem();
            if (selected != null) {
                service.removeEmployee(selected.getId());
                refreshEmployees(list);
            }
        });

        VBox form = new VBox(10,
                nameField, salaryField, roleBox,
                addBtn, removeBtn
        );

        HBox root = new HBox(20, form, list);
        root.setPadding(new Insets(10));

        return new Tab("Працівники", root);
    }

    private void refreshEmployees(ListView<Employee> list) {
        list.getItems().setAll(
                restaurant.getEmployeeService().getAllEmployees()
        );
    }

    // ===================== HELPERS =====================

    private void showAlert(String title, String text) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(text);
        alert.showAndWait();
    }

    private void clearFields(TextField... fields) {
        for (TextField f : fields) {
            f.clear();
        }
    }
}