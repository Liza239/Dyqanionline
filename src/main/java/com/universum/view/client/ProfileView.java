package com.universum.view.client;

import com.universum.view.MainLayout;

public class ProfileView {

    public static String render(String name, String email) {

        String content =
                "<p><strong>Emri:</strong> " +
                        MainLayout.esc(name) +
                        "</p>" +
                        "<p><strong>Email:</strong> " +
                        MainLayout.esc(email) +
                        "</p>";

        return MainLayout.render("Profili", content);
    }
}
