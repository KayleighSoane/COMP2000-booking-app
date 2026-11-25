package com.example.bookingapp;

import android.os.Bundle;
import android.content.Intent;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.chip.Chip;

import java.util.Locale;

public class BookingTimesEmployee extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bookingtimes_employee);

        NavigationHelper.setupBottomNav(this, R.id.rooms);

        Intent previntent = getIntent();
        int roomimage = previntent.getIntExtra("roomImage", R.drawable.room1);
        String selectedDate = previntent.getStringExtra("selectedDate");
        String roomName = previntent.getStringExtra("roomName");

        ImageView roomimageview = findViewById(R.id.imageView9);
        TextView date = findViewById(R.id.tvSelectedDate);
        TextView header = findViewById(R.id.rdeHeaderTitle);

        if (roomimageview != null) { roomimageview.setImageResource(roomimage); } // roomimageview.setImageResource(roomimageview)
        if (selectedDate != null) { date.setText(selectedDate); }
        if (roomName != null) { header.setText(roomName); }

        ImageButton backButton = findViewById(R.id.backbut);
        backButton.setOnClickListener(v -> {
            finish();
        });

        populateChips();

    }

    private void populateChips() {
        ViewGroup container = findViewById(R.id.vacantSlots);
        if (container == null) return;

        // set limits for booking slot times
        int firstTime = 8; // = 8:00 start time
        int lastTime = 18; // 18:00 end time

        for (int hour = firstTime; hour < lastTime; hour++) { // for each hour
            for (int min = 0; min < 60; min += 30) { // for each 30 mins
                int nextMin = (min + 30) % 60; // %60: once min equals 60, goes back to zero, else remains 30
                int nextHour = (min + 30 == 60) ? hour + 1 : hour; // if next min is 60, add 1 hour

                String timeslotText = String.format(Locale.getDefault(), "%02d:%02d - %02d:%02d", hour, min, nextHour, nextMin);
                // locale changes the number format for different regions

                Chip chip = (Chip) getLayoutInflater().inflate(R.layout.templatetimeslot, container, false);
                // AttachToRoot is false so instead of immediately being displayed, gets attributes below first. Is attached through addView
                chip.setText(timeslotText); // put this iteration of timeslotText into this singular chip
                chip.setCheckable(true); // selectable

                container.addView(chip);
            }
        }
    }
}
