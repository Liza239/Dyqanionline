package com.universum.view;

import com.universum.view.components.ProductCard;
import java.util.List;

public class HomeView {
    public static String render(List<ProductCard.Item> items) {
        return MainLayout.render("Mirë se vini", "<p>Rroba për cdo ditë.</p>" + ProductCard.frid(items));
    }
}