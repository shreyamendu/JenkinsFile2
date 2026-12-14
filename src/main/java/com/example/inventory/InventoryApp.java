package com.example.inventory;
 
public class InventoryApp {
 
    public static void main(String[] args) {
 
        InventoryService inventory =
            new InventoryService(20, 10);
 
        inventory.ship(12);
 
        System.out.println(
            "Remaining stock: " + inventory.getStock()
        );
 
        System.out.println(
            "Reorder required: " + inventory.needsReorder()
        );
    }
}
