package com.example.bookingapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class RequestsPage extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.requestspage);

        NavigationHelper.setupBottomNav(this, R.id.requests);

        RecyclerView recyclerView = findViewById(R.id.reqrecyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        List<Room> roomRequests = RoomData.getRooms();

        RoomAdapter adapter = new RoomAdapter(roomRequests, true, room -> {
            Intent intent = new Intent(RequestsPage.this, RoomDetails.class); // when room pressed, screen changes to roomtemplate with below data sent over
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