package com.example.bookingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.chip.Chip;

import java.util.Locale;

public class RoomTimesFragment extends Fragment {

    public RoomTimesFragment() {} // empty constructor required for fragment

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.roomtimes, container, false);

        Bundle args = getArguments(); // get args from previous fragment - roomdetails
        int roomId = (args != null) ? args.getInt("roomId", 1) : 1; // if args is null, set roomId to 1
        String selectedDate = (args != null) ? args.getString("selectedDate") : null; // if args is null, set selectedDate to null

        DatabaseHelper db = new DatabaseHelper(requireContext());
        RoomDataModel room = db.getRoomById(roomId);

        ImageView roomimageview = view.findViewById(R.id.imageView9);
        TextView date = view.findViewById(R.id.tvSelectedDate);
        TextView roomheader = view.findViewById(R.id.rdeHeaderTitle);

        if (room != null) {
            if (roomimageview != null) { roomimageview.setImageResource(room.getRoomImage()); } // roomimageview.setImageResource(roomimageview)
            if (roomheader != null) { roomheader.setText(room.getRoomName()); }
        }
        if (selectedDate != null && date != null) date.setText(selectedDate); // date chosen from calendar on previous page

        ImageButton backButton = view.findViewById(R.id.backbut);
        if (backButton != null) {
            backButton.setOnClickListener(v -> {
                getParentFragmentManager().popBackStack(); // go back to previous fragment if back button pressed
            });
        }

        populateChips(view);
        return view;
    }

    private void populateChips(View view) {
        ViewGroup container = view.findViewById(R.id.vacantSlots);
        if (container == null) return;

        // set limits for booking slot times
        int firstTime = 8; // 8:00 start time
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
