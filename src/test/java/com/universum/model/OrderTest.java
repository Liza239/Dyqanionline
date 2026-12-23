package com.universum.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OrderTest {

    private Customer customer;
    private List<OrderItem> items;

    @BeforeEach
    void setUp() {
        customer = mock(Customer.class);
        Product product = mock(Product.class);
        items = new ArrayList<>();
        items.add(new OrderItem(1, product, 2, 10.0));
        items.add(new OrderItem(2, product, 1, 25.0));
    }

    @Test
    void porosiaERePritetNeStatusPending() {
        Order order = new Order(1, customer, items);
        assertEquals(OrderStatus.PENDING, order.getStatus());
    }

    @Test
    void llogaritTotalinDheNumrinEArtikujve() {
        Order order = new Order(1, customer, items);
        assertEquals(45.0, order.getTotal(), 0.001);
        assertEquals(3, order.getTotalItems());
    }

    @Test
    void listaEJashtmeNukENdryshonPorosine() {
        Order order = new Order(1, customer, items);
        items.clear();
        assertEquals(2, order.getItems().size());
    }

    @Test
    void artikujtNukMundTeNdryshohen() {
        Order order = new Order(1, customer, items);
        assertThrows(UnsupportedOperationException.class, () -> order.getItems().clear());
    }

    @Test
    void teDhenatEGabuaraNukLejohen() {
        assertThrows(IllegalArgumentException.class, () -> new Order(0, customer, items));
        assertThrows(IllegalArgumentException.class, () -> new Order(1, null, items));
        assertThrows(IllegalArgumentException.class, () -> new Order(1, customer, null));
        assertThrows(IllegalArgumentException.class, () -> new Order(1, customer, List.of()));
        assertThrows(IllegalArgumentException.class,
                () -> new Order(1, customer, Arrays.asList((OrderItem) null)));
    }

    @Test
    void statusiNullNukLejohet() {
        Order order = new Order(1, customer, items);
        assertThrows(IllegalArgumentException.class, () -> order.setStatus(null));
    }

    @Test
    void porositeMeIdTeNjejteJaneTeBarabarta() {
        assertEquals(new Order(5, customer, items), new Order(5, customer, items));
    }
}