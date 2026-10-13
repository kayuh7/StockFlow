package com.example.inventory.controller;

import com.example.inventory.model.InventoryItem;
import com.example.inventory.service.InventoryItemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class InventoryItemController {
    private InventoryItemService inventoryItemService;

    public InventoryItemController(InventoryItemService inventoryItemService){
        this.inventoryItemService = inventoryItemService;
    }

    @GetMapping("/inventory")
    public String listInventory(Model model){
        List<InventoryItem> inventoryList = inventoryItemService.getAllItems();
        model.addAttribute("inventoryItems", inventoryList);
        return "inventory";
    }

    @GetMapping("/inventory/add")
    public String showAddItemForm(Model model) {
        InventoryItem inventoryItem = new InventoryItem();
        model.addAttribute("inventoryItem", inventoryItem);
        return "add";
    }

    @PostMapping("/inventory/add")
    public String saveItem(@ModelAttribute("inventoryItem") InventoryItem inventoryItem){
        inventoryItemService.saveItem(inventoryItem);
        return "redirect:/inventory";
    }

    @GetMapping("/inventory/edit/{id}")
    public String showEditItemForm(@PathVariable Long id, Model model) {
        InventoryItem inventoryItem = inventoryItemService.getItemById(id);
        model.addAttribute("inventoryItem", inventoryItem);
        return "edit";
    }

    @PostMapping("/inventory/edit/{id}")
    public String editItem(@PathVariable Long id, @ModelAttribute("inventoryItem") InventoryItem inventoryItem){
        inventoryItemService.updateItem(id, inventoryItem);
        return "redirect:/inventory";
    }

    @PostMapping("/inventory/delete/{id}")
    public String deleteITem(@PathVariable Long id){
        inventoryItemService.deleteItem(id);
        return "redirect:/inventory";

    }
}
