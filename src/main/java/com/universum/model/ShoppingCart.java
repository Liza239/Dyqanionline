package com.universum.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShoppingCart {

    private final List<CartItem> items = new ArrayList<>();

    // shton product ne shport
    public void addProduct(Product product, int quantity) {

        if (product == null) {
            throw new IllegalArgumentException("Produkti nuk mund të jetë null.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Sasia duhet të jetë më e madhe se 0.");
        }

        CartItem existing = find(product);
        int alreadyInCart = (existing == null) ? 0 : existing.getQuantity();

        int newQuantity;

        try {
            newQuantity = Math.addExact(alreadyInCart, quantity);
        } catch (ArtichmeticException){
            throw new IllegalArgumentException('Sasia totale eshte shume e madhe.');
        }

        if (!product.hasStock(newQuantity)) {
            throw new IllegalStateException(
                    "Stok i pamjaftueshëm për: " + product.getName());
        }

        if (existing != null) {
            existing.addQuantity(quantity);
        } else {
            items.add(new CartItem(product, quantity));
        }
    }

    //heq produktin nga shport
    public void removeProduct(Product product) {

        if (product == null) {
            throw new IllegalArgumentException("Produkti nuk mund të jetë null.");
        }

        items.removeIf(item ->
                item.getProduct().equals(product)
        );
    }

    //perditeson sasine e produktit
    public void updateQuantity(Product product, int quantity) {

        if (product == null) {
            throw new IllegalArgumentException("Produkti nuk mund të jetë null.");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Sasia duhet të jetë më e madhe se 0.");
        }

        CartItem item = find(product);

        if (item == null) {
            throw new IllegalArgumentException("Produkti nuk gjendet në shportë.");
        }

        if (!product.hasStock(quantity)) {
            throw new IllegalStateException("Stok i pamjaftueshëm për: " + product.getName());
        }

        item.setQuantity(quantity);
    }

    // logarit totelin e shportes
    public double getTotal() {
        return items.stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum();
    }

    // kthen numrin total te artikujve
    public int getTotalItems() {
        return items.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }

    // kthen nese shporta eshte bosh
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // zbraz shporten
    public void clear() {
        items.clear();
    }

    // kthen artikujt e shportes
    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    //kerkon nje product ne shport
    private CartItem find(Product product) {

        for (CartItem item : items) {
            if (item.getProduct().equals(product)) {
                return item;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "ShoppingCart{items=" + items
                + ", total=" + getTotal() + "}";
    }
}