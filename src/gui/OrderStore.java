package gui;

import enums.OrderStatus;
import exceptions.AppException;
import interfaces.PaymentMethod;
import models.OrderItem;
import models.User;
import services.AuthService;
import services.CustomerService;
import services.OrderService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class OrderStore {

    public static class Order {
        private final int id;
        private final String customer;
        private final String items;
        private final double total;
        private final String status;

        public Order(int id, String customer, String items, double total, String status) {
            this.id = id;
            this.customer = customer;
            this.items = items;
            this.total = total;
            this.status = status;
        }

        public int getId() { return id; }
        public String getCustomer() { return customer; }
        public String getItems() { return items; }
        public double getTotal() { return total; }
        public String getStatus() { return status; }
    }

    private final OrderService orderService;
    private final AuthService authService;
    private final CustomerService customerService;

    public OrderStore(OrderService orderService, AuthService authService,
                      CustomerService customerService) {
        this.orderService = orderService;
        this.authService = authService;
        this.customerService = customerService;
    }
    public List<Order> getAll() {
        List<models.Order> source;
        if (authService.isAdmin()) {
            source = orderService.getAllOrders();
        } else {
            User user = authService.getCurrentUser();
            source = (user == null) ? new ArrayList<>() : orderService.getCustomerOrders(user.getId());
        }

        Map<Integer, String> names = new HashMap<>();
        List<Order> list = new ArrayList<>();
        for (models.Order m : source) {
            String customer = names.computeIfAbsent(m.getCustomerId(), this::usernameOf);
            list.add(toGui(m, customer));
        }
        return list;
    }

    public Order place(PaymentMethod method) {
        User user = authService.getCurrentUser();
        if (user == null) {
            throw new AppException("Please login first.");
        }
        models.Order saved = orderService.placeOrder(user.getId(), method);
        return toGui(saved, user.getUsername());
    }
    public void updateStatus(Order order, String displayStatus) {
        orderService.updateStatus(order.getId(), toEnum(displayStatus));
    }
    public void cancel(Order order) {
        if (authService.isAdmin()) {
            orderService.updateStatus(order.getId(), OrderStatus.CANCELLED);
        } else {
            orderService.cancelOrder(order.getId());
        }
    }
    private String usernameOf(int customerId) {
        try {
            return customerService.getProfile(customerId).getUsername();
        } catch (RuntimeException e) {
            return "Customer #" + customerId;
        }
    }

    private Order toGui(models.Order m, String customer) {
        StringBuilder items = new StringBuilder();
        for (OrderItem item : m.getItems()) {
            if (items.length() > 0) items.append(", ");
            items.append(item.getQuantity()).append("x ").append(item.getFoodItemName());
        }
        return new Order(m.getId(), customer, items.toString(), m.getTotal(), toDisplay(m.getStatus()));
    }

    private static String toDisplay(OrderStatus status) {
        switch (status) {
            case PLACED:           return "Pending";
            case PREPARING:        return "Preparing";
            case OUT_FOR_DELIVERY: return "On the way";
            case DELIVERED:        return "Delivered";
            case CANCELLED:        return "Cancelled";
            default:               return status.name();
        }
    }

    private static OrderStatus toEnum(String display) {
        switch (display) {
            case "Pending":    return OrderStatus.PLACED;
            case "Preparing":  return OrderStatus.PREPARING;
            case "On the way": return OrderStatus.OUT_FOR_DELIVERY;
            case "Delivered":  return OrderStatus.DELIVERED;
            case "Cancelled":  return OrderStatus.CANCELLED;
            default: throw new AppException("Unknown status: " + display);
        }
    }
}