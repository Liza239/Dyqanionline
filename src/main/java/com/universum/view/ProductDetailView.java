package com.universum.view;

import com.universum.view.components.ProductCard;

public class ProductDetailView {
    public static String render(ProductCard.Item p) {
        String fields = "<input type=\"hidden\" name=\"productid\" value=\"" p.id() + "\">"
                +MainLayout.input("Sasia", "quantity", "number");
        return MainLayout.render(p.name(),
                ProductCard.of(p) + MainLayout.form("/cart/add", fields, "Shto në shportë"));
    }
}