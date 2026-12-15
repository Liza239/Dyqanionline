package com.universum.view;

public class SignUpView {

    public static String render() {

        String fields =
                MainLayout.input("Emri", "name", "text") +
                        MainLayout.input("Email", "email", "email") +
                        MainLayout.input("Fjalëkalimi", "password", "password");

        return MainLayout.render(
                "Regjistrohu",
                MainLayout.form("/signup", fields, "Regjistrohu")
        );
    }
}
