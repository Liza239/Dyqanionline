package com.universum.view.components;

public class PriceLabel {
    public static String of(double price) {
        return "<String>%.2f $</strong>".formatted(price);
    }
}