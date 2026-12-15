package com.universum.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShoppingCart {

    private final List<CartItem> items = new ArrayList<>();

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

    public void removeProduct(Product product) {

        if (product == null) {
            throw new IllegalArgumentException("Produkti nuk mund të jetë null.");
        }

        items.removeIf(item ->
                item.getProduct().equals(product));
    }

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
            throw new IllegalStateException("Stok i pamjaftueshëm për: "
                            + product.getName());
        }

        item.setQuantity(quantity);
    }

    public double getTotal() {
        return items.stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum();
    }

    public int getTotalItems() {
        return items.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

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