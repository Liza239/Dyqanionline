package com.universum.util;

import com.universum.model.Clothing;
import com.universum.model.Footwear;
import com.universum.model.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JsonUtilTest {

    @Test
    void clothingObjectToJsonAndBack() {
        Clothing original = new Clothing(1, "Polo", "Bluzë pambuku", 19.99, 10, "M", "Blu");

        String json = JsonUtil.toJson(original);
        Product restored = JsonUtil.fromJson(JsonUtil.toJson(original), Product.class);

        assertTrue(restored instanceof Clothing);
        Clothing c = (Clothing) restored;
        assertEquals(1, c.getId());
        assertEquals("Polo", c.getName());
        asserEquals("Bluzë pambuku", c.getDescription());
        assertEquals(19.99, c.getPrice(), 0.001);
        assertEquals(10, c.getStock());
        assertEquals("M", c.getSize());
        assertEquals("Blu", c.getColor());
    }

    @Test
    void footwearObjectToJsonAndBack() {
        Footwear original = new Footwear(2, "Sneakers", "Atlete sportive", 59.99, 5, 42);

        Product restored = JsonUtil.fromJson(JsonUtil.toJson(original), Product.class);

        assertInstanceOf(Footwear.class, restored);
        assertEquals(42, ((Footwear) restored).getShoeSize());
    }

    @Test
    void jsonPermbanTypeDheNukPermbanFushaTeLlogaritura() {
        String json = JsonUtil.toJson(new Clothing(1, "Polo", "", 10, 1, "M", "Kuq"));

        assertTrue(json.contains("\"type\""));
        assertTrue(json.contains("clothing"));
        assertFalse(json.contains("sizeLabel"));
        assertFalse(json.contains("available"));
    }

    @Test
    void madhesiePavlefshmeNeJsonRefuzohet() {
        String json = "{\"type\":\"clothing\",\"id\":1,\"name\":\"X\",\"description\":\"\","
                + "\"price\":10,\"stock\":1,\"size\":\"Z\",\"color\":\"Kuq\"}";

        assertThrows(RuntimeException.class, () -> JsonUtil.fromJson(json, Product.class));
    }

    @Test
    void cmimNegativNeJsonRefuzohet() {
        String json = "{\"type\":\"footwear\",\"id\":1,\"name\":\"X\",\"description\":\"\","
                + "\"price\":-5,\"stock\":1,\"shoeSize\":40}";

        assertThrows(RuntimeException.class, () -> JsonUtil.fromJson(json, Product.class));
    }

    @Test
    void jsonIGabuarRefuzohet() {
        assertThrows(RuntimeException.class, () -> JsonUtil.fromJson("{ jo json", Product.class));
    }
}
}