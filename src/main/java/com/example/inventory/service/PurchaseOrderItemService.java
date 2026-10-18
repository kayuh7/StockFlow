package com.example.inventory.service;

import com.example.inventory.model.PurchaseOrderItem;
import com.example.inventory.repository.PurchaseOrderItemRepository;
import org.springframework.stereotype.Service;

@Service
public class PurchaseOrderItemService {
    private PurchaseOrderItemRepository purchaseOrderItemRepository;

    public PurchaseOrderItemService(PurchaseOrderItemRepository purchaseOrderItemRepository) {
        this.purchaseOrderItemRepository = purchaseOrderItemRepository;
    }

    public PurchaseOrderItem savePurchaseOrderItem(PurchaseOrderItem purchaseOrderItem) {
        return purchaseOrderItemRepository.save(purchaseOrderItem);
    }

    public void deletePurchaseOrderItem(Long id) {
        purchaseOrderItemRepository.deleteById(id);
    }
}