package com.universum.model.discount;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ZbritjeTest {

    @Test
    void zbritjeNePerqindje() {
        Zbritje zbritje = new ZbritjePerqindje(20);
        assertEquals(80.0, zbritje.apliko(100), 0.001);
    }

    @Test
    void zbritjeFikse() {
        Zbritje zbritje = new ZbritjeFikse(15);
        assertEquals(85.0, zbritje.apliko(100), 0.001);
    }

    @Test
    void totaliNukDelNegativ() {
        Zbritje zbritje = new ZbritjeFikse(50);
        assertEquals(0.0, zbritje.apliko(30), 0.001);
    }

    @Test
    void perqindjaMbi100NukLejohet() {
        assertThrows(IllegalArgumentException.class, () -> new ZbritjePerqindje(120));
    }

    @Test
    void shumaNegativeNukLejohet() {
        assertThrows(IllegalArgumentException.class, () -> new ZbritjeFikse(-5));
    }
}