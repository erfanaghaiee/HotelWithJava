/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Erfan_pc
 */
public class Reservation {
    private int id;
    private int userid;
    private int roomId;
    private String checkIn;
    private String checkOut;
    private String roomNumber;
    private String roomType;


    private int nights;
    private double totalCost;
    private String reservationStatus;
    private String reservationDate;
    
    public Reservation(){
        
    }
    public Reservation(int id , int userId , int roomId , String checkIn , String checkOut,
       int nights , double totalCost , String reservationStatus , String reservationDate ){
        
        this.id=id;
        this.userid=userId;
        this.roomId=roomId;
        this.checkIn=checkIn;
        this.checkOut=checkOut;
        this.nights=nights;
        this.totalCost=totalCost;
        this.reservationStatus=reservationStatus;
        this.reservationDate=reservationDate;
        
    }

    public int getId() {
        return id;
    }

    public int getUserid() {
        return userid;
    }

    public int getRoomId() {
        return roomId;
    }

    public String getCheckIn() {
        return checkIn;
    }

    public String getCheckOut() {
        return checkOut;
    }

    public int getNights() {
        return nights;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public String getReservationStatus() {
        return reservationStatus;
    }

    public String getReservationDate() {
        return reservationDate;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUserid(int userid) {
        this.userid = userid;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public void setCheckIn(String chechIn) {
        this.checkIn = chechIn;
    }

    public void setCheckOut(String checkOut) {
        this.checkOut = checkOut;
    }

    public void setNights(int nights) {
        this.nights = nights;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public void setReservationStatus(String reservationStatus) {
        this.reservationStatus = reservationStatus;
    }

    public void setReservationDate(String reservationDate) {
        this.reservationDate = reservationDate;
    }
        public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }
    
    
}

