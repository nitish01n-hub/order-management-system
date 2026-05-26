package com.nitish.orders.order.service;

import com.nitish.orders.order.client.InventoryClient;
import com.nitish.orders.order.dto.InventoryResponse;
import com.nitish.orders.order.dto.OrderRequest;
import com.nitish.orders.order.dto.OrderResponse;
import com.nitish.orders.order.entity.CustomerOrder;
import com.nitish.orders.order.entity.OrderStatus;
import com.nitish.orders.order.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final InventoryClient inventoryClient;

    public OrderService(OrderRepository orderRepository,
                        InventoryClient inventoryClient) {
        this.orderRepository = orderRepository;
        this.inventoryClient = inventoryClient;
    }

    @Transactional
    public OrderResponse placeOrder(OrderRequest request) {
        InventoryResponse inventory = inventoryClient.getInventory(request.getSku());

        if (inventory.getQuantity() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock");
        }

        inventoryClient.reduceStock(request.getSku(), request.getQuantity());

        CustomerOrder order = new CustomerOrder();
        order.setOrderNumber("ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        order.setCustomerEmail(request.getCustomerEmail());
        order.setSku(request.getSku());
        order.setQuantity(request.getQuantity());
        order.setUnitPrice(request.getUnitPrice());
        order.setTotalAmount(request.getUnitPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
        order.setStatus(OrderStatus.PAYMENT_PENDING);

        return mapToResponse(orderRepository.save(order));
    }

    public OrderResponse getOrder(String orderNumber) {
        CustomerOrder order = orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return mapToResponse(order);
    }

    public List<OrderResponse> getOrdersByCustomer(String customerEmail) {
        return orderRepository.findByCustomerEmail(customerEmail)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private OrderResponse mapToResponse(CustomerOrder order) {
        return new OrderResponse(
                order.getOrderNumber(),
                order.getCustomerEmail(),
                order.getSku(),
                order.getQuantity(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getCreatedAt()
        );
    }
}
