package gui;

import exceptions.NotFoundException;
import models.CartItem;
import services.CartService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CartModel {

    public static class Line {
        private final int foodId;
        private final String name;
        private final String restaurant;
        private final double price;
        private final int quantity;

        public Line(int foodId, String name, String restaurant, double price, int quantity) {
            this.foodId = foodId;
            this.name = name;
            this.restaurant = restaurant;
            this.price = price;
            this.quantity = quantity;
        }

        public int getFoodId() { return foodId; }
        public String getName() { return name; }
        public String getRestaurant() { return restaurant; }
        public double getPrice() { return price; }
        public int getQuantity() { return quantity; }
        public double getSubtotal() { return price * quantity; }
    }

    private final CartService cartService;
    private final int customerId;
    private final DataStore store;

    public CartModel(CartService cartService, int customerId, DataStore store) {
        this.cartService = cartService;
        this.customerId = customerId;
        this.store = store;
    }

    public void add(String name, String restaurant, double price, int quantity) {
        cartService.addItem(customerId, findFoodId(name, restaurant), quantity);
    }

    public void remove(Line line) {
        cartService.removeItem(customerId, line.getFoodId());
    }

    public void clear() {
        cartService.clearCart(customerId);
    }

    public boolean isEmpty() {
        return cartService.getCart(customerId).isEmpty();
    }

    public List<Line> getLines() {
        Map<Integer, String> restaurantNames = new HashMap<>();
        for (DataStore.Restaurant r : store.getRestaurants()) {
            restaurantNames.put(r.getId(), r.getName());
        }

        List<Line> lines = new ArrayList<>();
        for (CartItem item : cartService.getCart(customerId).getItems()) {
            lines.add(new Line(
                    item.getFoodItem().getId(),
                    item.getFoodItem().getName(),
                    restaurantNames.getOrDefault(item.getFoodItem().getRestaurantId(), "?"),
                    item.getFoodItem().getPrice(),
                    item.getQuantity()));
        }
        return lines;
    }

    public String getRestaurant() {
        List<Line> lines = getLines();
        return lines.isEmpty() ? null : lines.get(0).getRestaurant();
    }

    public double getTotal() {
        return cartService.calculateTotal(customerId);
    }

    private int findFoodId(String name, String restaurant) {
        for (DataStore.FoodItem f : store.getMenu(restaurant)) {
            if (f.getName().equals(name)) return f.getId();
        }
        throw new NotFoundException("\"" + name + "\" is not available in " + restaurant + ".");
    }
}