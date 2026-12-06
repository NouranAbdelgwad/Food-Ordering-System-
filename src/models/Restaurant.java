package models;

/**
 * Represents a restaurant in the Online Food Ordering System.
 *
 * INTEGRATION NOTE (confirm with Member 4): the restaurant id is an int.
 * FoodItem should store it as: private int restaurantId;
 */
public final class Restaurant {

    public static final double MIN_RATING = 0.0;
    public static final double MAX_RATING = 5.0;

    private int id;
    private String name;
    private String cuisine;
    private String address;
    private double rating;

    /** Creates a restaurant with a starting rating of 0.0. */
    public Restaurant(int id, String name, String cuisine, String address) {
        this(id, name, cuisine, address, MIN_RATING);
    }

    /** Creates a restaurant. Throws IllegalArgumentException if any value is invalid. */
    public Restaurant(int id, String name, String cuisine, String address, double rating) {
        setId(id);
        setName(name);
        setCuisine(cuisine);
        setAddress(address);
        setRating(rating);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Restaurant ID must be a positive number.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = requireText(name, "Restaurant name");
    }

    public String getCuisine() {
        return cuisine;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = requireText(cuisine, "Cuisine");
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = requireText(address, "Address");
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        if (Double.isNaN(rating) || rating < MIN_RATING || rating > MAX_RATING) {
            throw new IllegalArgumentException(
                    "Rating must be between " + MIN_RATING + " and " + MAX_RATING + ".");
        }
        this.rating = rating;
    }

    /** Rejects null/blank text and returns the trimmed value. */
    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be empty.");
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return "Restaurant{id=" + id
                + ", name='" + name + '\''
                + ", cuisine='" + cuisine + '\''
                + ", address='" + address + '\''
                + ", rating=" + rating + '}';
    }
}



