package com.universum.model;

import java.util.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {

    private final int id;
    private final Customer customer;
    private LocalDateTime orderDate;
    private final List<OrderItem> items = new ArrayList<>();
    private int stock;

   public Order(int id, Customer customer) {

       if(id <= 0){
           throw new IllegalArgumentException(
                   "Id e porosisë duhet të jetë më e madhe se 0");
       }

       if (customer == null){
           throw new IllegalArgumentException(
                   "Klienti nuk mund të jetë null.");
       }

       this.id = id;
       this.customer = customer;
       this.orderDate = LocalDateTime.now();

       customer.addOrder(this);
   }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDateTime getOrderDate(){
        return orderDate;
    }

    public list<OrderItem> getItems(){
        return Collections.unmodifiableList(items);
    }

    public double getTotal() {
       return items.stream()
               .mapToDouble(OrderItem::getSubTotal)
               .sum();
    }

    public int getTotalQuantity() {
       return items.stream()
               .mapToInt(OrderItem::getQuantity)
               .sum();
    }

    @Override
    public String toString() {
       return "Order{id=" + id
               + ", customer=" + customer.getName()
               + ", orderDate=" + orderDate
               + ", items=" + items
               + ", total=" + getTotal()
               + "}";
    }

}
