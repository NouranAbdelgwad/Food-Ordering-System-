package ui.console;

import app.AppContext;
import exceptions.AppException;
import exceptions.NotFoundException;
import interfaces.PaymentMethod;
import models.Cart;
import models.CartItem;
import models.FoodItem;
import models.Order;
import models.OrderItem;
import models.Restaurant;
import models.User;
import services.AuthService;
import services.CartService;
import services.FoodService;
import services.OrderService;
import services.RestaurantService;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * OWNER: Member 9
 * PURPOSE: Customer menu: browse, cart, checkout, order history, logout. Calls services only.
 */
public class CustomerMenu {
    private final AuthService authService;
    private final RestaurantService restaurantService;
    private final FoodService foodService;
    private final CartService cartService;
    private final OrderService orderService;
    private final Scanner scanner;

    public CustomerMenu(AppContext ctx, Scanner scanner) {
        this.authService = ctx.getAuthService();
        this.restaurantService = ctx.getRestaurantService();
        this.foodService = ctx.getFoodService();
        this.cartService = ctx.getCartService();
        this.orderService = ctx.getOrderService();
        this.scanner = scanner;
    }

    public void start() {
        boolean running = true;
        while (running) {
            User user = authService.getCurrentUser();
            if (user == null) {
                System.out.println("You are not logged in.");
                return;
            }
            printMenu(user);
            int choice = readInt("Choose: ");
            try {
                switch (choice) {
                    case 1:  showRestaurants(); break;
                    case 2:  showRestaurantMenu(); break;
                    case 3:  searchRestaurants(); break;
                    case 4:  searchFood(); break;
                    case 5:  viewCart(); break;
                    case 6:  addToCart(); break;
                    case 7:  updateQuantity(); break;
                    case 8:  removeFromCart(); break;
                    case 9:  clearCart(); break;
                    case 10: checkout(); break;
                    case 11: showMyOrders(); break;
                    case 12: cancelOrder(); break;
                    case 0:
                        authService.logout();
                        System.out.println("Logged out. See you soon!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please choose a number from the menu.");
                }
            }  catch (AppException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
                }
        }
    }

    private void printMenu(User user) {
        System.out.println("\n=== Customer Menu | " + user.getName() + " ===");
        System.out.println(" 1. Browse restaurants");
        System.out.println(" 2. View a restaurant's menu");
        System.out.println(" 3. Search restaurants");
        System.out.println(" 4. Search food");
        System.out.println(" 5. View cart");
        System.out.println(" 6. Add item to cart");
        System.out.println(" 7. Update item quantity");
        System.out.println(" 8. Remove item from cart");
        System.out.println(" 9. Clear cart");
        System.out.println("10. Checkout");
        System.out.println("11. My orders");
        System.out.println("12. Cancel an order");
        System.out.println(" 0. Logout");
    }

    // ---------- browsing ----------

    private void showRestaurants() {
        printRestaurants(restaurantService.getAllRestaurants());
    }

    private void showRestaurantMenu() {
        int id = readInt("Restaurant ID: ");
        Restaurant restaurant = restaurantService.findRestaurantById(id)
                .orElseThrow(() -> new AppException("Restaurant with ID " + id + " was not found."));
        System.out.println("--- Menu of " + restaurant.getName() + " ---");
        printFoods(foodService.getMenu(id));
    }

    private void searchRestaurants() {
        String keyword = readNonEmpty("Search restaurants: ");
        printRestaurants(restaurantService.searchRestaurants(keyword));
    }

    private void searchFood() {
        String keyword = readNonEmpty("Search food: ");
        printFoods(foodService.searchFood(keyword));
    }

    // ---------- cart ----------

    private void viewCart() {
        printCart(cartService.getCart(customerId()));
    }

    private void addToCart() {
        int foodId = readInt("Food ID: ");
        int quantity = readInt("Quantity: ");
        cartService.addItem(customerId(), foodId, quantity);
        System.out.println("Added to cart: " + foodService.getFoodById(foodId).getName() + " x" + quantity);
    }

    private void updateQuantity() {
        Cart cart = cartService.getCart(customerId());
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        printCart(cart);
        int foodId = readInt("Food ID to update: ");
        int quantity = readInt("New quantity: ");
        cartService.updateQuantity(customerId(), foodId, quantity);
        System.out.println("Quantity updated.");
    }

    private void removeFromCart() {
        Cart cart = cartService.getCart(customerId());
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        printCart(cart);
        int foodId = readInt("Food ID to remove: ");
        cartService.removeItem(customerId(), foodId);
        System.out.println("Item removed.");
    }

