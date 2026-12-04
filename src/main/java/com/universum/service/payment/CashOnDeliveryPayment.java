package com.universum.service.payment;

public class CashOnDeliveryPayment implements PaymentMethod {
    private static final double DELIVERY_FEE = 2.0;

    @Override
    public boolean pay(double amount) {
        double total = amount + DELIVERY_FEE;
        System.out.println("Para në dorë: do të paguani " + total + " EUR gjatë dorëzimit.");
        return true;
    }

    @Override
    public String getName() {
        return "Para në dorë";
    }
}
