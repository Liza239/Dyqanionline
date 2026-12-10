package com.universum.view.admin;

import com.universum.view.AdminLayout;
import com.universum.view.components.PriceLabel;

public class DashboardView {
    public static String render(int products, int orders, double sales) {
        return AdminLayout.render("Paneli", "<o>Produkte:" + products + "</p><p>Porosi: "
                + "</p><p>Shitje: " + PriceLabel.of(sales) + "</p>");
    }
}