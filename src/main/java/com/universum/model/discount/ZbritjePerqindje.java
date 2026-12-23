package com.universum.model.discount;

public class ZbritjePerqindje implements Zbritje {

    private final double perqindja;

    public ZbritjePerqindje(double perqindja) {
        if (perqindja < 0 || perqindja > 100) {
            throw new IllegalArgumentException("Perqindja duhet te jete nga 0 deri ne 100");
        }
        this.perqindja = perqindja;
    }

    @Override
    public double apliko(double totali) {
        return totali - totali * perqindja / 100;
    }
}