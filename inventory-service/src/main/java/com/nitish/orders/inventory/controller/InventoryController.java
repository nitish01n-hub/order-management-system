package com.nitish.orders.inventory.controller;

import com.nitish.orders.inventory.dto.InventoryRequest;
import com.nitish.orders.inventory.entity.Inventory;
import com.nitish.orders.inventory.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping
    public Inventory addStock(@Valid @RequestBody InventoryRequest request) {
        return inventoryService.addStock(request);
    }

    @GetMapping("/{sku}")
    public Inventory getInventory(@PathVariable("sku") String sku) {
        return inventoryService.getInventory(sku);
    }

    @PutMapping("/{sku}/reduce")
    public String reduceStock(@PathVariable("sku") String sku,
                              @RequestParam("quantity") Integer quantity) {
        return inventoryService.reduceStock(sku, quantity);
    }
}