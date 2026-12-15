package com.universum.view;

import com.universum.view.components.CartBadge;
import com.universum.view.components.NavLink;
import com.universum.view.components.PriceLabel;

import java.util.List;

public class CartView {

    public record Line(String name, int quantity, double price) {}

    public static String render(List<Line> lines) {

        double total = lines.stream()
                .mapToDouble(line -> line.price() * line.quantity())
                .sum();

        int count = lines.stream()
                .mapToInt(Line::quantity)
                .sum();

        List<List<String>> rows = lines.stream()
                .map(line -> List.of(
                        MainLayout.esc(line.name()),
                        String.valueOf(line.quantity()),
                        PriceLabel.of(line.price())
                ))
                .toList();

        return MainLayout.render(
                "Shporta",
                CartBadge.of(count) +
                        MainLayout.table(
                                List.of("Produkti", "Sasia", "Çmimi"),
                                rows
                        ) +
                        "<p>Totali: " + PriceLabel.of(total) + "</p>" +
                        NavLink.of("/checkout", "Vazhdo te porosia")
        );
    }
}
