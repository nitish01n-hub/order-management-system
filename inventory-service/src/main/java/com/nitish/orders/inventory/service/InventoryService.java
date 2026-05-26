
package com.nitish.orders.inventory.service;

import com.nitish.orders.inventory.dto.InventoryRequest;
import com.nitish.orders.inventory.entity.Inventory;
import com.nitish.orders.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public Inventory addStock(InventoryRequest request) {

        Inventory inventory = inventoryRepository.findBySku(request.getSku())
                .orElse(new Inventory());

        inventory.setSku(request.getSku());
        inventory.setQuantity(request.getQuantity());

        return inventoryRepository.save(inventory);
    }

    public Inventory getInventory(String sku) {
        return inventoryRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("Inventory not found"));
    }

    public String reduceStock(String sku, Integer quantity) {

        Inventory inventory = inventoryRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("Inventory not found"));

        if (inventory.getQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }

        inventory.setQuantity(inventory.getQuantity() - quantity);

        inventoryRepository.save(inventory);

        return "Stock reduced successfully";
    }
}
