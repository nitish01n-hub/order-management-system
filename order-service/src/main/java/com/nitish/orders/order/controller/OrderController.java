package com.nitish.orders.order.controller;

import com.nitish.orders.order.dto.OrderRequest;
import com.nitish.orders.order.dto.OrderResponse;
import com.nitish.orders.order.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse placeOrder(@Valid @RequestBody OrderRequest request) {
        return orderService.placeOrder(request);
    }

    @GetMapping("/{orderNumber}")
    public OrderResponse getOrder(@PathVariable String orderNumber) {
        return orderService.getOrder(orderNumber);
    }

    @GetMapping("/customer/{customerEmail}")
    public List<OrderResponse> getOrdersByCustomer(@PathVariable String customerEmail) {
        return orderService.getOrdersByCustomer(customerEmail);
    }
}
