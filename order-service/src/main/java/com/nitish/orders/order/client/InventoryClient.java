package com.nitish.orders.order.client;

import com.nitish.orders.order.dto.InventoryResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "inventory-service")
public interface InventoryClient {

    @GetMapping("/api/inventory/{sku}")
    InventoryResponse getInventory(@PathVariable("sku") String sku);

    @PutMapping("/api/inventory/{sku}/reduce")
    String reduceStock(
            @PathVariable("sku") String sku,
            @RequestParam("quantity") Integer quantity
    );
}