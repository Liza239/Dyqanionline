package com.universum.exception;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ValidimiExceptionTest {

    @Test
    void ruanMesazhin() {
        ValidimiException ex = new ValidimiException("Sasia nuk është valide.");
        assertEquals("Sasia nuk është valide.", ex.getMessage());
    }

    @Test
    void mundTeKapetSiIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> {
            throw new ValidimiException("Gabim");
        });
    }
}