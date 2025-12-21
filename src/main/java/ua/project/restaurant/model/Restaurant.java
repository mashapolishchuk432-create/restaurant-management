package ua.project.restaurant.model;

import ua.project.restaurant.service.EmployeeService;
import ua.project.restaurant.service.OrderService;
import ua.project.restaurant.service.PaymentService;
import ua.project.restaurant.service.ReservationService;

public class Restaurant {

    private ReservationService reservationService;
    private EmployeeService employeeService;
    private OrderService orderService;
    private PaymentService paymentService; // <--- Додали

    public Restaurant() {
        reservationService = new ReservationService();
        employeeService = new EmployeeService();
        orderService = new OrderService();
        paymentService = new PaymentService(); // <--- Ініціалізація
    }

    public ReservationService getReservationService() {
        return reservationService;
    }

    public EmployeeService getEmployeeService() {
        return employeeService;
    }

    public OrderService getOrderService() {
        return orderService;
    }

    public PaymentService getPaymentService() { // <--- Геттер
        return paymentService;
    }
}