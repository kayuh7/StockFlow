package com.example.inventory.controller;

import com.example.inventory.model.InventoryItem;
import com.example.inventory.service.InventoryItemService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class InventoryItemController {
    private InventoryItemService inventoryItemService;

    public InventoryItemController(InventoryItemService inventoryItemService){
        this.inventoryItemService = inventoryItemService;
    }

    @GetMapping("/inventory")
    public String listInventory(@RequestParam(required = false) String searchTerm, Model model){
        if (searchTerm != null && !searchTerm.isBlank()){
            List<InventoryItem> foundItems = inventoryItemService.searchItems(searchTerm);
            model.addAttribute("inventoryItems", foundItems);
        } else {
            List<InventoryItem> inventoryList = inventoryItemService.getAllItems();
            model.addAttribute("inventoryItems", inventoryList);
        }
        return "inventory";
    }

    @GetMapping("/inventory/add")
    public String showAddItemForm(Model model) {
        InventoryItem inventoryItem = new InventoryItem();
        model.addAttribute("inventoryItem", inventoryItem);
        return "add";
    }

    @PostMapping("/inventory/add")
    public String saveItem(@Valid @ModelAttribute("inventoryItem") InventoryItem inventoryItem, BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            return "add";
        } else {
            inventoryItemService.saveItem(inventoryItem);
            return "redirect:/inventory";
        }
    }

    @GetMapping("/inventory/edit/{id}")
    public String showEditItemForm(@PathVariable Long id, Model model) {
        InventoryItem inventoryItem = inventoryItemService.getItemById(id);
        model.addAttribute("inventoryItem", inventoryItem);
        return "edit";
    }

    @PostMapping("/inventory/edit/{id}")
    public String editItem(@PathVariable Long id, @Valid @ModelAttribute("inventoryItem") InventoryItem inventoryItem, BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            return "edit";
        } else {
            inventoryItemService.updateItem(id, inventoryItem);
            return "redirect:/inventory";
        }
    }

    @PostMapping("/inventory/delete/{id}")
    public String deleteItem(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean deleted = inventoryItemService.deleteItem(id);
        if (!deleted) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Inventory item cannot be deleted because it is associated with an existing purchase order."
            );
        }
        return "redirect:/inventory";
    }

}
