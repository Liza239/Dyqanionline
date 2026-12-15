package com.universum.util;

import com.universum.model.Clothing;
import com.universum.model.Footwear;
import com.universum.model.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JsonUtilTest {

    @Test
    void clothingObjectToJsonAndBack() {
        Clothing original = new Clothing(1, "T-Shirt", "Pambuku", 15.99, 10, "M", "E zezë");

        String json = JsonUtil.toJson(original);
        Product restored = JsonUtil.fromJson(json, Product.class);

        assertTrue(restored instanceof Clothing);
        Clothing c = (Clothing) restored;
        assertEquals(1, c.getId());
        assertEquals("T-Shirt", c.getName());
        assertEquals(15.99, c.getPrice(), 0.001);
        assertEquals(10, c.getStock());
        assertEquals("M", c.getSize());
        assertEquals("E zezë", c.getColor());
    }

    @Test
    void footwearObjectToJsonAndBack() {
        Footwear original = new Footwear(2, "Atlete", "Vrapimi", 49.9, 5, 42);

        Product restored = JsonUtil.fromJson(JsonUtil.toJson(original), Product.class);

        assertTrue(restored instanceof Footwear);
        assertEquals(42, ((Footwear) restored).getShoeSize());
    }

    @Test
    void invalidJsonFailsValidation() {
        String json = "{\"type\":\"clothing\",\"id\":1,\"name\":\"X\",\"description\":\"\","
                + "\"price\":10,\"stock\":1,\"size\":\"XXXL\",\"color\":\"Kuq\"}";
        assertThrows(RuntimeException.class, () -> JsonUtil.fromJson(json, Product.class));
    }
}