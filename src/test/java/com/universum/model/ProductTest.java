package com.universum.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    // klase ndihmese vetem per teste
    private static class TestProduct extends Product {

        TestProduct(int id, String name, String description, double price, int stock) {
            super(id, name, description, price, stock);
        }

        @Override
        public String getSizeLabel() {
            return "Test size";
        }
    }

    private static Product produkt(int id, String name, double price, int stock) {
        return new TestProduct(id, name, "", price, stock);
    }

    @Test
    void krijimiMeTeDhenaTeVlefshme() {
        Product p = produkt(1, "Xhaketë dimërore", 59.99, 10);
        assertEquals("Xhaketë dimërore", p.getName());
        assertEquals(59.99, p.getPrice());
        assertEquals(10, p.getStock());
        assertTrue(p.isAvailable());
    }

    @Test
    void cmimiNegativHedhGabim() {
        assertThrows(IllegalArgumentException.class, () -> produkt(1, "Bluzë", -5, 10));
    }

    @Test
    void cmimiZeroHedhGabim() {
        assertThrows(IllegalArgumentException.class, () -> produkt(1, "Bluzë", 0, 10));
    }

    @Test
    void emriBoshHedhGabim() {
        assertThrows(IllegalArgumentException.class, () -> produkt(1, " ", 20, 10));
    }

    @Test
    void idJoValideHedhGabim() {
        assertThrows(IllegalArgumentException.class, () -> produkt(0, "Pantallona", 35.0, 10));
    }

    @Test
    void stokuNegativHedhGabim() {
        assertThrows(IllegalArgumentException.class, () -> produkt(1, "Këmishë", 25.0, -1));
    }

    @Test
    void produktiPaStokNukEshteIDisponueshem() {
        assertFalse(produkt(1, "Këpucë sportive", 49.99, 0).isAvailable());
    }

    @Test
    void zbritjaMeShumeSeStokuHedhGabim() {
        Product p = produkt(1, "Xhinse", 39.99, 3);
        assertThrows(IllegalStateException.class, () -> p.decreaseStock(5));
    }

    @Test
    void zbritjaERregulltPerditesonStokun() {
        Product p = produkt(1, "Xhinse", 39.99, 10);
        p.decreaseStock(4);
        assertEquals(6, p.getStock());
    }

    @Test
    void shtimiIStokutPerditesonStokun() {
        Product p = produkt(1, "Xhinse", 39.99, 10);
        p.increaseStock(5);
        assertEquals(15, p.getStock());
    }

    @Test
    void equalsKrahasonVetemId() {
        assertEquals(produkt(1, "A", 10, 1), produkt(1, "B", 20, 2));
        assertNotEquals(produkt(1, "A", 10, 1), produkt(2, "A", 10, 1));
    }
}