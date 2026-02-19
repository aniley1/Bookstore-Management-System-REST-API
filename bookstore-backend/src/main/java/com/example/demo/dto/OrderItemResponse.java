package com.example.demo.dto;

public class OrderItemResponse {

    private String bookTitle;
    private Integer quantity;
    private Double price;

    public OrderItemResponse(String bookTitle, Integer quantity, Double price) {
        this.bookTitle = bookTitle;
        this.quantity = quantity;
        this.price = price;
    }

    public String getBookTitle() { return bookTitle; }
    public Integer getQuantity() { return quantity; }
    public Double getPrice() { return price; }
}
