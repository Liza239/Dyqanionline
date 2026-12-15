
package com.universum.view.admin;

import com.universum.view.AdminLayout;
import com.universum.view.MainLayout;

import java.util.List;

public class DiscountsView {

    public static String render(List<List<String>> discounts) {

        String table = MainLayout.table(
                List.of("Kodi", "Përqindja"),
                discounts
        );

        String form = MainLayout.form(
                "/admin/discounts",
                MainLayout.input("Kodi", "code", "text") +
                        MainLayout.input("Përqindja", "percent", "number"),
                "Shto zbritjen"
        );

        return AdminLayout.render("Zbritjet", table + form);
    }
}
