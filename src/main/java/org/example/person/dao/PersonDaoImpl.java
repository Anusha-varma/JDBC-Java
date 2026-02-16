package org.example.dao;

import org.example.DatabaseConnection;
import org.example.entity.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonDaoImpl implements PersonDao{
    @Override
    public List<Person> findAll() {
        List<Person> personList=new ArrayList<>();
   try(Connection con = DatabaseConnection.getConnection();) {
       PreparedStatement ps=con.prepareStatement("Select * from people");
       ResultSet res=ps.executeQuery();

       while(res.next()){
           int id=res.getInt("id");
              String fname=res.getString("fname");
              String lname=res.getString("lname");
              Person p=new Person(id,fname,lname);
              personList.add(p);
       }

   }catch(SQLException e){
         e.printStackTrace();
   }return personList;
    }

    @Override
    public void addPerson(Person person) {
    try(Connection con=DatabaseConnection.getConnection();){
       PreparedStatement ps=con.prepareStatement("Insert into people(fname,lname) values(?,?)" );
       ps.setString(1,person.getFname());
         ps.setString(2,person.getLname());
         int rowsAffected=ps.executeUpdate();
        System.out.println("Rows affected: "+rowsAffected);
    }
    catch(SQLException e){
        e.printStackTrace();
    }
    }


    @Override
    public void updatePersonById(int pid, String pfname) {
        try (Connection con = DatabaseConnection.getConnection();) {
            PreparedStatement ps = con.prepareStatement("Update people set fname=pfname where id=pid");
            int rowsAffected = ps.executeUpdate();
            System.out.println("Rows affected: " + rowsAffected);
        } catch (SQLException e) {
            e.printStackTrace();

        }
    }


    @Override
    public void deletePersonById(int pid) {
        try(Connection con = DatabaseConnection.getConnection();) {
            PreparedStatement ps=con.prepareStatement("Delete from people where id=?");
            ps.setInt(1,pid);
            int rowsAffected=ps.executeUpdate();
            System.out.println("Rows affected: "+rowsAffected);

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void findPersonById(int id) {
        try(Connection con = DatabaseConnection.getConnection();) {
            PreparedStatement ps=con.prepareStatement("Select * from people");
            ResultSet res=ps.executeQuery();
        int f=0;
            while(res.next()){
               if(id==res.getInt("id")){
                   f=1;
                     int id1=res.getInt("id");
                     String fname=res.getString("fname");
                     String lname=res.getString("lname");
                     Person p=new Person(id1,fname,lname);
                     System.out.println(p.getId()+" "+p.getFname()+" "+p.getLname());
                     break;
               }
            }
            if(f==0){
                System.out.println("Person with id "+id+" not found.");
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void sortByFname() {
        try(Connection con = DatabaseConnection.getConnection();) {
            PreparedStatement ps=con.prepareStatement("Select * from people order by fname");
            ResultSet res=ps.executeQuery();
            while(res.next()){
                System.out.println(res.getInt("id")+" "+res.getString("fname")+" "+res.getString("lname"));
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public boolean existsById(int id) {
        try (Connection con = DatabaseConnection.getConnection();) {
            PreparedStatement ps = con.prepareStatement("Select * from people");
            ResultSet res = ps.executeQuery();
            while (res.next()) {
                if (id == res.getInt("id")) {
                    return true;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

}
