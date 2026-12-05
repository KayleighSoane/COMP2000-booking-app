package com.example.bookingapp;

import static androidx.core.content.ContentProviderCompat.requireContext;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomsheet.BottomSheetDialog;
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

        populateChips(view, room, selectedDate, db);
        return view;
    }

    private void populateChips(View view, RoomDataModel room, String selectedDate, DatabaseHelper db) {
        ViewGroup container = view.findViewById(R.id.vacantSlots);
        if (container == null) return;

        // set limits for booking slot times
        int firstTime = 8; // 8:00 start time
        int lastTime = 18; // 18:00 end time

        for (int hour = firstTime; hour < lastTime; hour++) { // for each hour

                String timeslotText = String.format(Locale.getDefault(), "%02d:00 - %02d:00", hour, hour + 1);
                // locale changes the number format for different regions

                Chip chip = (Chip) getLayoutInflater().inflate(R.layout.templatetimeslot, container, false);
                // AttachToRoot is false so instead of immediately being displayed, gets attributes below first. Is attached through addView
                chip.setText(timeslotText); // put this iteration of timeslotText into this singular chip
                chip.setCheckable(true); // selectable

                chip.setOnClickListener(v -> {
                    if (room != null) {
                        showConfirmBookingBottomSheet(room, selectedDate, timeslotText, db);
                    }
                });

                container.addView(chip);
            }
        }

    private void showConfirmBookingBottomSheet(RoomDataModel room, String date, String time, DatabaseHelper db) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        View sheetview = getLayoutInflater().inflate(R.layout.booking_bottomsheet, null); // inflate the bottom sheet
        bottomSheetDialog.setContentView(sheetview);

        if (bottomSheetDialog.getWindow() != null) {
            bottomSheetDialog.getWindow().findViewById(com.google.android.material.R.id.design_bottom_sheet)
                    .setBackgroundResource(android.R.color.transparent); // sets background transparent instead of white
        }

        TextView sheetRoomName = sheetview.findViewById(R.id.sheetroomname);
        TextView sheetUserName = sheetview.findViewById(R.id.sheetusername);
        TextView sheetDate = sheetview.findViewById(R.id.sheetdate);
        TextView sheetTime = sheetview.findViewById(R.id.sheettime);
        TextView sheetReason = sheetview.findViewById(R.id.sheetreasoninput);
        Button btnConfirm = sheetview.findViewById(R.id.requestbutton);

        if (sheetRoomName != null) {
            sheetRoomName.setText(room.getRoomName());
        }
        if (sheetUserName != null) { sheetUserName.setText("Kayleigh Soane"); } // change to include user data when user API implemented
            if (sheetDate != null) { sheetDate.setText("Date: " + date); }
            if (sheetTime != null) { sheetTime.setText("Time: " + time); }

            if (btnConfirm != null) {
                btnConfirm.setOnClickListener(v -> {
                    String reason = (sheetReason != null && !sheetReason.getText().toString().trim().isEmpty())
                            ? sheetReason.getText().toString().trim() : "General Meeting";

                    BookingDataModel newBooking = new BookingDataModel(
                            room.getRoomId(),
                            room.getRoomName(),
                            room.getRoomImage(),
                            1,
                            "Kayleigh",
                            "Soane",
                            date,
                            time,
                            reason,
                            "Pending"
                    );

                    db.insertBooking(newBooking);

                    Toast.makeText(requireContext(), "Booking Request Submitted", Toast.LENGTH_SHORT).show();

                    bottomSheetDialog.dismiss();
                    getParentFragmentManager().popBackStack();
                });
            }

            bottomSheetDialog.show();
        }
    }

