package com.universum.view.admin;

import com.universum.view.AdminLayout;
import com.universum.view.MainLayout;
import java.util.List;

public class DiscountsView {
    public static String render(List<List<String>> discounts) {
        return AdminLayout.render("Zbritjet",
                MainLayout.table(List.of("Kodi", "Perqindje"), discounts)
                + MainLayout.form("/admin/discounts", MainLayout.input("Kodi", "code", "text")
                + MainLayout.input("Perqindja", "percent", "number"), "Shto zbritjen"));
    }
}