package com.universum.view.components;

public class NavLink {
    private final String label;
    private final String url;

    public NavLink(String label, String url) {
        this.label = label;
        this.url = url;
    }

    // kthen linkun si HTML: se pari url, pastaj teksti
    public static String of(String url, String label) {
        return "<a href=\"" + escape(url) + "\">" + escape(label) + "</a>";
    }

    private static String escape(String text) {
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }

    public String getLabel() {
        return label;
    }

    public String getUrl() {
        return url;
    }
}