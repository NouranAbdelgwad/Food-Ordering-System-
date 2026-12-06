import exceptions.AppException;
import models.Cart;
import repositories.FoodRepository;
import services.CartService;
import services.FoodService;

public class CartTest {
    static int passed = 0, failed = 0;

    static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("[PASS] " + name); }
        else    { failed++; System.out.println("[FAIL] " + name); }
    }

    static void expectError(String name, Runnable action) {
        try { action.run(); check(name + " (should throw)", false); }
        catch (AppException e) { check(name + " -> \"" + e.getMessage() + "\"", true); }
    }

    public static void main(String[] args) {
        System.out.println("=== Member 6: Cart tests ===");

        FoodService foodService = new FoodService(new FoodRepository(), id -> true);
        foodService.addFood("Burger", "Beef burger", 50.0, 10);  // id 1
        foodService.addFood("Fries", "Crispy fries", 20.0, 10);  // id 2
        foodService.addFood("Pizza", "Cheese pizza", 100.0, 20); // id 3, other restaurant
        CartService cartService = new CartService(foodService);
        int customer = 1;

        cartService.addItem(customer, 1, 2);
        check("add item -> total 100", cartService.calculateTotal(customer) == 100.0);

        cartService.addItem(customer, 1, 1);
        check("add same item again -> quantity 3",
                cartService.getCart(customer).findItem(1).getQuantity() == 3);

        cartService.addItem(customer, 2, 2);
        check("two lines, total 190", cartService.calculateTotal(customer) == 190.0);

        cartService.updateQuantity(customer, 1, 1);
        check("update quantity -> total 90", cartService.calculateTotal(customer) == 90.0);

        cartService.removeItem(customer, 2);
        check("remove item -> total 50", cartService.calculateTotal(customer) == 50.0);

        expectError("quantity 0", () -> cartService.addItem(customer, 1, 0));
        expectError("negative quantity", () -> cartService.addItem(customer, 1, -5));
        expectError("update to 0", () -> cartService.updateQuantity(customer, 1, 0));
        expectError("unknown food id", () -> cartService.addItem(customer, 999, 1));
        expectError("remove item not in cart", () -> cartService.removeItem(customer, 2));
        expectError("mixed restaurants", () -> cartService.addItem(customer, 3, 1));

        cartService.clearCart(customer);
        Cart c = cartService.getCart(customer);
        check("clear cart -> empty, total 0", c.isEmpty() && c.calculateTotal() == 0.0);

        cartService.addItem(customer, 3, 1);
        check("after clear, other restaurant allowed", cartService.getCart(customer).getRestaurantId() == 20);

        check("customers have separate carts", cartService.getCart(2).isEmpty());

        System.out.println("=== Passed: " + passed + " | Failed: " + failed + " ===");
    }
}