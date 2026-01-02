package com.example.pricecard.model;


import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int price;
    private int originalPrice;

    // getters & setters
    public Long getId() { return id; }

    public String getName() { return name; }

    public int getPrice() { return price; }

    public int getOriginalPrice() { return originalPrice; }

    public void setPrice(int price) { this.price = price; }
}
