package com.example.bookingapp;

// template for booking data
public class Booking {
    private final String roomName;
    private final String date;
    private final String time;
    private final String status;

    public Booking(String roomName, String date, String time, String status) {
        this.roomName = roomName;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    public String getRoomName() { return roomName; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getStatus() { return status; }
}
