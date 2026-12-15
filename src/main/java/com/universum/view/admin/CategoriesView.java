
package com.universum.view.admin;

import com.universum.view.AdminLayout;
import com.universum.view.MainLayout;

import java.util.List;

public class CategoriesView {

    public static String render(List<String> categories) {

        List<List<String>> rows = categories.stream()
                .map(category -> List.of(MainLayout.esc(category)))
                .toList();

        return AdminLayout.render(
                "Kategoritë",
                MainLayout.table(List.of("Emri"), rows)
                        + MainLayout.form(
                        "/admin/categories",
                        MainLayout.input("Emri", "name", "text"),
                        "Shto kategorinë"
                )
        );
    }
}
