package com.example.trymart;

public class Product {
    private String name;
    private final String category;
    private final String price;
    private final String description;

    public Product(String name, String category, String price, String description) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.description = description;
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public String getPrice() { return price; }
    public String getDescription() { return description; }
}
