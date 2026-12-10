package com.universum.views.components;

public class NavLink {
    public static String of(String url, String text) {
        return "<a href=\"" + url + "\">" + MainLayout.esc(text) + "</a>";
    }
}