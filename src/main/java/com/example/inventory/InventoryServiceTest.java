package com.example.inventory;
 
public class InventoryService {
 
    private int stock;
    private final int reorderLevel;
 
    public InventoryService(int openingStock, int reorderLevel) {
 
        if (openingStock < 0 || reorderLevel < 0) {
            throw new IllegalArgumentException(
                "Values cannot be negative"
            );
        }
 
        this.stock = openingStock;
        this.reorderLevel = reorderLevel;
    }
 
    public void receive(int quantity) {
 
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be positive"
            );
        }
 
        stock += quantity;
    }
 
    public void ship(int quantity) {
 
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be positive"
            );
        }
 
        if (quantity > stock) {
            throw new IllegalArgumentException(
                "Insufficient stock"
            );
        }
 
        stock -= quantity;
    }
 
    public int getStock() {
        return stock;
    }
 
    public boolean needsReorder() {
        return stock <= reorderLevel;
    }
}
has context menu
