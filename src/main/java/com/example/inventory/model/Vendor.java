package com.example.inventory.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Vendor {
    @Id
    @GeneratedValue
    private Long id;

    @NotBlank(message = "Vendor name is required")
    private String vendorName;

    private String contactName;

    private String phoneNumber;

    @Email
    private String email;

    private String address;

    public Vendor(){
    }

    public Vendor(String vendorName, String contactName, String phoneNumber, String email, String address){
        this.vendorName=vendorName;
        this.contactName=contactName;
        this.phoneNumber=phoneNumber;
        this.email=email;
        this.address=address;
    }

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id=id;
    }

    public String getVendorName(){
        return vendorName;
    }

    public void setVendorName(String vendorName){
        this.vendorName=vendorName;
    }

    public String getContactName(){
        return contactName;
    }

    public void setContactName(String contactName){
        this.contactName=contactName;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber=phoneNumber;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email=email;
    }

    public String getAddress(){
        return address;
    }

    public void setAddress(String address){
        this.address=address;
    }

}
