
package com.universum.view.admin;

import com.universum.view.AdminLayout;
import com.universum.view.MainLayout;
import com.universum.view.components.PriceLabel;

public class DashboardView {

    public static String render(int products, int orders, double sales) {

        String content =
                "<p>Produkte: " + products + "</p>" +
                        "<p>Porosi: " + orders + "</p>" +
                        "<p>Shitje: " + PriceLabel.of(sales) + "</p>";

        return AdminLayout.render("Paneli", content);
    }
}
