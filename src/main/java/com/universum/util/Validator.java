package com.universum.util;

import com.universum.exception.ValidimiException;

public final class Validator {
    private Validator() {}

    public static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new ValidimiException(field + " nuk mund të jetë bosh");
        }
        return value.trim();
    }

    public static double requirePositive(double value, String field) {
        if (!Double.isFinite(value) || value <= 0) {
            throw new ValidimiException(field + " duhet të jetë më i madh se 0");
        }
        return value;
    }

    public static int requireNonNegative(int value, String field) {
        if (value < 0) {
            throw new ValidimiException(field + " nuk mund të jetë negativ");
        }
        return value;
    }
}