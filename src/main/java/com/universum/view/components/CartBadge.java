
package com.universum.view.components;

public class CartBadge {

    private CartBadge() {
    }

    public static String of(int count) {

        if (count < 0) {
            throw new IllegalArgumentException(
                    "Numri i artikujve nuk mund të jetë negativ."
            );
        }

        return "<p>Artikuj në shportë: <strong>"
                + count +
                "</strong></p>";
    }
}
