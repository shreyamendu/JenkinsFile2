
package com.example.inventory;

public class InventoryService {

    private int stock;
    private int reorderLevel;

    public InventoryService(int stock, int reorderLevel) {
        this.stock = stock;
        this.reorderLevel = reorderLevel;
    }

    public void ship(int quantity) {
        if (quantity <= stock) {
            stock -= quantity;
        } else {
            System.out.println("Insufficient stock!");
        }
    }

    public int getStock() {
        return stock;
    }

    public boolean needsReorder() {
        return stock <= reorderLevel;
    }
}
