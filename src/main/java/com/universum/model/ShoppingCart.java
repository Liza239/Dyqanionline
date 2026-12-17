package com.universum.model;

import com.universum.exception.StokPaMjaftueshemException;
import com.universum.exception.ValidimiException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShoppingCart {

    private final List<CartItem> items = new ArrayList<>();

    // shton produkt ne shporte
    public void addProduct(Product product, int quantity) {
        if (product == null) {
            throw new ValidimiException("Produkti nuk mund të jetë null.");
        }
        if (quantity <= 0) {
            throw new ValidimiException("Sasia duhet të jetë më e madhe se 0.");
        }

        CartItem existing = find(product);
        int alreadyInCart = (existing == null) ? 0 : existing.getQuantity();
        int newQuantity;

        try {
            newQuantity = Math.addExact(alreadyInCart, quantity);
        } catch (ArithmeticException e) {
            throw new ValidimiException("Sasia totale është shumë e madhe.");
        }

        if (!product.hasStock(newQuantity)) {
            throw new StokPaMjaftueshemException("Stok i pamjaftueshëm për: " + product.getName());
        }

        if (existing != null) {
            existing.addQuantity(quantity);
        } else {
            items.add(new CartItem(product, quantity));
        }
    }

    // heq produktin nga shporta
    public void removeProduct(Product product) {
        if (product == null) {
            throw new ValidimiException("Produkti nuk mund të jetë null.");
        }
        items.removeIf(item -> item.getProduct().equals(product));
    }

    // perditeson sasine e produktit
    public void updateQuantity(Product product, int quantity) {
        if (product == null) {
            throw new ValidimiException("Produkti nuk mund të jetë null.");
        }
        if (quantity <= 0) {
            throw new ValidimiException("Sasia duhet të jetë më e madhe se 0.");
        }

        CartItem item = find(product);

        if (item == null) {
            throw new ValidimiException("Produkti nuk gjendet në shportë.");
        }
        if (!product.hasStock(quantity)) {
            throw new StokPaMjaftueshemException("Stok i pamjaftueshëm për: " + product.getName());
        }
        item.setQuantity(quantity);
    }

    // llogarit totalin e shportes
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

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    // kerkon nje produkt ne shporte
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
        return "ShoppingCart{items=" + items + ", total=" + getTotal() + "}";
    }
}