package com.example.inventory.controller;

import com.example.inventory.model.InventoryItem;
import com.example.inventory.service.InventoryItemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class ReportController {

    private InventoryItemService inventoryItemService;

    public ReportController(InventoryItemService inventoryItemService) {
        this.inventoryItemService = inventoryItemService;
    }

    @GetMapping("/reports/inventory")
    public String inventoryReport(Model model) {
        List<InventoryItem> inventoryItems = inventoryItemService.getAllItems();

        BigDecimal totalInventoryValue = inventoryItems.stream().map(item -> item.getCost().multiply(BigDecimal.valueOf(item.getQuantity()))).reduce(BigDecimal.ZERO, BigDecimal::add);

        String generatedAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a"));

        model.addAttribute("inventoryItems", inventoryItems);
        model.addAttribute("totalInventoryValue", totalInventoryValue);
        model.addAttribute("generatedAt", generatedAt);

        return "inventoryReport";
    }
}