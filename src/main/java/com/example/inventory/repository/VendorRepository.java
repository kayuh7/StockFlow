package com.example.inventory.repository;

import com.example.inventory.model.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VendorRepository extends JpaRepository<Vendor, Long> {
        List<Vendor> findByVendorNameContainingIgnoreCase(String searchTerm);
}
