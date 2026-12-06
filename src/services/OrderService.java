package services;

import enums.OrderStatus;
import enums.PaymentStatus;
import exceptions.AppException;
import interfaces.PaymentMethod;
import models.Cart;
import models.CartItem;
import models.FoodItem;
import models.Order;
import models.OrderItem;
import models.Payment;
import repositories.OrderRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * OWNER: Member 7
 * PURPOSE: Checkout and order logic. NO printing, NO Scanner.
 * Checkout flow: check cart -> build snapshots -> pay -> save order -> clear cart.
 */
public class OrderService {
    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final PaymentService paymentService;
    private final AuthService authService;

    public OrderService(OrderRepository orderRepository, CartService cartService,
                        PaymentService paymentService, AuthService authService) {
        this.orderRepository = orderRepository;
        this.cartService = cartService;
        this.paymentService = paymentService;
        this.authService = authService;
    }

    // Turns the customer's cart into an order. Throws AppException if the cart is empty or payment fails.
    public Order placeOrder(int customerId, PaymentMethod method) {
        if (method == null) {
            throw new AppException("Please choose a payment method.");
        }
        Cart cart = cartService.getCart(customerId);
        if (cart.isEmpty()) {
            throw new AppException("Your cart is empty. Add items before checkout.");
        }

        // snapshot: copy the name and price as they are NOW
        List<OrderItem> items = new ArrayList<>();
        for (CartItem cartItem : cart.getItems()) {
            FoodItem food = cartItem.getFoodItem();
            items.add(new OrderItem(food.getName(), food.getPrice(), cartItem.getQuantity()));
        }

        Payment payment = paymentService.processPayment(cart.calculateTotal(), method);
        if (payment.getPaymentStatus() != PaymentStatus.SUCCESS) {
            throw new AppException("Payment failed. Your order was not placed and your cart is unchanged.");
        }

        Order order = new Order(orderRepository.nextId(), customerId, items);
        orderRepository.save(order);
        cartService.clearCart(customerId);
        return order;
    }

    // Order history of one customer, oldest first. Empty list if there are no orders.
    public List<Order> getCustomerOrders(int customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public Order getOrderById(int orderId) {
        Order order = orderRepository.findById(orderId);
        if (order == null) {
            throw new AppException("Order not found: " + orderId);
        }
        return order;
    }

    // Admin only.
    public List<Order> getAllOrders() {
        requireAdmin();
        return orderRepository.findAll();
    }

    // A customer can cancel only while the order is still PLACED.
    public Order cancelOrder(int orderId) {
        Order order = getOrderById(orderId);
        if (order.getStatus() != OrderStatus.PLACED) {
            throw new AppException("Only a PLACED order can be cancelled. This order is "
                    + order.getStatus() + ".");
        }
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
        return order;
    }

    // Admin only. Orders that are DELIVERED or CANCELLED are final.
    public Order updateStatus(int orderId, OrderStatus newStatus) {
        requireAdmin();
        if (newStatus == null) {
            throw new AppException("Status is required.");
        }
        Order order = getOrderById(orderId);
        if (order.getStatus() == OrderStatus.DELIVERED || order.getStatus() == OrderStatus.CANCELLED) {
            throw new AppException("This order is " + order.getStatus() + " and cannot be changed.");
        }
        order.setStatus(newStatus);
        orderRepository.save(order);
        return order;
    }

    private void requireAdmin() {
        if (!authService.isAdmin()) {
            throw new AppException("Access denied: only an Admin can do this.");
        }
    }
}
