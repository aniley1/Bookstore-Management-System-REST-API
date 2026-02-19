package com.example.demo.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.example.demo.entity.OrderStatus;

public class OrderResponse {

    private Long id;
    private LocalDateTime orderDate;
    private Double totalAmount;
    private OrderStatus status;
    private String paymentStatus;
    private UserResponse user;
    private List<OrderItemResponse> items;

    public OrderResponse(Long id,
                         LocalDateTime orderDate,
                         Double totalAmount,
                         OrderStatus status,
                         String paymentStatus,
                         UserResponse user,
                         List<OrderItemResponse> items) {
        this.id = id;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentStatus = paymentStatus;
        this.user = user;
        this.items = items;
    }

    public Long getId() { return id; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public Double getTotalAmount() { return totalAmount; }
    public OrderStatus getStatus() { return status; }
    public String getPaymentStatus() { return paymentStatus; }
    public UserResponse getUser() { return user; }
    public List<OrderItemResponse> getItems() { return items; }
}
