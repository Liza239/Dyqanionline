package com.universum.model;

import com.universum.exception.ShportaBosheException;
import com.universum.exception.StokPaMjaftueshemException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Customer {

    private final int id;
    private String name;
    private String email;
    private String address;
    private String phone;

    private final LocalDate registeredOn;

    private final List<Order> orders = new ArrayList<>();
    private final ShoppingCart cart = new ShoppingCart();

    public Customer(int id, String name, String email, String address) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID duhet të jetë më e madhe se 0.");
        }
        this.id = id;
        setName(name);
        setEmail(email);
        setAddress(address);
        this.registeredOn = LocalDate.now();
    }

    // getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public LocalDate getRegisteredOn() {
        return registeredOn;
    }

    public ShoppingCart getCart() {
        return cart;
    }

    // setters
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Emri nuk mund të jetë bosh.");
        }
        this.name = name.trim();
    }

    public void setEmail(String email) {
        if (email == null || !email.trim().matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            throw new IllegalArgumentException("Email-i nuk është në format të vlefshëm.");
        }
        this.email = email.trim();
    }

    public void setAddress(String address) {
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Adresa nuk mund të jetë bosh.");
        }
        this.address = address.trim();
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.trim().matches("^\\+?[0-9]{8,15}$")) {
            throw new IllegalArgumentException("Numri i telefonit nuk është i vlefshëm.");
        }
        this.phone = phone.trim();
    }

    // shton nje porosi te klientit
    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Porosia nuk mund të jetë null.");
        }
        if (!orders.contains(order)) {
            orders.add(order);
        }
    }

    // krijon porosine nga shporta dhe ul stokun
    public Order placeOrder(int orderId) {
        if (cart.isEmpty()) {
            throw new ShportaBosheException("Shporta është bosh.");
        }

        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem item : cart.getItems()) {
            Product product = item.getProduct();
            if (!product.hasStock(item.getQuantity())) {
                throw new StokPaMjaftueshemException("Stok i pamjaftueshëm për: " + product.getName());
            }
            orderItems.add(new OrderItem(orderItems.size() + 1, product,
                    item.getQuantity(), product.getPrice()));
        }

        Order order = new Order(orderId, this, orderItems);

        for (OrderItem item : orderItems) {
            item.getProduct().decreaseStock(item.getQuantity());
        }

        addOrder(order);
        cart.clear();
        return order;
    }

    // kthen listen e porosive
    public List<Order> getOrders() {
        return Collections.unmodifiableList(orders);
    }

    // numri total i porosive
    public int getNumberOfOrders() {
        return orders.size();
    }

    // shuma totale e porosive
    public double getTotalSpent() {
        return orders.stream()
                .mapToDouble(Order::getTotal)
                .sum();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer other = (Customer) o;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Customer{id=" + id
                + ", name='" + name
                + "', email='" + email
                + "', address='" + address + "'}";
    }
}