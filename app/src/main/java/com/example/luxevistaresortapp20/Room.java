package com.example.luxevistaresortapp20;

public class Room {
    private String roomName;
    private String roomType;
    private double price;
    private int availability;
    private byte[] roomImage;

    // Constructor
    public Room(String roomName, String roomType, double price, int availability, byte[] roomImage) {
        this.roomName = roomName;
        this.roomType = roomType;
        this.price = price;
        this.availability = availability;
        this.roomImage = roomImage;
    }

    // Getters
    public String getRoomName() {
        return roomName;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getRoomPrice() {
        return price;
    }

    public boolean isAvailable() {
        return availability == 1;
    }

    public byte[] getRoomImage() {
        return roomImage;
    }
}
