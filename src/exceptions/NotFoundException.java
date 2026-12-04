package exceptions;

/** Thrown when an entity (food item, restaurant, ...) with the given ID does not exist. Shared class: owned by Member 1. */
public class NotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public NotFoundException(String message) {
        super(message);
    }
}
