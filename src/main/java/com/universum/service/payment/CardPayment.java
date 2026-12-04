package com.universum.service.payment;

public class CardPayment implements PaymentMethod {
    private String cardNumber;
    private double limit;

    public CardPayment(String cardNumber, double limit) {
        this.cardNumber = cardNumber;
        this.limit = limit;
    }

    @Override
    public boolean pay(double amount) {
        if (amount > limit) {
            System.out.println("Pagesa dështoi: shuma tejkalon kufirin e kartës.");
            return false;
        }
        limit -= amount;
        String lastFour = cardNumber.substring(cardNumber.length() - 4);
        System.out.println("Pagesa prej " + amount + " EUR u krye me kartën **** " + lastFour);
        return true;
    }

    @Override
    public String getName() {
        return "Kartë bankare";
    }
}