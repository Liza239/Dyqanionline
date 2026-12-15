package com.universum.model;

public class CartItem {

    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Produkti nuk mund të jetë null.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Sasia duhet të jetë më e madhe se 0.");
        }

        this.product = product;
        this.quantity = quantity;
    }

    // getters
    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    // ndryshon sasine
    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Sasia duhet të jetë më e madhe se 0.");
        }
        this.quantity = quantity;
    }

    //shton sasine
    public void addQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Sasia për shtim duhet të jetë më e madhe se 0.");
        }

        quantity = Math.addExact(quantity, amount);
    }

    //logarit cmimin total te artikullit
    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return "CartItem{product=" + product.getName() + ", quantity=" + quantity
                + ", subtotal=" + getSubtotal() + "}";
    }
}