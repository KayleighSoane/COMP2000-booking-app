package com.example.bookingapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "booking_app.db";
    private static final int DATABASE_VERSION = 5; // change when database changes

    private static final String TABLE_ROOMS = "rooms";
    private final String TABLE_BOOKINGS = "bookings";
    private final String TABLE_NOTIFICATIONS = "notifications";


    public DatabaseHelper(@Nullable Context context) { // nullable so it can be used in fragments
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createRoomsTable = "CREATE TABLE " + TABLE_ROOMS + " (" +
                "room_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "type TEXT, " +
                "capacity TEXT, " +
                "includes TEXT, " +
                "description TEXT, " +
                "image INTEGER, " +
                "request_count INTEGER)";
        db.execSQL(createRoomsTable);

        String createBookingsTable = "CREATE TABLE " + TABLE_BOOKINGS + " (" +
                "booking_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "room_id INTEGER, " +
                "room_name TEXT, " +
                "image INTEGER, " +
                "user_id TEXT, " +
                "user_firstname TEXT, " +
                "user_lastname TEXT, " +
                "date TEXT, " +
                "time TEXT, " +
                "reason TEXT, " +
                "status TEXT)"; // full database schema to match bookingdatamodel
        db.execSQL(createBookingsTable);

        String createNotificationsTable = "CREATE TABLE " + TABLE_NOTIFICATIONS + " (" +
                "notification_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "user_id TEXT, " +
                "title TEXT, " +
                "message TEXT, " +
                "timestamp TEXT)";
        db.execSQL(createNotificationsTable);

        insertInitialRooms(db);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) { // triggered when database version changes - if database updated, change the version number
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ROOMS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKINGS);
        onCreate(db);
    }



    // ------------- ROOM TABLE -------------

    // populate rooms
    public List<RoomDataModel> getAllRooms() {
        List<RoomDataModel> roomList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT r.room_id, r.name, r.type, r.capacity, r.includes, r.description, r.image, " +
                "COUNT(b.booking_id) AS request_count " +
                "FROM " + TABLE_ROOMS + " r " +
                "LEFT JOIN " + TABLE_BOOKINGS + " b ON r.room_id = b.room_id " + // join tables using room id
                "AND status = 'Pending' " + // only show pending
                "GROUP BY r.room_id, r.name, r.type, r.capacity, r.includes, r.description, r.image";

        Cursor cursor = db.rawQuery(query, null);

            if (cursor.moveToFirst()) {
                do {
                    RoomDataModel room = new RoomDataModel(
                            cursor.getInt(0), // roomid
                            cursor.getString(1), // roomname
                            cursor.getString(2), // etc, table columns
                            cursor.getString(3),
                            cursor.getString(4),
                            cursor.getString(5),
                            cursor.getInt(6),
                            cursor.getInt(7)
                    );
                    roomList.add(room);
                } while (cursor.moveToNext());
            }
            cursor.close();
            return roomList;
    }

    // defined rooms
    private void insertInitialRooms(SQLiteDatabase db) {
        insertRoomHelper(db, "Room 1", "Meeting Room", "4", "Whiteboard, monitor", "Suitable for one-to-one meetings, interviews and small team discussions.", R.drawable.room1); // no static request count
        insertRoomHelper(db, "Room 2", "Meeting Room", "6", "Whiteboard, presentation screen", "Suitable for brainstorming sessions and project meetings.", R.drawable.room2);
        insertRoomHelper(db, "Room 3", "Meeting Room", "8", "Video-conferencing, large display screen", "Suitable for regular team meetings and remote collaboration.", R.drawable.room3);
        insertRoomHelper(db, "Room 4", "Meeting Room", "10", "Presentation equipment, video-conferencing, whiteboard", "Suitable for departmental meetings and client presentations.", R.drawable.room4);
        insertRoomHelper(db, "Room 5", "Meeting Room", "12", "Whiteboard, monitor, projector", "Suitable for low-scale departmental meetings and client presentations.", R.drawable.room5);
        insertRoomHelper(db, "Room 6", "Seminar Room", "35", "Projector, sound system", "Suitable for workshops, training sessions and presentations.", R.drawable.room6);
        insertRoomHelper(db, "Room 7", "Seminar Room", "50", "AV equipment, presentation facilities", "Suitable for large presentations, staff briefings and training events.", R.drawable.room7);
    }

    // insert defined rooms into table
    private void insertRoomHelper(SQLiteDatabase db, String name, String type, String capacity, String includes, String description, int image) {
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("type", type);
        cv.put("capacity", capacity);
        cv.put("includes", includes);
        cv.put("description", description);
        cv.put("image", image);
        cv.put("request_count", 0);
        db.insert(TABLE_ROOMS, null, cv);
    }

    // get room by id (for each user)
    public RoomDataModel getRoomById(int roomId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ROOMS + " WHERE room_id = ?", new String[]{String.valueOf(roomId)});
        RoomDataModel room = null; // default value

        if (cursor.moveToFirst()) {
            room = new RoomDataModel(
                    cursor.getInt(0), // roomid
                    cursor.getString(1), // roomname
                    cursor.getString(2), // etc, table columns
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    cursor.getInt(6),
                    cursor.getInt(7)
            );
        }
        cursor.close();
        return room;
    }

    // get requests for a room
    public List<BookingDataModel> getRequestsForRoom(int roomId) {
        List<BookingDataModel> requestList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_BOOKINGS + " WHERE room_id = ? AND status = ? ORDER BY booking_id DESC", new String[]{String.valueOf(roomId), "Pending"});

        if (cursor.moveToFirst()) {
            do {
                BookingDataModel request = new BookingDataModel(
                        cursor.getInt(0), // bookingid
                        cursor.getInt(1), // roomid
                        cursor.getString(2), // roomname
                        cursor.getInt(3), // image
                        cursor.getString(4), // userid
                        cursor.getString(5), // userfirstname
                        cursor.getString(6), // userlastname
                        cursor.getString(7), // date
                        cursor.getString(8), // time
                        cursor.getString(9), // reason
                        cursor.getString(10) // status
                );
                requestList.add(request);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return requestList;
    }




    // ------------- BOOKING TABLE -------------

    // add booking to table
    public long insertBooking(BookingDataModel booking) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        // NOT booking id since it is auto-incremented
        cv.put("room_id", booking.getRoomId());
        cv.put("room_name", booking.getRoomName());
        cv.put("image", booking.getRoomImage());
        cv.put("user_id", booking.getUserId());
        cv.put("user_firstname", booking.getUserFirstName());
        cv.put("user_lastname", booking.getUserLastName());
        cv.put("date", booking.getBookingDate());
        cv.put("time", booking.getBookingTime());
        cv.put("reason", booking.getBookingReason());
        cv.put("status", booking.getBookingStatus());

        return db.insert(TABLE_BOOKINGS, null, cv);
    }

    public List<BookingDataModel> getUserBookings(String userId) {
        List<BookingDataModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getWritableDatabase(); // allow database to change status to expired

        // checks and updates expired bookings before displaying them
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String today = sdf.format(new Date());
        db.execSQL("UPDATE " + TABLE_BOOKINGS + " SET status = 'Expired' WHERE date < ? AND status = 'Approved'", new String[]{today});

        String query = "SELECT * FROM " + TABLE_BOOKINGS + " WHERE user_id = ? ORDER BY booking_id DESC"; // order by date and time descending
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            do {
                BookingDataModel booking = new BookingDataModel(
                        cursor.getInt(0), // bookingid
                        cursor.getInt(1), // roomid
                        cursor.getString(2), // roomname
                        cursor.getInt(3), // image
                        cursor.getString(4), // userid
                        cursor.getString(5), // userfirstname
                        cursor.getString(6), // userlastname
                        cursor.getString(7), // date
                        cursor.getString(8), // time
                        cursor.getString(9), // reason
                        cursor.getString(10) // status
                );

                list.add(booking);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public void updateBookingStatus(int bookingId, String newStatus, String reason) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("status", newStatus);
        if (reason != null && !reason.trim().isEmpty()) cv.put("reason", reason);
        db.update(TABLE_BOOKINGS, cv, "booking_id = ?", new String[]{String.valueOf(bookingId)});
    }

    public BookingDataModel getBookingById(int bookingId) { // view booking details in bookingdetailsfragment
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_BOOKINGS + " WHERE booking_id = ?", new String[]{String.valueOf(bookingId)});
        BookingDataModel booking = null; // default value

        if (cursor.moveToFirst()) {
            booking = new BookingDataModel(
                    cursor.getInt(0), // bookingid
                    cursor.getInt(1), // roomid
                    cursor.getString(2), // roomname
                    cursor.getInt(3), // image
                    cursor.getString(4), // userid
                    cursor.getString(5), // userfirstname
                    cursor.getString(6), // userlastname
                    cursor.getString(7), // date
                    cursor.getString(8), // time
                    cursor.getString(9), // reason
                    cursor.getString(10) // status
            );
        }
        cursor.close();
        return booking;
    }

    // used to filter time slots to prevent access to booked slots
    // updated from just returning booked slots to also returning booking id so that managers can access employee's booking details by selecting booked chips
    public Map<String, Integer> getBookedTimeSlots(int roomId, String date) {
        Map<String, Integer> bookedSlots = new HashMap<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT time, booking_id FROM " + TABLE_BOOKINGS + " WHERE room_id = ? AND date = ? AND status != 'Cancelled' AND status != 'Rejected'";
        // can still see bookings that have been requested, still requestable by other users.
        // if one user's reason is better than another's, manager may choose to approve one person over another.
        // also extracts booking id
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(roomId), date});

        if (cursor.moveToFirst()) {
            do {
                String time = cursor.getString(0);
                int bookingId = cursor.getInt(1);
                bookedSlots.put(time, bookingId);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return bookedSlots;
    }




    // ------------- NOTIFICATION TABLE -------------

    // new notifications
    public void insertNotification(String userId, String title, String message, String timestamp) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("user_id", userId);
        cv.put("title", title);
        cv.put("message", message);
        cv.put("timestamp", timestamp);
        db.insert(TABLE_NOTIFICATIONS, null, cv);
    }

    // show existing notifications
    public List<NotificationDataModel> getUserNotifications(String userId, boolean isManager) {
        List<NotificationDataModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        if (isManager) { // manager's notifications will be new pending requests
            String query = "SELECT * FROM " + TABLE_BOOKINGS + " WHERE status = 'Pending' ORDER BY booking_id DESC";
            Cursor cursor = db.rawQuery(query, null);

            if (cursor.moveToFirst()) {
                do {
                    int bookingId = cursor.getInt(0);
                    String roomName = cursor.getString(2);
                    String firstname = cursor.getString(5);
                    String lastname = cursor.getString(6);
                    String date = cursor.getString(7);
                    String time = cursor.getString(8);

                    String title = "New Request";
                    String message = firstname + " " + lastname + " requested " + roomName + " on " + date + " at " + time;

                    list.add(new NotificationDataModel(
                            bookingId,
                            "manager",
                            title,
                            message,
                            date
                    ));
                } while (cursor.moveToNext());
            }
            cursor.close();

        } else {

            Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NOTIFICATIONS + " WHERE user_id = ? ORDER BY notification_id DESC", new String[]{String.valueOf(userId)});

            if (cursor.moveToFirst()) {
                do {
                    list.add(new NotificationDataModel(
                            cursor.getInt(0), // notificationid
                            cursor.getString(1), // userid
                            cursor.getString(2), // title
                            cursor.getString(3), // message
                            cursor.getString(4) // timestamp
                    ));
                } while (cursor.moveToNext());
            }
            cursor.close();
        }
        return list;
    }

}
