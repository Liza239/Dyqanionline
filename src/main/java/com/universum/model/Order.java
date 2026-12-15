package com.universum.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Order {

    private final int id;
    private final Customer customer;
    private final List<OrderItem> items;
    private final LocalDateTime orderDate;
    private OrderStatus status;

    public Order(int id, Customer customer, List<OrderItem> items) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "ID e porosisë duhet të jetë më e madhe se 0.");
        }

        if (customer == null) {
            throw new IllegalArgumentException(
                    "Klienti nuk mund të jetë null.");
        }

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException(
                    "Porosia duhet të përmbajë së paku një produkt.");
        }

        if (items.contains(null)) {
            throw new IllegalArgumentException(
                    "Lista nuk mund të përmbajë artikuj null.");
        }

        this.id = id;
        this.customer = customer;
        this.items = new ArrayList<>(items);
        this.orderDate = LocalDateTime.now();
        this.status = OrderStatus.PENDING;
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        if (status == null) {
            throw new IllegalArgumentException(
                    "Statusi nuk mund të jetë null.");
        }

        this.status = status;
    }

    public double getTotal() {
        return items.stream()
                .mapToDouble(OrderItem::getSubtotal)
                .sum();
    }

    public int getTotalItems() {
        return items.stream()
                .mapToInt(OrderItem::getQuantity)
                .sum();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order)) return false;

        Order order = (Order) o;
        return id == order.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", customer=" + customer.getName() +
                ", items=" + items +
                ", orderDate=" + orderDate +
                ", status=" + status +
                ", total=" + getTotal() +
                '}';
    }
}
