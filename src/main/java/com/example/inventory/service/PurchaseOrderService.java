package com.example.inventory.service;

import com.example.inventory.model.InventoryItem;
import com.example.inventory.model.PurchaseOrder;
import com.example.inventory.model.PurchaseOrderItem;
import com.example.inventory.exception.PurchaseOrderNotFoundException;
import com.example.inventory.repository.PurchaseOrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PurchaseOrderService {

    private PurchaseOrderRepository purchaseOrderRepository;
    private InventoryItemService inventoryItemService;

    public PurchaseOrderService(PurchaseOrderRepository purchaseOrderRepository, InventoryItemService inventoryItemService) {
        this.purchaseOrderRepository = purchaseOrderRepository;
        this.inventoryItemService = inventoryItemService;
    }

    public List<PurchaseOrder> getAllPurchaseOrders() {
        return purchaseOrderRepository.findAll();
    }

    public PurchaseOrder getPurchaseOrderById(Long id) {
        Optional<PurchaseOrder> foundPurchaseOrder = purchaseOrderRepository.findById(id);
        if (foundPurchaseOrder.isPresent()) {
            return foundPurchaseOrder.get();
        } else {
            throw new PurchaseOrderNotFoundException("Purchase order not found");
        }
    }

    public PurchaseOrder savePurchaseOrder(PurchaseOrder purchaseOrder) {
        return purchaseOrderRepository.save(purchaseOrder);
    }

    public void deletePurchaseOrder(Long id) {
        if (purchaseOrderRepository.findById(id).isPresent()) {
            purchaseOrderRepository.deleteById(id);
        } else {
            throw new PurchaseOrderNotFoundException("Purchase order not found");
        }
    }

    public void receivePurchaseOrder(Long id) {
        PurchaseOrder purchaseOrder = getPurchaseOrderById(id);
        if (purchaseOrder.getStatus().equals("Received")) {
            return;
        }
        for (PurchaseOrderItem purchaseOrderItem : purchaseOrder.getItems()) {
            InventoryItem inventoryItem = purchaseOrderItem.getInventoryItem();
            inventoryItem.setQuantity(inventoryItem.getQuantity() + purchaseOrderItem.getQuantity());
            inventoryItemService.saveItem(inventoryItem);
        }
        purchaseOrder.setStatus("Received");
        savePurchaseOrder(purchaseOrder);
    }

    public List<PurchaseOrder> getPendingPurchaseOrders() {
        return purchaseOrderRepository.findByStatusIgnoreCase("Pending");
    }
}