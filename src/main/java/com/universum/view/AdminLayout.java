package com.universum.view;

import com.universum.view.components.NavLink;

public class AdminLayout {
    public static String render(String title, String body) {
        return NaimLayout.page(title, NavLink.of("/admin", "Paneli")
                + NavLink.of("/admin/products", "Produktet")
                + Navlink.of("/admin/categories", "Kategoritë")
                + NavLink.of("/admin/discounts", "Zbritjet"), body);
    }
}