package org.example.phone.entity;

public class Phone {
    public int id;
    public String name;
    public String brand;
    public double price;
    public String release_date;

    public String getRelease_date() {
        return release_date;
    }

    public void setRelease_date(String release_date) {
        this.release_date = release_date;
    }

    public Phone(int id, String name, String brand, double price, String release_date) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.release_date = release_date;
    }



    public Phone(String name, String brand, double price, String release_date) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.release_date=release_date;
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

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
