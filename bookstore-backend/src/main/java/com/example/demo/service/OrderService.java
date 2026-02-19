package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.OrderItemResponse;
import com.example.demo.dto.OrderRequest;
import com.example.demo.dto.OrderResponse;
import com.example.demo.dto.UserResponse;
import com.example.demo.entity.Book;
import com.example.demo.entity.Order;
import com.example.demo.entity.OrderItem;
import com.example.demo.entity.OrderStatus;
import com.example.demo.entity.User;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.BookRepository;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.UserRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
	private OrderRequest item;

    public OrderService(OrderRepository orderRepository,
                        BookRepository bookRepository,
                        UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }

    // ✅ PLACE ORDER
    public Order placeOrder(OrderRequest request) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        if (book.getStockQuantity() < request.getQuantity()) {
            throw new RuntimeException("Not enough stock");
        }

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(book.getPrice() * request.getQuantity());
        order.setStatus(OrderStatus.PENDING);
        order.setPaymentStatus("PAID");

        OrderItem item = new OrderItem();
        item.setBook(book);
        item.setQuantity(request.getQuantity());
        item.setPrice(book.getPrice());
        item.setOrder(order);

        order.setItems(List.of(item));

        book.setStockQuantity(book.getStockQuantity() - request.getQuantity());

        return orderRepository.save(order);
    }


    // ✅ MY ORDERS
    public List<OrderResponse> myOrders() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return orderRepository.findByUser(user)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // ✅ ALL ORDERS
    public List<Order> allOrders() {
        return orderRepository.findAll();
    }

    // ✅ GET ORDER BY ID
    public OrderResponse getOrderById(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));

        return mapToDTO(order);
    }

    // ✅ UPDATE STATUS
    public Order updateStatus(Long id, OrderStatus status) {

    	Order order = orderRepository.findById(id)
    	        .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));

        order.setStatus(status);

        return orderRepository.save(order);
    }
    
    public Page<OrderResponse> allOrders(int page, int size) {

        return orderRepository.findAll(PageRequest.of(page, size))
                .map(this::mapToDTO);
    }

    
    private OrderResponse mapToDTO(Order order) {

        UserResponse userResponse = new UserResponse(
                order.getUser().getId(),
                order.getUser().getName(),
                order.getUser().getEmail()
        );

        List<OrderItemResponse> itemResponses =
                order.getItems().stream()
                        .map(item -> new OrderItemResponse(
                                item.getBook().getTitle(),
                                item.getQuantity(),
                                item.getPrice()
                        ))
                        .collect(Collectors.toList());

        return new OrderResponse(
                order.getId(),
                order.getOrderDate(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getPaymentStatus(),
                userResponse,
                itemResponses
        );
    }


}
