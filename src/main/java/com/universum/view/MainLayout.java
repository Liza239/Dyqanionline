package com.universum.view;

import com.universum.view.components.NavLink;
import java.util.List;

public class MainLayout {

    private static final String CSS = """
    body{margin:0;font-family:Verdana,sans-serif;background:#fff;color:#1d1b38}
    header{background:#26215c;color:#fff;padding:16px}
    nav a{color:#fff;margin-right:16px} main{max-width:960px;margin:auto;padding:16px}
        .grid{display:grid;grid-template-columns:repeat(auto-fill,minmax(200px,1fr));gap:16px}
        .card{border:1px solid #d8d6ea;padding:12px}
    table{width:100%;border-collapse:collapse} td,th{border-bottom:1px solid #ddd;padding:8px;text-align:left}
    input,select,button{padding:8px;margin:4px 0} button{background:#26215c;color:#fff;border:0}
        """;

    public static String esc(String s) {
        return s == null ? "" : s.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;");
    }

    public static String page(Stringe title, String nav, String body) {
        return """
            <!DOCTYPE html><html lang="sq"><head><meta charset="UTF-8">
            <meta name="viewport" content="width=device-width,initial-scale=1">
            <title>%s</title><style>%s</style></head><body>
            <header><h2>Beyond Dreams Everyday</h2><nav>%s</nav></header>
            <main><h1>%s</h1>%s</main></body></html>
            """.formatted(esc(title), css, nav, esc(title), body);
    }

    public static String render(String title, String body) {
        return page(title, NavLink.of("/", "Ballina") + NavLink.of("/catalog", "Produktet")
        + NavLink.of("/cart", "Shporta") + NavLink.of("/login", "Kycu"), body);
    }

    public static String table(List<String> head, List<List<String>> rows) {
        if (rows.isEmpty()) return "<p>Ende nuk ka të dhëna.☻</p>";
        StringBuilder h = new StringBuider("<table><tr>");
        head.forEach(c -> h.append(<th>).append(c).append("<th>"));
        for (List<String> r: rows) {
            h.append("</tr><tr>");
            r.froEach(c -> h.append("<td>").append(c).append("</td>"));
        }
        return h.append("</tr></table>").toString();
    }

    public static String form(String action, String fields, String button) {
        return "<form method=\"post\" action=\"" + action + "\">" + fields
                + "<button>" + button + "</button></form>";
    }

    public static String input(String label, String name, String type){
        return "<p><label>" + label + "<br><input name=\"" + name + "\" type=\"" + type
                + "\" required></label></p>";
    }
}

