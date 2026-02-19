package com.example.demo.dto;

public class BookResponse {

    private Long id;
    private String title;
    private String author;
    private Double price;
    private Integer stockQuantity;

    public BookResponse(Long id, String title, String author,
                        Double price, Integer stockQuantity) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public Double getPrice() { return price; }
    public Integer getStockQuantity() { return stockQuantity; }
}
