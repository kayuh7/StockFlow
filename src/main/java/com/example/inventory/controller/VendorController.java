package com.example.inventory.controller;

import com.example.inventory.model.Vendor;
import com.example.inventory.service.VendorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class VendorController {
    private VendorService vendorService;

    public VendorController(VendorService vendorService) {
        this.vendorService = vendorService;
    }

    @GetMapping("/vendors")
    public String listVendors(@RequestParam(required = false) String searchTerm, Model model) {
        if (searchTerm != null && !searchTerm.isBlank()) {
            List<Vendor> foundVendors = vendorService.searchVendors(searchTerm);
            model.addAttribute("vendors", foundVendors);
        } else {
            List<Vendor> vendorList = vendorService.getAllVendors();
            model.addAttribute("vendors", vendorList);
        }
        return "vendors";
    }

    @GetMapping("/vendors/add")
    public String showAddVendorForm(Model model) {
        Vendor vendor = new Vendor();
        model.addAttribute("vendor", vendor);
        return "addVendor";
    }

    @PostMapping("/vendors/add")
    public String saveVendor(@Valid @ModelAttribute("vendor") Vendor vendor, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "addVendor";
        }
        vendorService.saveVendor(vendor);
        return "redirect:/vendors";
    }

    @GetMapping("/vendors/edit/{id}")
    public String showEditVendorForm(@PathVariable Long id, Model model) {
        Vendor vendor = vendorService.getVendorById(id);
        model.addAttribute("vendor", vendor);
        return "editVendor";
    }

    @PostMapping("/vendors/edit/{id}")
    public String editVendor(@PathVariable Long id, @Valid @ModelAttribute("vendor") Vendor vendor, BindingResult bindingResult){
        vendor.setId(id);
        if (bindingResult.hasErrors()) {
            return "editVendor";
        }
        vendorService.updateVendor(id, vendor);
        return "redirect:/vendors";
    }

    @PostMapping("/vendors/delete/{id}")
    public String deleteVendor(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean deleted = vendorService.deleteVendor(id);
        if (!deleted) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Vendor cannot be deleted because it is associated with an existing purchase order."
            );
        }
        return "redirect:/vendors";
    }
}