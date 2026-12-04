package com.universum.service.payment;

public interface PaymentMethod {
    boolean pay(double amount);
    String getName();
}
