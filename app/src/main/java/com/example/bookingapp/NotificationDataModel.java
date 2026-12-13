package com.example.bookingapp;

public class NotificationDataModel {

    private final int notificationid;
    private final String _id;
    private final String title;
    private final String message;
    private final String timestamp;

    public NotificationDataModel(int notificationid, String _id, String title, String message, String timestamp) {
        this.notificationid = notificationid; // for existing notifications
        this._id = _id;
        this.title = title;
        this.message = message;
        this.timestamp = timestamp;
    }

    public int getNotificationId() { return notificationid; }
    public String getUserId() { return _id; }
    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public String getTimestamp() { return timestamp; }

}
