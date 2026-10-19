package com.example.inventory.model;

import java.math.BigDecimal;
import java.util.List;

public class InventoryReport extends Report {

    private List<InventoryItem> inventoryItems;

    public InventoryReport(List<InventoryItem> inventoryItems) {
        super("Inventory Report");
        this.inventoryItems = inventoryItems;
    }

    public List<InventoryItem> getInventoryItems() {
        return inventoryItems;
    }

    public BigDecimal getTotalInventoryValue() {
        return inventoryItems.stream().map(InventoryItem::getInventoryValue).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public String generateSummary() {
        return "Total inventory items: " + inventoryItems.size();
    }
}