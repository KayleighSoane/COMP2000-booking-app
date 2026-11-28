package com.example.bookingapp;

public class Request {
    private final String date;
    private final String username;
    private final String roomname;
    private final String time;

    public Request(String date, String username, String roomname, String time) {
        this.date = date;
        this.username = username;
        this.roomname = roomname;
        this.time = time;
    }

    public String getDate() { return date; }
    public String getName() { return username; }
    public String getRoom() { return roomname; }
    public String getTime() { return time; }
}
