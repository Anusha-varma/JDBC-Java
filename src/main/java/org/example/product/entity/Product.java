package org.example.product.entity;

public class Product {
    public int id;
    public String name;
    public double price;
    public String brand;
    public String category;
    public int rating;

    public Product(String name, double price, String brand, String category, int rating, int discountPercentage) {
        this.name = name;
        this.price = price;
        this.brand = brand;
        this.category = category;
        this.rating = rating;
        this.discountPercentage = discountPercentage;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public int getDiscountPercentage() {
        return discountPercentage;
    }

    public void setDiscountPercentage(int discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    public Product(int id, String name, double price, String brand, String category, int rating, int discountPercentage) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.brand = brand;
        this.category = category;
        this.rating = rating;
        this.discountPercentage = discountPercentage;
    }

    public int discountPercentage;
}
