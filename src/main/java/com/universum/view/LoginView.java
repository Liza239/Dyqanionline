package com.universum.view;

import com.universum.view.components.NavLink;

public class LoginView {

    public static String render() {

        String fields =
                MainLayout.input("Email", "email", "email") +
                        MainLayout.input("Fjalëkalim", "password", "password");

        return MainLayout.render(
                "Kyçu",
                MainLayout.form("/login", fields, "Kyçu") +
                        NavLink.of("/signup", "Krijo llogari")
        );
    }
}
