package com.example.bookingapp;

import java.util.ArrayList;
import java.util.List;

public class RoomData {

    public static List<Room> getRooms() {
        List<Room> list = new ArrayList<>();
        list.add(new Room("Room 1", "Meeting Room", "4", "Whiteboard, monitor", "Suitable for one-to-one meetings, interviews and small team discussions.", R.drawable.room1, 0));
        list.add(new Room("Room 2", "Meeting Room", "6", "Whiteboard, presentation screen", "Suitable for brainstorming sessions and project meetings.", R.drawable.room2, 0));
        list.add(new Room("Room 3", "Meeting Room", "8", "Video-conferencing, large display screen", "Suitable for regular team meetings and remote collaboration.", R.drawable.room3, 0));
        list.add(new Room("Room 4", "Meeting Room", "10", "Presentation equipment, video-conferencing, whiteboard", "Suitable for departmental meetings and client presentations.", R.drawable.room4, 0));
        list.add(new Room("Room 5", "Meeting Room", "12", "Whiteboard, monitor", "Suitable for one-to-one meetings, interviews and small team discussions.", R.drawable.room5, 0));
        list.add(new Room("Room 6", "Seminar Room", "35", "Projector, sound system", "Suitable for workshops, training sessions and presentations.", R.drawable.room6, 0));
        list.add(new Room("Room 7", "Seminar Room", "50", "AV equipment, presentation facilities", "Suitable for large presentations, staff briefings and training events.", R.drawable.room7, 0));
        return list;
    }
    // makes room data accessible to all fragment instead of writing out lots of times
    // temporary data until database is implemented
}
