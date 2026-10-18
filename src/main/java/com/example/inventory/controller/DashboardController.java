package com.example.inventory.controller;

import com.example.inventory.service.InventoryItemService;
import com.example.inventory.service.PurchaseOrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private InventoryItemService inventoryItemService;
    private PurchaseOrderService purchaseOrderService;

    public DashboardController(InventoryItemService inventoryItemService, PurchaseOrderService purchaseOrderService) {
        this.inventoryItemService = inventoryItemService;
        this.purchaseOrderService = purchaseOrderService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("lowStockItems", inventoryItemService.getLowStockItems());
        model.addAttribute("pendingPurchaseOrders", purchaseOrderService.getPendingPurchaseOrders());
        return "dashboard";
    }
}