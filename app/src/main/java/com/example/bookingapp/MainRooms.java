package com.example.bookingapp;

import android.os.Bundle;
import android.content.Intent;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainRooms extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.mainrooms);

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigationView);
        NavigationHelper.setupBottomNav(this, R.id.rooms);

        // Set up RecyclerView
        RecyclerView recyclerView = findViewById(R.id.bookingcardrecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this)); // cards scroll vertically

        // Calls getRoomData defined below
        List<Room> rooms = RoomData.getRooms();

        // Creates new adapter with room data and click listener
        RoomAdapter adapter = new RoomAdapter(rooms, room -> {
            Intent intent = new Intent(MainRooms.this, RoomDetails.class); // when room pressed, screen changes to roomtemplate with below data sent over
            intent.putExtra("roomImage", room.getImageResId());
            intent.putExtra("roomName", room.getName());
            intent.putExtra("roomType", room.getType());
            intent.putExtra("roomCapacity", room.getCapacity());
            intent.putExtra("roomIncludes", room.getIncludes());
            intent.putExtra("roomDescription", room.getDescription());
            intent.putExtra("roomRequestCount", room.getRequestCount());
            startActivity(intent);
        });

        recyclerView.setAdapter(adapter); // binds adapter to recycler view so android can render the cards
    }
}