package com.universum.view.client;

import com.universum.view.MainLayout;
import java.util.List;

public class OrdersView {

    public static String render(List<List<String>> orders) {

        return MainLayout.render(
                "Porositë e mia",
                MainLayout.table(
                        List.of("Nr.", "Data", "Statusi"),
                        orders
                )
        );
    }
}
