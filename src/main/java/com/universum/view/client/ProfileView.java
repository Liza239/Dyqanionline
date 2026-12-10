package com.universum.view.client;

import com.universum.view.MainLayout;

public class ProfileView {
    public static String render(String name, String email) {
        return MainLayout.render("Profili",
                "<p>" + MainLayout.esc(name) + "<br>" + MainLayout.esc(email) + "</p>");
    }
}