package com.universum.util;

import com.universum.exception.ValidimiException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidatorTest {

    @Test
    void tekstiPastrohetNgaHapesirat() {
        assertEquals("Polo", Validator.requireText("  Polo ", "Emri"));
    }

    @Test
    void tekstiBoshRefuzohet() {
        assertThrows(ValidimiException.class, () -> Validator.requireText("  ", "Emri"));
        assertThrows(ValidimiException.class, () -> Validator.requireText(null, "Emri"));
    }

    @Test
    void cmimiZeroOseNegativRefuzohet() {
        assertThrows(ValidimiException.class, () -> Validator.requirePositive(0, "Çmimi"));
        assertThrows(ValidimiException.class, () -> Validator.requirePositive(-5, "Çmimi"));
    }

    @Test
    void stokuZeroLejohetNegativiJo() {
        assertEquals(0, Validator.requireNonNegative(0, "Stoku"));
        assertThrows(ValidimiException.class, () -> Validator.requireNonNegative(-1, "Stoku"));
    }
}