package models;

import enums.OrderStatus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * OWNER: Member 7
 * PURPOSE: A placed order. The total is calculated once, when the order is created.
 */
public class Order {
    private final int id;
    private final int customerId;
    private final List<OrderItem> items;
    private final double total;
    private OrderStatus status;

    public Order(int id, int customerId, List<OrderItem> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("An order must have at least one item.");
        }
        this.id = id;
        this.customerId = customerId;
        this.items = new ArrayList<>(items); // own copy of the list

        double sum = 0;
        for (OrderItem item : this.items) {
            sum += item.getSubtotal();
        }
        this.total = sum;
        this.status = OrderStatus.PLACED;
    }

    public int getId() { return id; }

    public int getCustomerId() { return customerId; }

    // read-only view: no one outside can edit the list directly
    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double getTotal() { return total; }

    public OrderStatus getStatus() { return status; }

    public void setStatus(OrderStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null.");
        }
        this.status = status;
    }
}