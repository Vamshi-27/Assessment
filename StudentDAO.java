package com.jdbcex;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class StudentDAO {

    String url="jdbc:mysql://localhost:3306/student1";
    String user="root";
    String pass="3031";

    public boolean add(int id,String name,String email){
        String sql="insert into student values (?,?,?)";

        try(Connection con=DriverManager.getConnection(url,user,pass);
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setString(3,email);

            int res=ps.executeUpdate();
            return res>0;

        }
        catch(Exception e){
            System.out.println(e);
        }
        return false;
    }

    public void get(int id){
        String sql="select * from student where id=?";

        try(Connection con=DriverManager.getConnection(url,user,pass);
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();

            if(rs.next()){
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3));
            }
            else{
                System.out.println("data not found");
            }

        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void getAll(){
        String sql="select * from student";

        try(Connection con=DriverManager.getConnection(url,user,pass);
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(sql)){

            while(rs.next()){
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3));
            }

        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public boolean update(int id,String email){
        String sql="update student set email=? where id=?";

        try(Connection con=DriverManager.getConnection(url,user,pass);
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setString(1,email);
            ps.setInt(2,id);

            return ps.executeUpdate()>0;

        }
        catch(Exception e){
            System.out.println(e);
        }
        return false;
    }

    public boolean delete(int id){
        String sql="delete from student where id=?";

        try(Connection con=DriverManager.getConnection(url,user,pass);
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,id);
            return ps.executeUpdate()>0;

        }
        catch(Exception e){
            System.out.println(e);
        }
        return false;
    }
}