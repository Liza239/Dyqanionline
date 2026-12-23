package com.universum.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OrderItemTest {

    private Product product;

    @BeforeEach
    void setUp() {
        product = mock(Product.class);
    }

    @Test
    void krijonArtikullinMeTeDhenaTeSakta() {
        OrderItem item = new OrderItem(1, product, 2, 15.0);

        assertEquals(1, item.getId());
        assertEquals(product, item.getProduct());
        assertEquals(2, item.getQuantity());
        assertEquals(15.0, item.getUnitPrice(), 0.001);
    }

    @Test
    void llogaritSubtotalin() {
        OrderItem item = new OrderItem(1, product, 3, 12.5);
        assertEquals(37.5, item.getSubtotal(), 0.001);
    }

    @Test
    void idZeroNukLejohet() {
        assertThrows(IllegalArgumentException.class, () -> new OrderItem(0, product, 1, 10.0));
    }

    @Test
    void produktiNullNukLejohet() {
        assertThrows(IllegalArgumentException.class, () -> new OrderItem(1, null, 1, 10.0));
    }

    @Test
    void sasiaZeroNukLejohet() {
        assertThrows(IllegalArgumentException.class, () -> new OrderItem(1, product, 0, 10.0));
    }

    @Test
    void cmimiIPasaktaNukLejohet() {
        assertThrows(IllegalArgumentException.class, () -> new OrderItem(1, product, 1, 0));
        assertThrows(IllegalArgumentException.class, () -> new OrderItem(1, product, 1, Double.NaN));
    }
}