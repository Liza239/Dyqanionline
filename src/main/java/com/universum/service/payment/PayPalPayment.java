package com.universum.service.payment;

public class PayPalPayment implements PaymentMethod {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Pagesa prej " + amount + " EUR u krye përmes PayPal (" + email + ").");
        return true;
    }

    @Override
    public String getName() {
        return "PayPal";
    }
}