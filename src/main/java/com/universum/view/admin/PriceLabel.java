
package com.universum.view.components;

import java.text.NumberFormat;
import java.util.Locale;

public class PriceLabel {

    private PriceLabel() {
        // Parandalon krijimin e objekteve të kësaj klase.
    }

    public static String of(double price) {

        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException(
                    "Çmimi nuk është valid."
            );
        }

        NumberFormat formatter =
                NumberFormat.getNumberInstance(Locale.US);

        formatter.setMinimumFractionDigits(2);
        formatter.setMaximumFractionDigits(2);

        return formatter.format(price) + " €";
    }
}
