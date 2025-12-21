package ua.project.restaurant.service;

import ua.project.restaurant.model.Payment;

public class PaymentService {
    public Payment createPayment(double amount) {
        Payment payment = new Payment(amount);
        payment.pay();
        return payment;
    }
}
