package com.universum.view;

import com.universum.view.components.NavLink;

public class AdminLayout {

    private AdminLayout() {
    }

    public static String render(String title, String body) {

        String navigation =
                NavLink.of("/admin", "Paneli") +
                        NavLink.of("/admin/products", "Produktet") +
                        NavLink.of("/admin/categories", "Kategoritë") +
                        NavLink.of("/admin/discounts", "Zbritjet");

        return MainLayout.page(title, navigation, body);
    }
}
