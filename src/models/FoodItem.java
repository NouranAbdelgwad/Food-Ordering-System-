package models;

import exceptions.ValidationException;

/** A menu item that belongs to exactly one restaurant (linked through restaurantId). */
public class FoodItem {
    public static final int MAX_NAME_LENGTH = 100;
    public static final double MAX_PRICE = 100_000.0;

    private final int id;
    private final int restaurantId;
    private String name;
    private String description;
    private double price;

    public FoodItem(int id, String name, String description, double price, int restaurantId) {
        if (id <= 0) {
            throw new ValidationException("Food ID must be a positive number.");
        }
        if (restaurantId <= 0) {
            throw new ValidationException("Restaurant ID must be a positive number.");
        }
        this.id = id;
        this.restaurantId = restaurantId;
        this.name = validateName(name);
        this.description = normalizeDescription(description);
        this.price = validatePrice(price);
    }

    // ---- validation (static so FoodService can validate BEFORE creating/modifying anything) ----

    /** @return the trimmed name, or throws ValidationException */
    public static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Food name cannot be empty.");
        }
        String trimmed = name.trim();
        if (trimmed.length() > MAX_NAME_LENGTH) {
            throw new ValidationException("Food name cannot be longer than " + MAX_NAME_LENGTH + " characters.");
        }
        return trimmed;
    }

    /** @return the price rounded to 2 decimals, or throws ValidationException */
    public static double validatePrice(double price) {
        if (Double.isNaN(price) || Double.isInfinite(price)) {
            throw new ValidationException("Price must be a valid number.");
        }
        double rounded = Math.round(price * 100.0) / 100.0;
        if (rounded <= 0) {
            throw new ValidationException("Price must be greater than zero.");
        }
        if (rounded > MAX_PRICE) {
            throw new ValidationException("Price cannot be greater than " + (long) MAX_PRICE + ".");
        }
        return rounded;
    }

    /** @return the trimmed description ("" if null) */
    public static String normalizeDescription(String description) {
        return (description == null) ? "" : description.trim();
    }

    // ---- getters / setters ----

    public int getId() { return id; }

    public int getRestaurantId() { return restaurantId; }

    public String getName() { return name; }

    public String getDescription() { return description; }

    public double getPrice() { return price; }

    public void setName(String name) {
        this.name = validateName(name);
    }

    public void setDescription(String description) {
        this.description = normalizeDescription(description);
    }

    public void setPrice(double price) {
        this.price = validatePrice(price);
    }

    @Override
    public String toString() {
        return String.format("FoodItem[id=%d, name=%s, price=%.2f, restaurantId=%d]",
                id, name, price, restaurantId);
    }
}
