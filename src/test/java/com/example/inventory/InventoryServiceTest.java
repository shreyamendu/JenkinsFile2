
package com.example.inventory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryServiceTest {

    @Test
    public void testShipReducesStock() {

        InventoryService inventory =
            new InventoryService(20, 10);

        inventory.ship(12);

        assertEquals(8, inventory.getStock());
    }

    @Test
    public void testNeedsReorder() {

        InventoryService inventory =
            new InventoryService(20, 10);

        inventory.ship(12);

        assertTrue(inventory.needsReorder());
    }

    @Test
    public void testNoReorderRequired() {

        InventoryService inventory =
            new InventoryService(20, 10);

        inventory.ship(5);

        assertFalse(inventory.needsReorder());
    }

    @Test
    public void testInsufficientStock() {

        InventoryService inventory =
            new InventoryService(20, 10);

        inventory.ship(25);

        assertEquals(20, inventory.getStock());
    }
}
