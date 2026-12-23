package com.universum.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CartItemTest {

    private Product product;

    @BeforeEach
    void setUp() {
        // produkt i simuluar me cmim 10.0
        product = mock(Product.class);
        when(product.getPrice()).thenReturn(10.0);
    }

    @Test
    void llogaritSubtotalin() {
        CartItem item = new CartItem(product, 3);
        assertEquals(30.0, item.getSubtotal(), 0.001);
    }

    @Test
    void shtonSasine() {
        CartItem item = new CartItem(product, 2);
        item.addQuantity(3);
        assertEquals(5, item.getQuantity());
    }

    @Test
    void ndryshonSasine() {
        CartItem item = new CartItem(product, 2);
        item.setQuantity(7);
        assertEquals(7, item.getQuantity());
    }

    @Test
    void produktiNullNukLejohet() {
        assertThrows(IllegalArgumentException.class, () -> new CartItem(null, 1));
    }

    @Test
    void sasiaZeroNukLejohet() {
        assertThrows(IllegalArgumentException.class, () -> new CartItem(product, 0));
    }

    @Test
    void sasiaNegativeNukLejohet() {
        CartItem item = new CartItem(product, 1);
        assertThrows(IllegalArgumentException.class, () -> item.setQuantity(-1));
        assertThrows(IllegalArgumentException.class, () -> item.addQuantity(0));
    }
}