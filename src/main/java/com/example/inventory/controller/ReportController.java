package com.example.inventory.controller;

import com.example.inventory.model.InventoryItem;
import com.example.inventory.model.InventoryReport;
import com.example.inventory.model.Report;
import com.example.inventory.service.InventoryItemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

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

        Report report = new InventoryReport(inventoryItems);
        InventoryReport inventoryReport = (InventoryReport) report;

        String generatedAt = report.getGeneratedAt()
                .format(DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a"));

        model.addAttribute("inventoryItems", inventoryReport.getInventoryItems());
        model.addAttribute("totalInventoryValue", inventoryReport.getTotalInventoryValue());
        model.addAttribute("generatedAt", generatedAt);
        model.addAttribute("reportSummary", report.generateSummary());

        return "inventoryReport";
    }
}