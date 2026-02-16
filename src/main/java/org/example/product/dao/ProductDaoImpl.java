package org.example.product.dao;

import org.example.DatabaseConnection;
import org.example.phone.entity.Phone;
import org.example.product.entity.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDaoImpl implements ProductDao{

    @Override
    public void addProduct(Product product) {
        try{
          Connection con= DatabaseConnection.getConnection();
            PreparedStatement ps=con.prepareStatement("insert into products(name,price,brand,category,rating) values(?,?,?,?,?);");
            ps.setString(1,product.getName());
            ps.setDouble(2,product.getPrice());
            ps.setString(3,product.getBrand());
            ps.setString(4,product.getCategory());
            ps.setInt(5,product.getRating());
            int rowsAffected=ps.executeUpdate();
            System.out.println("Rows inserted: "+rowsAffected);
        }
        catch(SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Product> findAll() {
        List<Product> ProductsList = new ArrayList<>();
        try {
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from products;");
            ResultSet res = ps.executeQuery();
            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");
                double price = res.getDouble("price");
                String brand = res.getString("brand");
                String category = res.getString("category");
                int rating = res.getInt("rating");
                Product p = new Product(name, price, brand, category, rating, 0);
                p.setId(id);
                ProductsList.add(p);

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ProductsList;
    }

    @Override
    public List<Product> findByBrand(String brand) {
        List<Product> ProductsList = new ArrayList<>();
        if (brand == null) {
            return ProductsList;
        }
        String sql = "select * from products where brand = ?;";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, brand);
            try (ResultSet res = ps.executeQuery()) {
                while (res.next()) {
                    int id = res.getInt("id");
                    String name = res.getString("name");
                    double price = res.getDouble("price");
                    String brand1 = res.getString("brand");
                    String category = res.getString("category");
                    int rating = res.getInt("rating");
                    Product p = new Product(name, price, brand1, category, rating, 0);
                    p.setId(id);
                    ProductsList.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ProductsList;
    }

    @Override
    public List<Product> findByCategory(String category) {
        List<Product> ProductsList = new ArrayList<>();
        String sql = "select * from products where category = ?;";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, category);
            try (ResultSet res = ps.executeQuery()) {
                while (res.next()) {
                    int id = res.getInt("id");
                    String name = res.getString("name");
                    double price = res.getDouble("price");
                    String brand = res.getString("brand");
                    String category1 = res.getString("category");
                    int rating = res.getInt("rating");
                    Product p = new Product(name, price, brand, category1, rating, 0);
                    p.setId(id);
                    ProductsList.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ProductsList;
    }

    @Override
    public List<Product> findByPriceRange(double minPrice, double maxPrice) {
       List<Product> ProductsList = new ArrayList<>();
        String sql = "select * from products where price between ? and ?;";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, minPrice);
            ps.setDouble(2, maxPrice);
            try (ResultSet res = ps.executeQuery()) {
                while (res.next()) {
                    int id = res.getInt("id");
                    String name = res.getString("name");
                    double price = res.getDouble("price");
                    String brand = res.getString("brand");
                    String category = res.getString("category");
                    int rating = res.getInt("rating");
                    Product p = new Product(name, price, brand, category, rating, 0);
                    p.setId(id);
                    ProductsList.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ProductsList;
    }

    @Override
    public List<Product> findByName(String name) {
        List<Product> ProductsList = new ArrayList<>();
        String sql = "select * from products where name = ?;";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            try (ResultSet res = ps.executeQuery()) {
                while (res.next()) {
                    int id = res.getInt("id");
                    String name1 = res.getString("name");
                    double price = res.getDouble("price");
                    String brand = res.getString("brand");
                    String category = res.getString("category");
                    int rating = res.getInt("rating");
                    Product p = new Product(name1, price, brand, category, rating, 0);
                    p.setId(id);
                    ProductsList.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ProductsList;
    }

    @Override
    public List<Product> sortByPriceAsc() {
        List<Product> productsList=new ArrayList<>();
        try {
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from products order by Price;");
            ResultSet res=ps.executeQuery();

            while(res.next()){
                int id=res.getInt("id");
                String name=res.getString("name");
                String brand=res.getString("brand");
                double price=res.getDouble("price");
                String category=res.getString("category");
                int rating=res.getInt("rating");
                int discountPercentage=res.getInt("discountPercentage");
                productsList.add(new Product(name, price, brand, category, rating, 0));

            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return productsList;
    }

    @Override
    public List<Product> sortByPriceDesc() {
        List<Product> productsList=new ArrayList<>();
        try {
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from products order by Price desc;");
            ResultSet res=ps.executeQuery();

            while(res.next()){
                int id=res.getInt("id");
                String name=res.getString("name");
                String brand=res.getString("brand");
                double price=res.getDouble("price");
                String category=res.getString("category");
                int rating=res.getInt("rating");
                int discountPercentage=res.getInt("discountPercentage");
                productsList.add(new Product(name, price, brand, category, rating, 0));

            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return productsList;
    }
}
