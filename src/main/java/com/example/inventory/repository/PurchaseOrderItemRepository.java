package com.example.inventory.repository;

import com.example.inventory.model.PurchaseOrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseOrderItemRepository extends JpaRepository<PurchaseOrderItem, Long> {
    boolean existsByInventoryItemId(Long inventoryItemId);
}