package models;

import enums.PaymentStatus;
import exceptions.AppException;

public class Payment {

    private int id;
    private double amount;
    private String paymentMethod;
    private PaymentStatus paymentStatus;

    public Payment(int id, double amount, String paymentMethod, PaymentStatus paymentStatus)
            throws AppException {
        if (amount <= 0) {
            throw new AppException("Amount must be greater than zero.");
        }
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new AppException("Payment method cannot be empty.");
        }
        this.id = id;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public String toString() {
        return "Payment{id=" + id + ", amount=" + amount
                + ", method=" + paymentMethod + ", status=" + paymentStatus + "}";
    }
}
