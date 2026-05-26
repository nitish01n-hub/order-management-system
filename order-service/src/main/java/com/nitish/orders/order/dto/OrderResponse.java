package com.nitish.orders.order.dto;

import com.nitish.orders.order.entity.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderResponse {

    private String orderNumber;
    private String customerEmail;
    private String sku;
    private Integer quantity;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private LocalDateTime createdAt;

    public OrderResponse(String orderNumber, String customerEmail, String sku,
                         Integer quantity, BigDecimal totalAmount,
                         OrderStatus status, LocalDateTime createdAt) {
        this.orderNumber = orderNumber;
        this.customerEmail = customerEmail;
        this.sku = sku;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.status = status;
        this.createdAt = createdAt;
    }

    public String getOrderNumber() { return orderNumber; }
    public String getCustomerEmail() { return customerEmail; }
    public String getSku() { return sku; }
    public Integer getQuantity() { return quantity; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public OrderStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
