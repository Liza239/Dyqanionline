package com.universum.model;

import com.universum.exception.ShportaBosheException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {

    private final Product xhakete =
            new Clothing(1, "Xhaketë dimërore", "Madhësia M", 60.0, 5, "M", "E zezë");
    private final Product bluze =
            new Clothing(2, "Bluzë me mëngë të gjata", "Madhësia S", 20.0, 10, "S", "E zezë");
    private final ShoppingCart cart = new ShoppingCart();
    private final Customer customer =
            new Customer(1, "Arben Krasniqi", "arben@email.com", "Prishtinë");

    @Test
    void shportaFillonBosh() {
        assertTrue(cart.isEmpty());
    }

    @Test
    void shtimiIProduktitLlogaritTotalin() {
        cart.addProduct(xhakete, 2);
        assertEquals(120.0, cart.getTotal(), 0.001);
    }

    @Test
    void shtimiIDisaProdukteveLlogaritTotalin() {
        cart.addProduct(xhakete, 1);
        cart.addProduct(bluze, 3);
        assertEquals(120.0, cart.getTotal(), 0.001);
        assertEquals(4, cart.getTotalItems());
    }

    @Test
    void shtimiIPerseriturRritSasine() {
        cart.addProduct(bluze, 2);
        cart.addProduct(bluze, 3);
        assertEquals(5, cart.getTotalItems());
    }

    @Test
    void shtimiMeShumeSeStokuHedhGabim() {
        assertThrows(IllegalStateException.class, () -> cart.addProduct(xhakete, 10));
    }

    @Test
    void sasiaZeroHedhGabim() {
        assertThrows(IllegalArgumentException.class, () -> cart.addProduct(xhakete, 0));
    }

    @Test
    void produktiNullHedhGabim() {
        assertThrows(IllegalArgumentException.class, () -> cart.addProduct(null, 1));
    }

    @Test
    void heqjaEProduktitBenShportenBosh() {
        cart.addProduct(bluze, 2);
        cart.removeProduct(bluze);
        assertTrue(cart.isEmpty());
    }

    @Test
    void perditesimiISasisNdryshonTotalin() {
        cart.addProduct(bluze, 1);
        cart.updateQuantity(bluze, 4);
        assertEquals(80.0, cart.getTotal(), 0.001);
    }

    @Test
    void porosiaKrijohetDheUlStokun() {
        customer.getCart().addProduct(xhakete, 2);
        Order order = customer.placeOrder(1);
        assertEquals(120.0, order.getTotal(), 0.001);
        assertEquals(3, xhakete.getStock());
        assertTrue(customer.getCart().isEmpty());
    }

    @Test
    void porosiaMeShporteBoshHedhGabim() {
        assertThrows(ShportaBosheException.class, () -> customer.placeOrder(1));
    }
}
