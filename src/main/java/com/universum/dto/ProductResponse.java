package com.universum.dto;

import com.universum.model.Product;

public record ProductResponse(int id, String name, double price) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }
}