/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import java.sql.*;
        
/**
 *
 * @author Erfan_pc
 */
public class DBConnection {
    private static final String URL = "jdbc:sqlite:hotel.db";
    
    public static Connection getConnection(){
        try{
            return
                    DriverManager.getConnection(URL);
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
