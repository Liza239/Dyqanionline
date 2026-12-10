package com.universum.view.admin;

import com.universum.view.AdminLayout;
import com.universum.view.MainLayout;
import java.util.List;

public class ProductView {
    public static String render(List<List<String>> products) {
        return AdminLayout.render("Produktet",
                MainLayout.table(List.of("ID", "Emri", "Cmimi"), products)
                + MainLayout.form("/admin/products", MainLayout.input("Emri", "name", "text")
                + MainLayout.input("Cmimi", "price", "number"), "Shto produktin"));
    }
}