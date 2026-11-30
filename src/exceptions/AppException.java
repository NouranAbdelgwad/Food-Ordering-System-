package exceptions;

/**
 * OWNER: Member 1. Shared exception for expected errors
 * (invalid input, unknown ID, not logged in...). Services THROW it, the UI CATCHES it
 * and prints e.getMessage().  Example: throw new AppException("Quantity must be > 0");
 */
public class AppException extends RuntimeException {
    public AppException(String message) { super(message); }
}
