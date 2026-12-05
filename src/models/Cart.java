package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cart {
    private final int customerId;
    private final List<CartItem> items = new ArrayList<>();

    public Cart(int customerId) {
        this.customerId = customerId;
    }

    public int getCustomerId() { return customerId; }

    // read-only view: no one outside can edit the list directly
    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public boolean isEmpty() { return items.isEmpty(); }

    // restaurant of the items in the cart, or -1 if empty
    public int getRestaurantId() {
        if (items.isEmpty()) return -1;
        return items.get(0).getFoodItem().getRestaurantId();
    }

    public CartItem findItem(int foodId) {
        for (CartItem ci : items) {
            if (ci.getFoodItem().getId() == foodId) return ci;
        }
        return null;
    }

    // if the food is already in the cart, increase quantity; else add a new line
    public void addItem(FoodItem food, int quantity) {
        CartItem existing = findItem(food.getId());
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + quantity);
        } else {
            items.add(new CartItem(food, quantity));
        }
    }

    public boolean removeItem(int foodId) {
        return items.removeIf(ci -> ci.getFoodItem().getId() == foodId);
    }

    public void clear() { items.clear(); }

    public double calculateTotal() {
        double total = 0;
        for (CartItem ci : items) total += ci.getSubtotal();
        return total;
    }
}