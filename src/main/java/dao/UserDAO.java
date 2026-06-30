/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import database.DBConnection;
import model.User;
import java.sql.*;
/**
 *
 * @author Erfan_pc
 */
public class UserDAO {
    
    public boolean Register(User user){
        String sql = "INSERT INTO users(first_name,last_name,username,password,balance) VALUES(?,?,?,?,?)";
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setString(1,user.getFirstname());
            ps.setString(2,user.getLastname());
            ps.setString(3,user.getUsername());
            ps.setString(4,user.getPassword());
            ps.setDouble(5,user.getBalance());
            
            return ps.executeUpdate() > 0;
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public User Login(String username, String password) {

        String sql =
            "SELECT * FROM users "
            + "WHERE username=? "
            + "AND password=?";

        try(
            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)
        ){

            ps.setString(1, username);
            ps.setString(2, password);

        try(ResultSet rs =
                    ps.executeQuery()){

            if(rs.next()){

                User user = new User();

                user.setId(
                        rs.getInt("id"));

                user.setFirstname(
                        rs.getString("first_name"));

                user.setLastname(
                        rs.getString("last_name"));

                user.setUsername(
                        rs.getString("username"));

                user.setBalance(
                        rs.getDouble("balance"));

                return user;
            }
        }

    }catch(Exception e){

        e.printStackTrace();
    }

    return null;
}
    
    public boolean updateBalance(
        int userId,
        double balance){

        String sql =
            "UPDATE users "
            + "SET balance=? "
            + "WHERE id=?";

        try(
            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)
            ){

            ps.setDouble(1,balance);

            ps.setInt(2,userId);

            return ps.executeUpdate() > 0;

        }catch(Exception e){

            e.printStackTrace();
        }

        return false;
    }
    
}
