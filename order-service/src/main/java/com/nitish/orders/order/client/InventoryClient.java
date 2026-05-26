package com.nitish.orders.order.client;

import com.nitish.orders.order.dto.InventoryResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "inventory-service", url = "http://localhost:8083")
public interface InventoryClient {

    @GetMapping("/api/inventory/{sku}")
    InventoryResponse getInventory(@PathVariable String sku);

    @PutMapping("/api/inventory/{sku}/reduce")
    String reduceStock(@PathVariable String sku, @RequestParam Integer quantity);
}
