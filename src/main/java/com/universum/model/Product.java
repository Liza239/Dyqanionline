package com.universum.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.universum.exception.StokPaMjaftueshemException;
import com.universum.exception.ValidimiException;

import java.util.Objects;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Clothing.class, name = "clothing"),
        @JsonSubTypes.Type(value = Footwear.class, name = "footwear")
})
public abstract class Product {

    private final int id;
    private String name;
    private String description;
    private double price;
    private int stock;

    public Product(int id, String name, String description, double price, int stock) {
        if (id <= 0) {
            throw new ValidimiException("ID duhet të jetë më e madhe se 0.");
        }
        this.id = id;
        setName(name);
        setDescription(description);
        setPrice(price);
        setStock(stock);
    }

    // getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    // kontrollon nese produkti eshte ne dispozicion
    @JsonIgnore
    public boolean isAvailable() {
        return stock > 0;
    }

    // kontrollon nese ka stok te mjaftueshem
    public boolean hasStock(int quantity) {
        return quantity > 0 && stock >= quantity;
    }

    // setters
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new ValidimiException("Emri i produktit nuk mund të jetë bosh.");
        }
        this.name = name.trim();
    }

    public void setDescription(String description) {
        this.description = (description == null) ? "" : description.trim();
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new ValidimiException("Çmimi duhet të jetë më i madh se 0.");
        }
        this.price = price;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new ValidimiException("Stoku nuk mund të jetë negativ.");
        }
        this.stock = stock;
    }

    // rritja e stokut
    public void increaseStock(int quantity) {
        if (quantity <= 0) {
            throw new ValidimiException("Sasia duhet të jetë më e madhe se 0.");
        }
        stock = Math.addExact(stock, quantity);
    }

    // zvogelimi i stokut
    public void decreaseStock(int quantity) {
        if (quantity <= 0) {
            throw new ValidimiException("Sasia duhet të jetë më e madhe se 0.");
        }
        if (quantity > stock) {
            throw new StokPaMjaftueshemException("Nuk ka stok të mjaftueshëm.");
        }
        stock -= quantity;
    }

    // metode abstrakte qe implementohet nga klasat bije
    @JsonIgnore
    public abstract String getSizeLabel();

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Product)) {
            return false;
        }
        Product product = (Product) o;
        return id == product.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "{id=" + id
                + ", name='" + name
                + "', size=" + getSizeLabel()
                + ", price=" + price
                + ", stock=" + stock + "}";
    }
}
