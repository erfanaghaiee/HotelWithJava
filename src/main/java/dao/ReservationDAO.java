/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import database.DBConnection;
import model.Reservation;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Erfan_pc
 */
public class ReservationDAO {
    
    public boolean addReservation(Reservation reservation){
        
        String sql = "INSERT INTO reservations(user_id,room_id,check_in,check_out,nights,total_cost,"
                + "reservation_status,reservation_date) VALUES(?,?,?,?,?,?,?,?)";
        try(Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,reservation.getUserid());
            ps.setInt(2,reservation.getRoomId());
            ps.setString(3,reservation.getCheckIn());
            ps.setString(4,reservation.getCheckOut());
            ps.setInt(5,reservation.getNights());
            ps.setDouble(6,reservation.getTotalCost());
            ps.setString(7,reservation.getReservationStatus());
            ps.setString(8,reservation.getReservationDate());
            
            return ps.executeUpdate()>0;
        }
        catch(Exception e){
            e.printStackTrace();
        }
      return false;  
    }
    public boolean isRoomReserved(
        int roomId,
        String checkIn,
        String checkOut){

        String sql =
                "SELECT COUNT(*) "
                + "FROM reservations "
                + "WHERE room_id=? "
                + "AND reservation_status='ACTIVE' "
                + "AND (check_in < ? AND check_out > ?)";

        try(
            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)
        ){

            ps.setInt(1, roomId);

            ps.setString(2, checkOut);

            ps.setString(3, checkIn);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                return rs.getInt(1) > 0;

            }

        }catch(Exception e){

            e.printStackTrace();

        }

        return false;
    }
    public List<Reservation> getReservationsByUser(int userId){

        List<Reservation> list = new ArrayList<>();

        String sql =
                "SELECT r.*, rm.room_number, rm.room_type "
              + "FROM reservations r "
              + "JOIN rooms rm "
              + "ON r.room_id = rm.id "
              + "WHERE r.user_id=?";

        try(
                Connection con = DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ){

            ps.setInt(1,userId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Reservation reservation =
                        new Reservation();

                reservation.setId(
                        rs.getInt("id"));

                reservation.setRoomId(
                        rs.getInt("room_id"));

                reservation.setCheckIn(
                        rs.getString("check_in"));

                reservation.setCheckOut(
                        rs.getString("check_out"));

                reservation.setNights(
                        rs.getInt("nights"));

                reservation.setTotalCost(
                        rs.getDouble("total_cost"));

                reservation.setReservationStatus(
                        rs.getString("reservation_status"));

                reservation.setRoomNumber(
                        rs.getString("room_number"));

                reservation.setRoomType(
                        rs.getString("room_type"));

                list.add(reservation);
            }

        }catch(Exception e){

            e.printStackTrace();
        }

        return list;
    }
    public boolean cancelReservation(int reservationId){

        String sql =
                "UPDATE reservations "
              + "SET reservation_status=? "
              + "WHERE id=?";

        try(
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ){

            ps.setString(1,"CANCELLED");

            ps.setInt(2,reservationId);

            return ps.executeUpdate() > 0;

        }catch(Exception e){

            e.printStackTrace();
        }

        return false;
    }
    public double getReservationCost(int reservationId){

        String sql =
                "SELECT total_cost "
              + "FROM reservations "
              + "WHERE id=?";

        try(
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ){

            ps.setInt(1,reservationId);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()){

                return rs.getDouble("total_cost");
            }

        }catch(Exception e){

            e.printStackTrace();
        }

        return 0;
    }
    public String getReservationStatus(int reservationId){

        String sql =
                "SELECT reservation_status "
              + "FROM reservations "
              + "WHERE id=?";

        try(
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ){

            ps.setInt(1,reservationId);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()){

                return rs.getString("reservation_status");
            }

        }catch(Exception e){

            e.printStackTrace();
        }

        return "";
    }
    
}
