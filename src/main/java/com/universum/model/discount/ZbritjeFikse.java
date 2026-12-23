package com.universum.model.discount;

public class ZbritjeFikse implements Zbritje {

    private final double shuma;

    public ZbritjeFikse(double shuma) {
        if (shuma < 0) {
            throw new IllegalArgumentException("Shuma e zbritjes nuk mund të jetë negative");
        }
        this.shuma = shuma;
    }

    @Override
    public double apliko(double totali) {
        return Math.max(0, totali - shuma);
    }
}