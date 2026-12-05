package repositories;

import models.Order;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * OWNER: Member 7
 * PURPOSE: Stores orders in memory. No business rules here, only storage.
 */
public class OrderRepository {
    private final Map<Integer, Order> orders = new LinkedHashMap<>(); // orderId -> Order
    private int nextId = 1;

    // gives the next free order ID (1, 2, 3, ...)
    public int nextId() {
        return nextId++;
    }

    // adds a new order, or replaces the old one if the ID already exists
    public void save(Order order) {
        orders.put(order.getId(), order);
    }

    // returns the order, or null if the ID is unknown
    public Order findById(int orderId) {
        return orders.get(orderId);
    }

    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }

    public List<Order> findByCustomerId(int customerId) {
        List<Order> result = new ArrayList<>();
        for (Order order : orders.values()) {
            if (order.getCustomerId() == customerId) {
                result.add(order);
            }
        }
        return result;
    }

    // returns true if an order was removed
    public boolean delete(int orderId) {
        return orders.remove(orderId) != null;
    }
}