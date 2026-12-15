package com.universum.view.staff;

import com.universum.view.MainLayout;
import java.util.List;

public class StaffOrdersView {

    public static String render(List<List<String>> orders) {

        return MainLayout.render(
                "Porositë e klientëve",
                MainLayout.table(
                        List.of("Nr.", "Klienti", "Statusi"),
                        orders
                )
        );
    }
}
