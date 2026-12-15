package com.universum.view.admin;

import com.universum.view.AdminLayout;
import com.universum.view.MainLayout;

import java.util.List;

public class ProductView {

    public static String render(List<List<String>> products) {

        String table = MainLayout.table(
                List.of("ID", "Emri", "Çmimi"),
                products
        );

        String form = MainLayout.form(
                "/admin/products",
                MainLayout.input("Emri", "name", "text") +
                        MainLayout.input("Çmimi", "price", "number"),
                "Shto produktin"
        );

        return AdminLayout.render("Produktet", table + form);
    }
}
