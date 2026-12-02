package interfaces;

/**
 * OWNER: Member 8
 * PURPOSE: Payment strategy (polymorphism).
 */
public interface PaymentMethod {
    boolean pay(double amount);
}
