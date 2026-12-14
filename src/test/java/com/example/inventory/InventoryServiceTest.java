package com.example.inventory;
 
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
class InventoryServiceTest {
 
    @Test
    void receiveAddsStock() {
 
        InventoryService service =
            new InventoryService(20, 10);
 
        service.receive(5);
 
        assertEquals(25, service.getStock());
    }
 
    @Test
    void shippingReducesStock() {
 
        InventoryService service =
            new InventoryService(20, 10);
 
        service.ship(12);
 
        assertEquals(8, service.getStock());
 
        assertTrue(service.needsReorder());
    }
 
    @Test
    void insufficientStockRejected() {
 
        InventoryService service =
            new InventoryService(5, 2);
 
        assertThrows(
            IllegalArgumentException.class,
            () -> service.ship(6)
        );
    }
 
    @Test
    void negativeReceiptRejected() {
 
        InventoryService service =
            new InventoryService(5, 2);
 
        assertThrows(
            IllegalArgumentException.class,
            () -> service.receive(-1)
        );
    }
}
