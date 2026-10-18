package com.example.inventory.controller;

import com.example.inventory.model.InventoryItem;
import com.example.inventory.model.PurchaseOrder;
import com.example.inventory.model.PurchaseOrderItem;
import com.example.inventory.service.InventoryItemService;
import com.example.inventory.service.PurchaseOrderItemService;
import com.example.inventory.service.PurchaseOrderService;
import com.example.inventory.service.VendorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Controller
public class PurchaseOrderController {

    private PurchaseOrderService purchaseOrderService;
    private VendorService vendorService;
    private InventoryItemService inventoryItemService;
    private PurchaseOrderItemService purchaseOrderItemService;

    public PurchaseOrderController(PurchaseOrderService purchaseOrderService, VendorService vendorService, InventoryItemService inventoryItemService, PurchaseOrderItemService purchaseOrderItemService) {
        this.purchaseOrderService = purchaseOrderService;
        this.vendorService = vendorService;
        this.inventoryItemService = inventoryItemService;
        this.purchaseOrderItemService = purchaseOrderItemService;
    }

    @GetMapping("/purchase-orders")
    public String listPurchaseOrders(Model model) {
        List<PurchaseOrder> purchaseOrders = purchaseOrderService.getAllPurchaseOrders();
        model.addAttribute("purchaseOrders", purchaseOrders);
        return "purchaseOrders";
    }

    @GetMapping("/purchase-orders/add")
    public String showAddPurchaseOrderForm(Model model) {
        PurchaseOrder purchaseOrder = new PurchaseOrder();
        purchaseOrder.setOrderDate(LocalDate.now());
        purchaseOrder.setStatus("Pending");
        model.addAttribute("purchaseOrder", purchaseOrder);
        model.addAttribute("vendors", vendorService.getAllVendors());
        return "addPurchaseOrder";
    }

    @PostMapping("/purchase-orders/add")
    public String savePurchaseOrder(@ModelAttribute("purchaseOrder") PurchaseOrder purchaseOrder) {
        purchaseOrderService.savePurchaseOrder(purchaseOrder);
        return "redirect:/purchase-orders";
    }

    @GetMapping("/purchase-orders/{id}")
    public String viewPurchaseOrder(@PathVariable Long id, Model model) {
        PurchaseOrder purchaseOrder = purchaseOrderService.getPurchaseOrderById(id);
        model.addAttribute("purchaseOrder", purchaseOrder);
        model.addAttribute("inventoryItems", inventoryItemService.getAllItems());
        return "viewPurchaseOrder";
    }

    @PostMapping("/purchase-orders/{id}/items/add")
    public String addPurchaseOrderItem(@PathVariable Long id, @RequestParam Long inventoryItemId, @RequestParam Integer quantity, @RequestParam BigDecimal unitCost) {
        PurchaseOrder purchaseOrder = purchaseOrderService.getPurchaseOrderById(id);
        InventoryItem inventoryItem = inventoryItemService.getItemById(inventoryItemId);
        PurchaseOrderItem purchaseOrderItem = new PurchaseOrderItem(purchaseOrder, inventoryItem, quantity, unitCost);
        purchaseOrderItemService.savePurchaseOrderItem(purchaseOrderItem);
        return "redirect:/purchase-orders/" + id;
    }

    @PostMapping("/purchase-orders/{purchaseOrderId}/items/{itemId}/delete")
    public String deletePurchaseOrderItem(@PathVariable Long purchaseOrderId, @PathVariable Long itemId) {
        purchaseOrderItemService.deletePurchaseOrderItem(itemId);
        return "redirect:/purchase-orders/" + purchaseOrderId;
    }

    @PostMapping("/purchase-orders/{id}/receive")
    public String receivePurchaseOrder(@PathVariable Long id) {
        purchaseOrderService.receivePurchaseOrder(id);
        return "redirect:/purchase-orders/" + id;
    }
}