package com.universum.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.universum.exception.ValidimiException;

public class Footwear extends Product {
    private int shoeSize;

    @JsonCreator
    public Footwear(@JsonProperty("id") int id,
                    @JsonProperty("name") String name,
                    @JsonProperty("description") String description,
                    @JsonProperty("price") double price,
                    @JsonProperty("stock") int stock,
                    @JsonProperty("shoeSize") int shoeSize) {
        super(id, name, description, price, stock);
        setShoeSize(shoeSize);
    }

    //getter
    public int getShoeSize() {
        return shoeSize;
    }

    // setter
    public void setShoeSize(int shoeSize) {
        if (shoeSize < 20 || shoeSize > 50) {
            throw new IllegalArgumentException(
                    "Numri i këpucës duhet të jetë mes 20 dhe 50.");
        }
        this.shoeSize = shoeSize;
    }

    //implementimi i metodes abstrakte nga product
    @Override
    public String getSizeLabel() {
        return "nr. " + shoeSize;
    }
}