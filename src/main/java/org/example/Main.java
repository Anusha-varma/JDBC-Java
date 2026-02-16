package org.example;

import java.sql.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mydb";
        String username = "root";
        String password = "root";
        Scanner sc=new Scanner(System.in);
        try {
            Connection con= DriverManager.getConnection(url, username, password);
            System.out.println("DB Connected Successfully");
//            System.out.println("Enter data to insert");
//            PreparedStatement ps1=con.prepareStatement("INSERT INTO people values(?,?,?)");
//            ps1.setInt(1,sc.nextInt());
//            ps1.setString(2,sc.next());
//            ps1.setString(3,sc.next());
//            ps1.execute();
//
//
//            System.out.println("enter data to update");
//            PreparedStatement ps2=con.prepareStatement("Update people set fname=? where id=?");
//            ps2.setString(1,sc.next());
//            ps2.setInt(2,sc.nextInt());
//            int rowsAffected=ps2.executeUpdate();
//            System.out.println("Rows affected: "+rowsAffected);

//            PreparedStatement ps3=con.prepareStatement("Select * from people");
//            ResultSet rs=ps3.executeQuery();
//            while(rs.next()){
//                System.out.println(rs.getInt("id")+" "+rs.getString("fname")+" "+rs.getString("lname"));
//            }
            PreparedStatement ps4=con.prepareStatement("Select * from people order by fname desc");
            ResultSet rs3=ps4.executeQuery();
            while(rs3.next()){
                System.out.println(rs3.getInt("id")+" "+rs3.getString("fname")+" "+rs3.getString("lname"));
            }


//            PreparedStatement ps3=con.prepareStatement("Delete from people where id=?");
//            ps3.setInt(1,1);
//            int rowsDeleted=ps3.executeUpdate();
//            System.out.print("Rows deleted: "+rowsDeleted);
        con.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}