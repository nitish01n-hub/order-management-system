package com.nitish.orders.order.dto;

public class InventoryResponse {

    private Long id;
    private String sku;
    private Integer quantity;

    public Long getId() { return id; }
    public String getSku() { return sku; }
    public Integer getQuantity() { return quantity; }

    public void setId(Long id) { this.id = id; }
    public void setSku(String sku) { this.sku = sku; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
