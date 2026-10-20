package com.example.inventory.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InventoryItemTest {

    @Test
    public void testIsLowStockWhenQuantityBelowReorderLevel() {
        InventoryItem item = new InventoryItem(
                "Coffee Beans",
                5,
                new BigDecimal("10.00"),
                "Food",
                "Coffee beans",
                10
        );
        assertTrue(item.isLowStock());
    }

    @Test
    public void testIsLowStockWhenQuantityAboveReorderLevel() {
        InventoryItem item = new InventoryItem(
                "Coffee Beans",
                15,
                new BigDecimal("10.00"),
                "Food",
                "Coffee beans",
                10
        );
        assertFalse(item.isLowStock());
    }

    @Test
    public void testInventoryValueCalculation() {
        InventoryItem item = new InventoryItem(
                "Coffee Beans",
                5,
                new BigDecimal("10.00"),
                "Food",
                "Coffee beans",
                10
        );
        assertEquals(new BigDecimal("50.00"), item.getInventoryValue());
    }
}