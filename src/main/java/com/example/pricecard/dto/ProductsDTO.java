package com.example.pricecard.dto;


public class ProductsDTO {

    private Long id;
    private String name;
    private int price;
    private int originalPrice;

    public ProductsDTO(Long id, String name, int price, int originalPrice) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.originalPrice = originalPrice;
    }

    // getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getOriginalPrice() { return originalPrice; }
}
