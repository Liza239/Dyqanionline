package com.universum.view.componnents;

public class FilterPanel {
    public static String render() {
        return """
            <form method="get" action="/catalog">
              <input name="q" placeholder="Kërko rroba">
              <select name="size"><option value="">Madhësia</option>
                <option>S</option><option>M</option><option>L</option><option>XL</option></select>
              <button>Filtro</button>
            </form>
            """;
    }
}