    private void clearCart() {
        if (cartService.getCart(customerId()).isEmpty()) {
            System.out.println("Your cart is already empty.");
            return;
        }
        if (readYesNo("Clear the whole cart?")) {
            cartService.clearCart(customerId());
            System.out.println("Cart cleared.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    // ---------- checkout & orders ----------

    private void checkout() {
        Cart cart = cartService.getCart(customerId());
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty. Add items before checkout.");
            return;
        }
        printCart(cart);
        if (!readYesNo("Proceed to payment?")) {
            System.out.println("Checkout cancelled.");
            return;
        }
        PaymentMethod method = choosePaymentMethod();
        Order order = orderService.placeOrder(customerId(), method);
        System.out.println("Order placed successfully!");
        printOrder(order);
    }

    /**
     * TODO(Member 9): waiting for the PaymentMethod implementations (names/package) from Member 8.
     * Replace the body with a small menu that returns the chosen implementation.
     */
    private PaymentMethod choosePaymentMethod() {
        throw new AppException("Payment methods are not connected yet.");
    }

    private void showMyOrders() {
        List<Order> orders = orderService.getCustomerOrders(customerId());
        if (orders.isEmpty()) {
            System.out.println("You have no orders yet.");
            return;
        }
        for (Order order : orders) {
            printOrder(order);
        }
    }

    private void cancelOrder() {
        List<Order> orders = orderService.getCustomerOrders(customerId());
        if (orders.isEmpty()) {
            System.out.println("You have no orders yet.");
            return;
        }
        for (Order order : orders) {
            System.out.println("  #" + order.getId() + " | " + order.getStatus() + " | " + money(order.getTotal()));
        }
        int orderId = readInt("Order ID to cancel: ");
        boolean isMine = false;
        for (Order order : orders) {
            if (order.getId() == orderId) {
                isMine = true;
            }
        }
        if (!isMine) {
            throw new AppException("Order #" + orderId + " was not found in your orders.");
        }
        if (readYesNo("Cancel order #" + orderId + "?")) {
            Order cancelled = orderService.cancelOrder(orderId);
            System.out.println("Order #" + cancelled.getId() + " is now " + cancelled.getStatus() + ".");
        } else {
            System.out.println("Cancelled.");
        }
    }

    // ---------- input helpers ----------

    private String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String value = scanner.nextLine().trim().toLowerCase();
            if (value.equals("y") || value.equals("yes")) {
                return true;
            }
            if (value.equals("n") || value.equals("no")) {
                return false;
            }
            System.out.println("Please type y or n.");
        }
    }

    // ---------- printing helpers ----------

    private int customerId() {
        return authService.getCurrentUser().getId();
    }

    private static String money(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    private void printRestaurants(List<Restaurant> list) {
        if (list.isEmpty()) {
            System.out.println("No restaurants found.");
            return;
        }
        for (Restaurant r : list) {
            System.out.println("[" + r.getId() + "] " + r.getName() + " | " + r.getCuisine()
                    + " | " + r.getAddress() + " | rating " + r.getRating());
        }
    }

    private void printFoods(List<FoodItem> list) {
        if (list.isEmpty()) {
            System.out.println("No food items found.");
            return;
        }
        for (FoodItem f : list) {
            String restaurantName = restaurantService.findRestaurantById(f.getRestaurantId())
                    .map(Restaurant::getName).orElse("Unknown restaurant");
            System.out.println("[" + f.getId() + "] " + f.getName() + " | " + money(f.getPrice())
                    + " | " + restaurantName
                    + (f.getDescription().isEmpty() ? "" : " | " + f.getDescription()));
        }
    }

    private void printCart(Cart cart) {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        System.out.println("--- Your cart ---");
        for (CartItem item : cart.getItems()) {
            FoodItem f = item.getFoodItem();
            System.out.println("[" + f.getId() + "] " + f.getName() + " x" + item.getQuantity()
                    + " @ " + money(f.getPrice()) + " = " + money(item.getSubtotal()));
        }
        System.out.println("Total: " + money(cartService.calculateTotal(customerId())));
    }

    private void printOrder(Order order) {
        System.out.println("--- Order #" + order.getId() + " | " + order.getStatus() + " ---");
        for (OrderItem item : order.getItems()) {
            System.out.println("  " + item.getFoodItemName() + " x" + item.getQuantity()
                    + " @ " + money(item.getUnitPrice()) + " = " + money(item.getSubtotal()));
        }
        System.out.println("  Total: " + money(order.getTotal()));
    }
}