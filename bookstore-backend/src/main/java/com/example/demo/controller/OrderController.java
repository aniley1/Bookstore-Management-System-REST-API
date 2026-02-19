package com.example.demo.controller;

import com.example.demo.dto.OrderRequest;
import com.example.demo.dto.OrderResponse;
import com.example.demo.entity.Order;
import com.example.demo.entity.OrderStatus;
import com.example.demo.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	
	@PutMapping("/{id}/status")
	@PreAuthorize("hasRole('ADMIN')")
	public Order updateStatus(
	        @PathVariable Long id,
	        @RequestParam OrderStatus status) {
	    return orderService.updateStatus(id, status);
	}

	
	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
	public OrderResponse getOrderById(@PathVariable Long id) {
	    return orderService.getOrderById(id);
	}

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // CUSTOMER
    @PostMapping
    public Order placeOrder(@Validated @RequestBody OrderRequest request) {
        return orderService.placeOrder(request);
    }

    @GetMapping("/my")
    public List<OrderResponse> myOrders() {
        return orderService.myOrders();
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Page<OrderResponse> allOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return orderService.allOrders(page, size);
    }
    
    @PostMapping("/test")
    public String test(Authentication authentication) {
        System.out.println("AUTH: " + authentication);
        return "OK";
    }

}
