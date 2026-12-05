package exceptions;

/** Thrown when input data (name, price, quantity, ...) is invalid. Shared class: owned by Member 1. */
public class ValidationException extends IllegalArgumentException {
    private static final long serialVersionUID = 1L;

    public ValidationException(String message) {
        super(message);
    }
}
