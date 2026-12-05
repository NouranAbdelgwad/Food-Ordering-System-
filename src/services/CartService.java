package services;

import exceptions.AppException;
import exceptions.NotFoundException;
import models.Cart;
import models.CartItem;
import models.FoodItem;

import java.util.HashMap;
import java.util.Map;

public class CartService {
    private final FoodService foodService;
    private final Map<Integer, Cart> carts = new HashMap<>(); // customerId -> Cart

    public CartService(FoodService foodService) {
        this.foodService = foodService;
    }

    public void addItem(int customerId, int foodId, int quantity) {
        checkQuantity(quantity);
        FoodItem food;
        try {
            food = foodService.getFoodById(foodId);
        } catch (NotFoundException e) {
            throw new AppException(e.getMessage());
        }
        Cart cart = getCart(customerId);
        if (!cart.isEmpty() && cart.getRestaurantId() != food.getRestaurantId()) {
            throw new AppException("Your cart has items from another restaurant. "
                    + "Clear the cart first or order from the same restaurant.");
        }
        cart.addItem(food, quantity);
    }

    public void removeItem(int customerId, int foodId) {
        if (!getCart(customerId).removeItem(foodId)) {
            throw new AppException("This item is not in your cart.");
        }
    }

    public void updateQuantity(int customerId, int foodId, int newQuantity) {
        checkQuantity(newQuantity);
        CartItem item = getCart(customerId).findItem(foodId);
        if (item == null) {
            throw new AppException("This item is not in your cart.");
        }
        item.setQuantity(newQuantity);
    }

    // creates an empty cart the first time a customer asks for it
    public Cart getCart(int customerId) {
        return carts.computeIfAbsent(customerId, Cart::new);
    }

    public double calculateTotal(int customerId) {
        return getCart(customerId).calculateTotal();
    }

    public void clearCart(int customerId) {
        getCart(customerId).clear();
    }

    private void checkQuantity(int quantity) {
        if (quantity <= 0) {
            throw new AppException("Quantity must be greater than 0.");
        }
    }
}