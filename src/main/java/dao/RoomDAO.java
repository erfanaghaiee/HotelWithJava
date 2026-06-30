/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import database.DBConnection;
import model.Room;
import java.util.*;
import java.sql.*;
/**
 *
 * @author Erfan_pc
 */
public class RoomDAO {
    public List<Room> getAllRooms(){
        List<Room> rooms = new ArrayList<>();
        
        String sql = "SELECT * FROM rooms";
        
        try(
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            
            while(rs.next()){
               
                
                Room room = new Room();
                
                room.setId(rs.getInt("id"));
                room.setRoomNumber(rs.getString("room_number"));
                room.setRoomType(rs.getString("room_type"));
                room.setPricePerNight(rs.getDouble("price_per_night"));
                room.setCapacity(rs.getInt("capacity"));
                room.setTv(rs.getInt("tv")==1);
                room.setRefrigerator(rs.getInt("refrigerator")==1);
                room.setInternet(rs.getInt("internet")==1);
                room.setStatus(rs.getString("status"));
                
                rooms.add(room);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return rooms;
    }
    public List<Room> getRoomsByType(String roomType){

        List<Room> rooms = new ArrayList<>();

        String sql =
                "SELECT * FROM rooms WHERE room_type=?";

        try(
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ){

            ps.setString(1, roomType);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Room room = new Room();

                room.setId(rs.getInt("id"));
                room.setRoomNumber(rs.getString("room_number"));
                room.setRoomType(rs.getString("room_type"));
                room.setPricePerNight(rs.getDouble("price_per_night"));
                room.setCapacity(rs.getInt("capacity"));
                room.setStatus(rs.getString("status"));

                rooms.add(room);
            }

        }catch(Exception e){

            e.printStackTrace();
        }

        return rooms;
    }
    
}
