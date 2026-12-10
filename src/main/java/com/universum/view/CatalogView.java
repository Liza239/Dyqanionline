package com.universum.view;

import com.universum.view.component.FilterPanel;
import com.universum.view.component.ProductCard;
import java.util.List;

public class CatalogView {
    public static String render(List<ProductCard.Item> items) {
        return MainLayout.render("Produktet", FilterPanel.render() + ProductCard.grid(items));
    }
}