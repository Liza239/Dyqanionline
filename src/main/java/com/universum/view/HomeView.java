package com.universum.view;

import com.universum.view.components.ProductCard;

import java.util.List;

public class HomeView {

    public static String render(List<ProductCard.Item> items) {

        String content =
                "<p>Rroba për çdo ditë.</p>" +
                        ProductCard.grid(items);

        return MainLayout.render("Mirë se vini", content);
    }
}
