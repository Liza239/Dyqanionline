package com.universum.view;

public class SignUpView {
    public static String render() {
        return MainLayout.render("Regjistrohu", MainLayout.form("/signup",
                MainLayout.input("Emri", "name", "text")
                + MainLayout.input("Email", "email", "email")
                + MainLayout.input("Fjalekalim", "password", "password"));
    }
}