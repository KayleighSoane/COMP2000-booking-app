package com.example.bookingapp;

public class RoomDataModel {

    private int roomid;
    private String roomname;
    private String roomtype;
    private String roomcapacity; // can be a string since it doesn't change
    private String roomincludes;
    private String roomdescription;
    private int roomimage;
    private int roomrequestcount;

    public RoomDataModel(int roomid, String roomname, String roomtype, String roomcapacity, String roomincludes, String roomdescription, int roomimage, int roomrequestcount) {
        this.roomid = roomid; // for existing rooms
        this.roomname = roomname;
        this.roomtype = roomtype;
        this.roomcapacity = roomcapacity;
        this.roomincludes = roomincludes;
        this.roomdescription = roomdescription;
        this.roomimage = roomimage;
        this.roomrequestcount = roomrequestcount;
    }

    public RoomDataModel (String roomname, String roomtype, String roomcapacity, String roomincludes, String roomdescription, int roomimage, int roomrequestcount) {
        this.roomid = -1; // for new rooms
        this.roomname = roomname;
        this.roomtype = roomtype;
        this.roomcapacity = roomcapacity;
        this.roomincludes = roomincludes;
        this.roomdescription = roomdescription;
        this.roomimage = roomimage;
        this.roomrequestcount = roomrequestcount;
    }

    // getters and setters

    public int getRoomId() { return roomid; }
    public String getRoomName() { return roomname; }
    public String getRoomType() { return roomtype; }
    public String getRoomCapacity() { return roomcapacity; }
    public String getRoomIncludes() { return roomincludes; }
    public String getRoomDescription() { return roomdescription; }
    public int getRoomImage() { return roomimage; }
    public int getRoomRequestCount() { return roomrequestcount; }


}
