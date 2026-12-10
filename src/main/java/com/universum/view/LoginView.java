package com.unversum.view;

import com.universum.components.NavLink;

public class LoginView {
    public static String render() {
        return MainLayout.render("Kycu", MainLayout.form("/loging",
                MainLayout.input("Email", "email", "email"
                + MainLayout.input("Fjalëkalim", "password", "password"), "Kycu")
                + NavLink.of("/signup", "Krijo llogari"))
    }
}