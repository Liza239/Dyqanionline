package com.universum.view.staff;

import com.universum.view.MainLayout;
import java.util.List;

public class StockView {

    public static String render(List<List<String>> stock) {

        return MainLayout.render(
                "Stoku",
                MainLayout.table(
                        List.of("Produkti", "Sasia"),
                        stock
                )
        );
    }
}
