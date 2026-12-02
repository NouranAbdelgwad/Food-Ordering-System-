package interfaces;

/**
 * PURPOSE: Payment strategy (polymorphism).
 */
public interface PaymentMethod {
    boolean pay(double amount);
}
