package services;

import enums.PaymentStatus;
import exceptions.AppException;
import interfaces.PaymentMethod;
import models.Payment;

import java.util.ArrayList;
import java.util.List;

public class PaymentService {

    private final List<Payment> payments = new ArrayList<>();
    private int nextId = 1;

    /**
     * Processes a simulated payment and returns the resulting Payment.
     * Status is SUCCESS or FAILED. Throws AppException for
     * invalid input (amount <= 0 or null method).
     */
    public Payment processPayment(double amount, PaymentMethod method) throws AppException {
        if (amount <= 0) {
            throw new AppException("Amount must be greater than zero.");
        }
        if (method == null) {
            throw new AppException("Payment method is required.");
        }

        boolean success = method.pay(amount);
        PaymentStatus status = success ? PaymentStatus.SUCCESS : PaymentStatus.FAILED;

        Payment payment = new Payment(nextId++, amount, method.getClass().getSimpleName(), status);
        payments.add(payment);
        return payment;
    }

    public Payment getPaymentById(int id) {
        for (Payment p : payments) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public List<Payment> getAllPayments() {
        return new ArrayList<>(payments);
    }
}