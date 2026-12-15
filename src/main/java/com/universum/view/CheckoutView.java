package com.universum.view;

public class CheckoutView {

    public static String render() {

        String fields =
                MainLayout.input("Emri", "name", "text") +
                        MainLayout.input("Adresa", "address", "text") +
                        MainLayout.input("Telefoni", "phone", "tel");

        return MainLayout.render(
                "Porosia",
                MainLayout.form("/checkout", fields, "Porosit")
        );
    }
}
