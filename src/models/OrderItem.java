package models;

/**
 * OWNER: Member 7
 * PURPOSE: Snapshot of item NAME and PRICE at checkout
 * (price edits later must not change old orders).
 */
public class OrderItem {
    private final String foodItemName;
    private final double unitPrice;
    private final int quantity;

    public OrderItem(String foodItemName, double unitPrice, int quantity) {
        if (foodItemName == null || foodItemName.trim().isEmpty()) {
            throw new IllegalArgumentException("Food item name cannot be empty.");
        }
        if (unitPrice <= 0) {
            throw new IllegalArgumentException("Unit price must be greater than 0.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0.");
        }
        this.foodItemName = foodItemName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getFoodItemName() { return foodItemName; }

    public double getUnitPrice() { return unitPrice; }

    public int getQuantity() { return quantity; }

    public double getSubtotal() {
        return unitPrice * quantity;
    }
}