package com.hotel.model;

import java.io.Serializable;

public class Room implements Serializable {

    private int roomId;
    private String type;
    private double price;
    private boolean isAvailable;

    // Constructor
    public Room(int roomId, String type, double price) {
        this.roomId = roomId;
        this.type = type;
        this.price = price;
        this.isAvailable = true; // default state
    }

    // Behavior
    public void bookRoom() {
        if (!isAvailable) {
            System.out.println("Room already booked!");
            return;
        }
        isAvailable = false;
    }

    public void checkoutRoom() {
        isAvailable = true;
    }

    // Getters
    public int getRoomId() {
        return roomId;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // Display helper
    @Override
    public String toString() {
        return "Room ID: " + roomId +
                ", Type: " + type +
                ", Price: " + price +
                ", Available: " + isAvailable;
    }
}