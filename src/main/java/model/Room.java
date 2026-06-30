/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Erfan_pc
 */
public class Room {
    private int id;
    private String roomNumber;
    private String roomType;
    private double pricePerNight;
    private int capacity;
    private boolean tv;
    private boolean refrigerator;
    private boolean internet;
    private String status;
    
    public Room(int id , String roomNumber , String roomType , double pricePerNight , int capacity,
       boolean tv , boolean refrigerator , boolean internet , String status){
        this.id=id;
        this.roomNumber=roomNumber;
        this.roomType=roomType;
        this.pricePerNight=pricePerNight;
        this.capacity=capacity;
        this.tv=tv;
        this.refrigerator=refrigerator;
        this.internet=internet;
        this.status=status;
    }

    public Room() {
        
    }

    public int getId() {
        return id;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getStatus() {
        return status;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setTv(boolean tv) {
        this.tv = tv;
    }

    public void setRefrigerator(boolean refrigerator) {
        this.refrigerator = refrigerator;
    }

    public void setInternet(boolean internet) {
        this.internet = internet;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public boolean isTv(){
        return tv;
    }
    public boolean isRefrigerator(){
        return refrigerator;
    }
    public boolean isInternet(){
        return internet;
    }
}
