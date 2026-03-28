/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

/**
 *
 * @author dat
 */
public class Room implements Serializable {

    private String roomID;
    private String roomName;
    private String roomType;
    private double roomRate;
    private int roomCapacity;
    private String roomFuniture;

    public Room() {
    }

    public Room(String roomID, String roomName, String roomType, double roomRate, int roomCapacity, String roomFuniture) {
        this.roomID = roomID;
        this.roomName = roomName;
        this.roomType = roomType;
        this.roomRate = roomRate;
        this.roomCapacity = roomCapacity;
        this.roomFuniture = roomFuniture;
    }

    public Room(String roomID, String roomName, String roomType, double roomRate, int roomCapacity) {
        this.roomID = roomID;
        this.roomName = roomName;
        this.roomType = roomType;
        this.roomRate = roomRate;
        this.roomCapacity = roomCapacity;
    }

    public String getRoomID() {
        return roomID;
    }

    public void setRoomID(String roomID) {
        this.roomID = roomID;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public double getRoomRate() {
        return roomRate;
    }

    public void setRoomRate(double roomRate) {
        this.roomRate = roomRate;
    }

    public int getRoomCapacity() {
        return roomCapacity;
    }

    public void setRoomCapacity(int roomCapacity) {
        this.roomCapacity = roomCapacity;
    }

    public String getRoomFuniture() {
        return roomFuniture;
    }

    public void setRoomFuniture(String roomFuniture) {
        this.roomFuniture = roomFuniture;
    }

    @Override
    public String toString() {
        return String.format("%-6s | %-17s | %-10s | %9.2f | %13d | %-25s", roomID,roomName,roomType,roomRate,roomCapacity,roomFuniture);
    }

    

}
