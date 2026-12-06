import enums.OrderStatus;
import exceptions.AppException;
import interfaces.PaymentMethod;
import models.FoodItem;
import models.Order;
import repositories.FoodRepository;
import repositories.OrderRepository;
import repositories.UserRepository;
import services.AuthService;
import services.CartService;
import services.FoodService;
import services.OrderService;
import services.PaymentService;

import java.util.List;

public class OrderTest {
    static int passed = 0, failed = 0;

    static FoodService foodService;
    static CartService cartService;
    static AuthService authService;
    static OrderService orderService;
    static FoodItem burger, fries;
    static final int CUSTOMER = 2, OTHER_CUSTOMER = 3;

    static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("[PASS] " + name); }
        else    { failed++; System.out.println("[FAIL] " + name); }
    }

    static void expectError(String name, Runnable action) {
        try { action.run(); check(name + " (should throw)", false); }
        catch (AppException e) { check(name + " -> \"" + e.getMessage() + "\"", true); }
    }

    // fresh objects for every scenario, so tests do not affect each other
    static void reset() {
        foodService = new FoodService(new FoodRepository(), id -> id == 10); // only restaurant 10 exists
        burger = foodService.addFood("Burger", "Beef burger", 50.0, 10);
        fries = foodService.addFood("Fries", "Crispy fries", 20.0, 10);
        cartService = new CartService(foodService);
        authService = new AuthService(new UserRepository());
        orderService = new OrderService(new OrderRepository(), cartService, new PaymentService(), authService);
    }

    static PaymentMethod cash() { return new PaymentMethod.CashPayment(); }

    static Order placeSimpleOrder(int customerId) {
        cartService.addItem(customerId, burger.getId(), 2);
        return orderService.placeOrder(customerId, cash());
    }

    public static void main(String[] args) {
        System.out.println("=== Member 7: Order tests ===");

        // 1. successful order
        reset();
        Order o = placeSimpleOrder(CUSTOMER);
        check("1. order placed: id 1, PLACED, 1 item",
                o.getId() == 1 && o.getStatus() == OrderStatus.PLACED && o.getItems().size() == 1);
        check("1. cart is cleared after checkout", cartService.getCart(CUSTOMER).isEmpty());

        // 2. empty cart
        reset();
        expectError("2. empty cart checkout", () -> orderService.placeOrder(CUSTOMER, cash()));

        // 3. correct total (2 x 50 + 1 x 20 = 120)
        reset();
        cartService.addItem(CUSTOMER, burger.getId(), 2);
        cartService.addItem(CUSTOMER, fries.getId(), 1);
        Order o3 = orderService.placeOrder(CUSTOMER, cash());
        check("3. total is 120", o3.getTotal() == 120.0);

        // 4. old order keeps the old price after a menu change
        reset();
        Order o4 = placeSimpleOrder(CUSTOMER);
        foodService.updateFood(burger.getId(), "Big Burger", "Beef burger", 99.0);
        check("4. old order keeps name Burger", o4.getItems().get(0).getFoodItemName().equals("Burger"));
        check("4. old order keeps price 50", o4.getItems().get(0).getUnitPrice() == 50.0);
        check("4. old order total stays 100", o4.getTotal() == 100.0);

        // 5. order history
        reset();
        placeSimpleOrder(CUSTOMER);
        placeSimpleOrder(CUSTOMER);
        placeSimpleOrder(OTHER_CUSTOMER);
        List<Order> history = orderService.getCustomerOrders(CUSTOMER);
        check("5. customer sees only own 2 orders", history.size() == 2);
        check("5. history is in order (1 then 2)", history.get(0).getId() == 1 && history.get(1).getId() == 2);
        check("5. customer with no orders -> empty list", orderService.getCustomerOrders(99).isEmpty());

        // 6. cancel an eligible order
        reset();
        Order o6 = placeSimpleOrder(CUSTOMER);
        orderService.cancelOrder(o6.getId());
        check("6. PLACED order cancelled", o6.getStatus() == OrderStatus.CANCELLED);

        // 7. cancel not allowed
        reset();
        Order o7 = placeSimpleOrder(CUSTOMER);
        authService.login("admin", "admin123");
        orderService.updateStatus(o7.getId(), OrderStatus.PREPARING);
        expectError("7. cancel a PREPARING order", () -> orderService.cancelOrder(o7.getId()));
        check("7. status is still PREPARING", o7.getStatus() == OrderStatus.PREPARING);
        reset();
        Order o7b = placeSimpleOrder(CUSTOMER);
        orderService.cancelOrder(o7b.getId());
        expectError("7. cancel an already cancelled order", () -> orderService.cancelOrder(o7b.getId()));

        // 8. Admin updates status
        reset();
        Order o8 = placeSimpleOrder(CUSTOMER);
        authService.login("admin", "admin123");
        orderService.updateStatus(o8.getId(), OrderStatus.OUT_FOR_DELIVERY);
        check("8. admin set OUT_FOR_DELIVERY", o8.getStatus() == OrderStatus.OUT_FOR_DELIVERY);
        orderService.updateStatus(o8.getId(), OrderStatus.DELIVERED);
        expectError("8. DELIVERED order cannot change", () -> orderService.updateStatus(o8.getId(), OrderStatus.PREPARING));

        // 9. invalid order IDs
        reset();
        authService.login("admin", "admin123");
        expectError("9. cancel unknown order", () -> orderService.cancelOrder(999));
        expectError("9. update unknown order", () -> orderService.updateStatus(999, OrderStatus.PREPARING));
        expectError("9. get unknown order", () -> orderService.getOrderById(999));

        // 10. unauthorized operations
        reset();
        Order o10 = placeSimpleOrder(CUSTOMER);
        authService.login("customer", "1234");
        expectError("10. customer updates status", () -> orderService.updateStatus(o10.getId(), OrderStatus.PREPARING));
        expectError("10. customer lists all orders", () -> orderService.getAllOrders());
        check("10. status unchanged", o10.getStatus() == OrderStatus.PLACED);
        authService.logout();
        expectError("10. nobody logged in", () -> orderService.updateStatus(o10.getId(), OrderStatus.PREPARING));

        // extra: failed payment
        reset();
        cartService.addItem(CUSTOMER, burger.getId(), 2);
        expectError("extra. failed payment (bad card)",
                () -> orderService.placeOrder(CUSTOMER, new PaymentMethod.CardPayment("123")));
        check("extra. no order was created", orderService.getCustomerOrders(CUSTOMER).isEmpty());
        check("extra. cart is unchanged after failed payment", !cartService.getCart(CUSTOMER).isEmpty());
        Order paid = orderService.placeOrder(CUSTOMER, new PaymentMethod.CardPayment("1234567812345678"));
        check("extra. valid card works", paid.getStatus() == OrderStatus.PLACED);

        // extra: no payment method
        reset();
        cartService.addItem(CUSTOMER, burger.getId(), 1);
        expectError("extra. null payment method", () -> orderService.placeOrder(CUSTOMER, null));

        System.out.println("=== Passed: " + passed + " | Failed: " + failed + " ===");
    }
}