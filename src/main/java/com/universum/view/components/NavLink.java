package com.universum.view.components;

import com.universum.view.MainLayout;

public class NavLink {

    private NavLink() {
    }

    public static String of(String url, String text) {

        return "<a href=\"" + MainLayout.esc(url) + "\">"
                + MainLayout.esc(text) +
                "</a>";
    }
}
