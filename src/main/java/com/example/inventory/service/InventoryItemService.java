package com.example.inventory.service;

import com.example.inventory.model.InventoryItem;
import com.example.inventory.exception.InventoryItemNotFoundException;
import com.example.inventory.repository.InventoryItemRepository;
import com.example.inventory.repository.PurchaseOrderItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryItemService {
    private InventoryItemRepository inventoryItemRepository;

    private PurchaseOrderItemRepository purchaseOrderItemRepository;

    public InventoryItemService(InventoryItemRepository inventoryItemRepository, PurchaseOrderItemRepository purchaseOrderItemRepository){
        this.inventoryItemRepository = inventoryItemRepository;
        this.purchaseOrderItemRepository = purchaseOrderItemRepository;
    }

    public List<InventoryItem> getAllItems(){
        return inventoryItemRepository.findAll();
    }

    public InventoryItem getItemById(Long id){
        Optional<InventoryItem> foundItem = inventoryItemRepository.findById(id);
        if (foundItem.isPresent()){
            return foundItem.get();
        } else {
            throw new InventoryItemNotFoundException("Item not found");
        }
    }

    public InventoryItem saveItem(InventoryItem item){
        return inventoryItemRepository.save(item);
    }

    public boolean deleteItem(Long id) {
        if (inventoryItemRepository.findById(id).isPresent()) {
            if (purchaseOrderItemRepository.existsByInventoryItemId(id)) {
                return false;
            }
            inventoryItemRepository.deleteById(id);
            return true;
        } else {
            throw new InventoryItemNotFoundException("Item not found");
        }
    }

    public InventoryItem updateItem(Long id, InventoryItem item){
        Optional<InventoryItem> foundItem = inventoryItemRepository.findById(id);
        if (foundItem.isPresent()){
            InventoryItem existingItem = foundItem.get();
            existingItem.setName(item.getName());
            existingItem.setQuantity(item.getQuantity());
            existingItem.setCost(item.getCost());
            existingItem.setCategory(item.getCategory());
            existingItem.setDescription(item.getDescription());
            existingItem.setReorderLevel(item.getReorderLevel());
            return saveItem(existingItem);
        } else {
            throw new InventoryItemNotFoundException("Item not found");
        }
    }

    public List<InventoryItem> searchItems(String searchTerm) {
        return inventoryItemRepository.findByNameContainingIgnoreCase(searchTerm);
    }

    public List<InventoryItem> getLowStockItems() {
        return inventoryItemRepository.findAll().stream().filter(InventoryItem::isLowStock).toList();
    }
}
