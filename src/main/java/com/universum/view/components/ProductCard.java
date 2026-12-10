package com.universum.view.components;

import com.universum.view.MainLayout;
import java.util.List;

public class ProductCard {
    public record Item(int id, String name, double price, String size, String color) {}

    public static String of(Item p) {
        return "<div class=\"card\"><h3>" + NavLink.of("/product/" + p.id(), p.name()) + "</h3><p>"
                + MainLayout.esc(p.size() + ", " + p.color()) + "</p>"
                + PriceLabel.of(p.price()) + "</div>";
    }

    public static String grid(List<Item> items) {
        if (items.isEmpty()) return "<p>Nuk u gjet asnjë produkt.</p>";
        StringBuilder h = new StringBuilder("<div class=\"grid\">");
        items.forEach(p -> h.append(of(p)));
        return h.append("</div>").toString();
    }
}