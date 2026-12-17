package com.universum.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.universum.exception.ValidimiException;

public class Clothing extends Product {
    private String size;
    private String color;

    @JsonCreater
    public Clothing(@JsonProperty("id") int id,
                    @JsonProperty("name") String name,
                    @JsonProperty("description") String description,
                    @JsonProperty("price") double price,
                    @JsonProperty("stock") int stock,
                    @JsonProperty("size") String size,
                    @JsonProperty("color") String color,) {
        super(id, name, description, price, stock);
        setSize(size);
        setColor(color);
    }

    // getters
    public String getSize() {
        return size;
    }
    public String getColor() {
        return color;
    }

    //seters
    public void setSize(String size) {
        if (size == null || !size.matches("XS|S|M|L|XL|XXL")) {
            throw new IllegalArgumentException(
                    "Madhësia duhet të jetë XS, S, M, L, XL ose XXL.");
        }
        this.size = size;
    }

    public void setColor(String color) {
        if (color == null || color.isBlank()) {
            throw new IllegalArgumentException("Ngjyra nuk mund të jetë bosh.");
        }
        this.color = color.trim();
    }

    //implementimi i metodes abstrakte nga product
    @Override
    public String getSizeLabel() {
        return size + ", " + color;
    }
}