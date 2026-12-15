package com.universum.view.components;

import com.universum.view.MainLayout;
import java.util.List;

public class ProductCard {

    public record Item(
            int id,
            String name,
            double price,
            String size,
            String color
    ) {}

    private ProductCard() {
    }

    public static String of(Item product) {

        if (product == null) {
            throw new IllegalArgumentException(
                    "Produkti nuk mund të jetë null."
            );
        }

        return """
                <div class="card">
                    <h3>%s</h3>
                    <p>%s</p>
                    %s
                </div>
                """.formatted(
                NavLink.of(
                        "/product/" + product.id(),
                        product.name()
                ),
                MainLayout.esc(
                        product.size() + ", " + product.color()
                ),
                PriceLabel.of(product.price())
        );
    }

    public static String grid(List<Item> items) {

        if (items == null || items.isEmpty()) {
            return "<p>Nuk u gjet asnjë produkt.</p>";
        }

        StringBuilder html =
                new StringBuilder("<div class=\"grid\">");

        items.forEach(product -> html.append(of(product)));

        return html.append("</div>").toString();
    }
}
