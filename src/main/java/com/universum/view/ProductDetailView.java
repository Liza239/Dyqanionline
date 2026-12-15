package com.universum.view;

import com.universum.view.components.ProductCard;

public class ProductDetailView {

    public static String render(ProductCard.Item product) {

        if (product == null) {
            throw new IllegalArgumentException(
                    "Produkti nuk mund të jetë null."
            );
        }

        String fields =
                "<input type=\"hidden\" name=\"productId\" value=\"" +
                        product.id() + "\">" +
                        "<p><label>Sasia<br>" +
                        "<input type=\"number\" name=\"quantity\" min=\"1\" value=\"1\" required>" +
                        "</label></p>";

        return MainLayout.render(
                product.name(),
                ProductCard.of(product) +
                        MainLayout.form("/cart/add", fields, "Shto në shportë")
        );
    }
}
