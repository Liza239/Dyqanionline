
package com.universum.view.components;

public class FilterPanel {

    private FilterPanel() {
    }

    public static String render() {

        return """
                <form method="get" action="/produktet">
                    <input type="text" name="q"
                           placeholder="Kërko rroba">

                    <select name="size">
                        <option value="">Madhësia</option>
                        <option value="S">S</option>
                        <option value="M">M</option>
                        <option value="L">L</option>
                        <option value="XL">XL</option>
                    </select>

                    <button type="submit">Filtro</button>
                </form>
                """;
    }
}
