package com.example.inventory.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

@Entity
public class InventoryItem {

    @Id
    @GeneratedValue
    private Long id;

    @NotBlank(message="Item name is required")
    private String name;

    @NotNull(message="Quantity is required")
    @PositiveOrZero(message="Quantity cannot be negative")
    private Integer quantity;

    @NotNull(message="Cost is required")
    @PositiveOrZero(message="Cost cannot be negative")
    private BigDecimal cost;

    @NotBlank(message="Category is required")
    private String category;

    private String description;

    @NotNull(message="Reorder level is required")
    @PositiveOrZero(message="Reorder level cannot be negative")
    private Integer reorderLevel;

    public InventoryItem(){
    }

    public InventoryItem(String name, Integer quantity, BigDecimal cost, String category, String description, Integer reorderLevel){
        this.name=name;
        this.quantity=quantity;
        this.cost=cost;
        this.category=category;
        this.description=description;
        this.reorderLevel=reorderLevel;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id){
        this.id=id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
    }

    public Integer getQuantity(){
        return quantity;
    }

    public void setQuantity(Integer quantity){
        this.quantity=quantity;
    }

    public BigDecimal getCost(){
        return cost;
    }

    public void setCost(BigDecimal cost){
        this.cost=cost;
    }

    public String getCategory(){
        return category;
    }

    public void setCategory(String category){
        this.category=category;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description=description;
    }

    public Integer getReorderLevel(){
        return reorderLevel;
    }

    public void setReorderLevel(Integer reorderLevel){
        this.reorderLevel=reorderLevel;
    }

    public boolean isLowStock() {
        return quantity <= reorderLevel;
    }

    public BigDecimal getInventoryValue() {
        return cost.multiply(BigDecimal.valueOf(quantity));
    }
}
