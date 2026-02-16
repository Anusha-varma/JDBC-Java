package org.example.product.dao;

import org.example.product.entity.Product;

import java.util.List;

public interface ProductDao {
 public void addProduct(Product product);
 public List<Product> findAll();
 public List<Product> findByBrand(String brand);
    public List<Product> findByCategory(String category);
    public List<Product> findByPriceRange(double minPrice, double maxPrice);
    public List<Product> findByName(String name);
    public List<Product> sortByPriceAsc();
    public List<Product> sortByPriceDesc();

}
