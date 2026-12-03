package com.example.bookingapp;

public class BookingDataModel {
    private int bookingid;
    private int roomid;
    private String roomname;
    private int roomimage; // required for bookingdetails page
    private int userid; // user id required to show user's booking on their page
    private String userfirstname; // required for booking details page
    private String userlastname;
    private String bookingdate;
    private String bookingtime;
    private String bookingreason;
    private String bookingstatus; // will include pending, no need for requests table

    public BookingDataModel(int bookingid, int roomid, String roomname, int roomimage, int userid, String userfirstname, String userlastname, String bookingdate, String bookingtime, String bookingreason, String bookingstatus) {
        this.bookingid = bookingid; // for existing bookings
        this.roomid = roomid;
        this.roomname = roomname;
        this.roomimage = roomimage;
        this.userid = userid;
        this.userfirstname = userfirstname;
        this.userlastname = userlastname;
        this.bookingdate = bookingdate;
        this.bookingtime = bookingtime;
        this.bookingreason = bookingreason;
        this.bookingstatus = bookingstatus;
    }

    public BookingDataModel (int roomid, String roomname, int roomimage, int userid, String userfirstname, String userlastname, String bookingdate, String bookingtime, String bookingreason, String bookingstatus) {
        this.bookingid = -1; // for new bookings
        this.roomid = roomid;
        this.roomname = roomname;
        this.roomimage = roomimage;
        this.userid = userid;
        this.userfirstname = userfirstname;
        this.userlastname = userlastname;
        this.bookingdate = bookingdate;
        this.bookingtime = bookingtime;
        this.bookingreason = bookingreason;
        this.bookingstatus = bookingstatus;

    }

    public int getBookingId() { return bookingid; }
    public int getRoomId() { return roomid; }
    public String getRoomName() { return roomname; }
    public int getRoomImage() { return roomimage; }
    public int getUserId() { return userid; }
    public String getUserFirstName() { return userfirstname; }
    public String getUserLastName() { return userlastname; }
    public String getBookingDate() { return bookingdate; }
    public String getBookingTime() { return bookingtime; }
    public String getBookingReason() { return bookingreason; }
    public String getBookingStatus() { return bookingstatus; }
}
