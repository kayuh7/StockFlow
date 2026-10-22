package com.example.inventory.service;

import com.example.inventory.model.Vendor;
import com.example.inventory.exception.VendorNotFoundException;
import com.example.inventory.repository.PurchaseOrderRepository;
import com.example.inventory.repository.VendorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VendorService {
    private VendorRepository vendorRepository;

    private PurchaseOrderRepository purchaseOrderRepository;

    public VendorService(VendorRepository vendorRepository, PurchaseOrderRepository purchaseOrderRepository){
        this.vendorRepository = vendorRepository;
        this.purchaseOrderRepository = purchaseOrderRepository;
    }

    public List<Vendor> getAllVendors(){
        return vendorRepository.findAll();
    }

    public Vendor getVendorById(Long id){
        Optional<Vendor> foundVendor = vendorRepository.findById(id);
        if (foundVendor.isPresent()){
            return foundVendor.get();
        } else {
            throw new VendorNotFoundException("Vendor not found");
        }
    }

    public Vendor saveVendor(Vendor vendor){
        return vendorRepository.save(vendor);
    }

    public boolean deleteVendor(Long id) {
        if (vendorRepository.findById(id).isPresent()) {
            if (purchaseOrderRepository.existsByVendorId(id)) {
                return false;
            }
            vendorRepository.deleteById(id);
            return true;
        } else {
            throw new VendorNotFoundException("Vendor not found");
        }
    }

    public Vendor updateVendor(Long id, Vendor vendor){
        Optional<Vendor> foundVendor = vendorRepository.findById(id);
        if (foundVendor.isPresent()){
            Vendor existingVendor = foundVendor.get();
            existingVendor.setVendorName(vendor.getVendorName());
            existingVendor.setContactName(vendor.getContactName());
            existingVendor.setPhoneNumber(vendor.getPhoneNumber());
            existingVendor.setEmail(vendor.getEmail());
            existingVendor.setAddress(vendor.getAddress());
            return saveVendor(existingVendor);
        } else {
            throw new VendorNotFoundException("Vendor not found");
        }
    }

    public List<Vendor> searchVendors(String searchTerm) {
        return vendorRepository.findByVendorNameContainingIgnoreCase(searchTerm);
    }

    public long getTotalVendorCount() {
        return vendorRepository.count();
    }
}

