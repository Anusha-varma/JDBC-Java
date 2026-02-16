package org.example.phone.dao;

import org.example.DatabaseConnection;
import org.example.phone.entity.Phone;

import java.net.ConnectException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PhoneDaoImpl implements PhoneDao{
    @Override
    public void addPhone(Phone p) {
        try {
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("insert into phones(name,brand,price,release_date) values(?,?,?,?);");
            ps.setString(1, p.getName());
            ps.setString(2, p.getBrand());
            ps.setDouble(3, p.getPrice());
            ps.setString(4, p.getRelease_date());
            int rowsAffected=ps.executeUpdate();
            System.out.println("Rows inserted: "+rowsAffected);

        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void deletePhoneById(int id) {
        try {
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("delete from phones where id=?;");
            ps.setInt(1,id);
            int rowsAffected=ps.executeUpdate();
            System.out.println("Rows inserted: "+rowsAffected);

        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

   public List<Phone> findByBrand(String brand){
        List<Phone> phonesList=new ArrayList<>();
       try {
           Connection con = DatabaseConnection.getConnection();
           PreparedStatement ps = con.prepareStatement("select * from phones where brand=?;");
           ps.setString(1, brand);
              ResultSet res=ps.executeQuery();
              while(res.next()){
                  int id=res.getInt("id");
                  String name=res.getString("name");
                  String brand1=res.getString("brand");
                  double price=res.getDouble("price");
                  String release_date=res.getString("release_date");
                  phonesList.add(new Phone(id,name,brand1,price,release_date));
              }

       }
       catch(SQLException e){
           e.printStackTrace();
       }
       return phonesList;
   }

    @Override
    public List<Phone> findAll() {
        List<Phone> phonesList=new ArrayList<>();
        try {
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from phones;");
            ResultSet res=ps.executeQuery();
            while(res.next()){
            int id=res.getInt("id");
            String name=res.getString("name");
            String brand=res.getString("brand");
            double price=res.getDouble("price");
            String release_date=res.getString("release_date");
            phonesList.add(new Phone(id,name,brand,price,release_date));
            }


        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return phonesList;
    }
    @Override
    public List<Phone> sortPhonesByPriceAsc() {
        List<Phone> phonesList=new ArrayList<>();
        try {
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from phones order by Price;");
            ResultSet res=ps.executeQuery();

            while(res.next()){
                int id=res.getInt("id");
                String name=res.getString("name");
                String brand=res.getString("brand");
                double price=res.getDouble("price");
                String release_date=res.getString("release_date");
                phonesList.add(new Phone(id,name,brand,price,release_date));

            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return phonesList;
    }
    @Override
    public List<Phone> sortPhonesByPriceDesc() {
        List<Phone> phonesList=new ArrayList<>();
        try {
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from phones order by Price desc;");
          ResultSet res=ps.executeQuery();

            while(res.next()){
                int id=res.getInt("id");
                String name=res.getString("name");
                String brand=res.getString("brand");
                double price=res.getDouble("price");
                String release_date=res.getString("release_date");
                phonesList.add(new Phone(id,name,brand,price,release_date));
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return phonesList;
    }




    @Override
    public List<Phone> sortPhonesByReleaseDateDesc() {
        List<Phone> phonesList=new ArrayList<>();
        try {
            Connection con=DatabaseConnection.getConnection();
            PreparedStatement ps=con.prepareStatement("select * from phones order by release_date desc;");
            ResultSet res=ps.executeQuery();
            while(res.next()){
                int id=res.getInt("id");
                String name=res.getString("name");
                String brand=res.getString("brand");
                double price=res.getDouble("price");
                String release_date=res.getString("release_date");
                Phone p=new Phone(id,name,brand,price,release_date);
                phonesList.add(p);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return phonesList;
    }

    @Override
    public List<Phone> sortPhonesByReleaseDateAsc() {
        List<Phone> phonesList=new ArrayList<>();
        try {
            Connection con=DatabaseConnection.getConnection();
            PreparedStatement ps=con.prepareStatement("select * from phones order by release_date;");
            ResultSet res=ps.executeQuery();
            while(res.next()){
                int id=res.getInt("id");
                String name=res.getString("name");
                String brand=res.getString("brand");
                double price=res.getDouble("price");
                String release_date=res.getString("release_date");
                Phone p=new Phone(id,name,brand,price,release_date);
                phonesList.add(p);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return phonesList;
    }

    @Override
    public List<Phone> sortByBrandAsc() {
        List<Phone> phonesList=new ArrayList<>();
        try {
            Connection con=DatabaseConnection.getConnection();
            PreparedStatement ps=con.prepareStatement("select * from phones order by brand;");
            ResultSet res=ps.executeQuery();
            while(res.next()){
                int id=res.getInt("id");
                String name=res.getString("name");
                String brand=res.getString("brand");
                double price=res.getDouble("price");
                String release_date=res.getString("release_date");
                Phone p=new Phone(id,name,brand,price,release_date);
                phonesList.add(p);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return phonesList;
    }

    @Override
    public List<Phone> sortByBrandDesc() {
        List<Phone> phonesList=new ArrayList<>();
        try {
            Connection con=DatabaseConnection.getConnection();
            PreparedStatement ps=con.prepareStatement("select * from phones order by brand desc;");
            ResultSet res=ps.executeQuery();
            while(res.next()){
                int id=res.getInt("id");
                String name=res.getString("name");
                String brand=res.getString("brand");
                double price=res.getDouble("price");
                String release_date=res.getString("release_date");
                Phone p=new Phone(id,name,brand,price,release_date);
                phonesList.add(p);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return phonesList;
    }


}
