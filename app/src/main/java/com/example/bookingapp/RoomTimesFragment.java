package com.example.bookingapp;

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

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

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
        if (container == null || room == null) return;

        String validDate = (selectedDate != null) ? selectedDate : ""; // if selectedDate is null, set it to empty string
        Map<String, Integer> bookedSlots = db.getBookedTimeSlots(room.getRoomId(), validDate);
        boolean isManager = UserSession.getInstance().isManager();

        // set limits for booking slot times
        int firstTime = 8; // 8:00 start time
        int lastTime = 18; // 18:00 end time

        for (int hour = firstTime; hour < lastTime; hour++) { // for each hour

                String timeslotText = String.format(Locale.getDefault(), "%02d:00 - %02d:00", hour, hour + 1);
                // locale changes the number format for different regions

                Chip chip = (Chip) getLayoutInflater().inflate(R.layout.templatetimeslot, container, false);
                // AttachToRoot is false so instead of immediately being displayed, gets attributes below first. Is attached through addView

            if (bookedSlots.containsKey(timeslotText)) {
                int bookingId = bookedSlots.get(timeslotText);
                chip.setText(timeslotText + " (Booked)");

                if (isManager) {
                    chip.setTag(bookingId);
                    chip.setAlpha(0.8f);

                    // get data and open bookingdetails fragment
                    chip.setOnClickListener(v -> {
                        int id = (int) v.getTag(); // get specific booking id from chip's tag
                        Bundle args = new Bundle();
                        args.putInt("bookingId", id);
                        args.putBoolean("fromChip", true);

                        BookingDetailsFragment detailsFragment = new BookingDetailsFragment();
                        detailsFragment.setArguments(args);

                        getParentFragmentManager().beginTransaction()
                                .replace(R.id.fragmentContainer, detailsFragment)
                                .addToBackStack(null)
                                .commit();
                    });

                } else {
                    chip.setEnabled(false); // not selectable
                    chip.setAlpha(0.3f);
                }
            } else {
                chip.setText(timeslotText);
                chip.setEnabled(true); // selectable
                chip.setOnClickListener(v -> showConfirmBookingBottomSheet(room, selectedDate, timeslotText, db));
            }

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
        Button btnManagerConfirm = sheetview.findViewById(R.id.managercreatebooking);

        if (sheetRoomName != null) { sheetRoomName.setText(room.getRoomName()); }

        UserDataModel activeUser = UserSession.getInstance().getCurrentUser();
        String firstname = (activeUser != null ) ? activeUser.getFirstname() : "John"; // need to include null fallbacks so it doesn't crash before a user logs in
        String lastname = (activeUser != null) ? activeUser.getLastname() : "Doe";
        String _id = (activeUser != null) ? activeUser.get_id() : "1"; // no other crested user should have id 1 so it won't collide with API users
        Boolean isManager = UserSession.getInstance().isManager();

        if (sheetUserName != null) sheetUserName.setText(firstname + " " + lastname);
        if (sheetDate != null) sheetDate.setText("Date: " + date);
        if (sheetTime != null) sheetTime.setText("Time: " + time);

        if (isManager) { // if user is manager, show manager button instead of request button
            if (btnManagerConfirm != null) btnManagerConfirm.setVisibility(View.VISIBLE);
            if (btnConfirm != null) btnConfirm.setVisibility(View.GONE);
        } else {
            if (btnConfirm != null) btnConfirm.setVisibility(View.VISIBLE);
            if (btnManagerConfirm != null) btnManagerConfirm.setVisibility(View.GONE);
        }

        if (btnConfirm != null) {
            btnConfirm.setOnClickListener(v -> {
                saveBookingToDatabase(room, date, time, "Pending", "Booking request submitted",
                        sheetReason, _id, firstname, lastname, db, bottomSheetDialog);
            });
        }

        if (btnManagerConfirm != null) {
            btnManagerConfirm.setOnClickListener(v -> { // add to database as approved if press manager button. won't go through requests page
                saveBookingToDatabase(room, date, time, "Approved", "Booking created successfully",
                        sheetReason, _id, firstname, lastname, db, bottomSheetDialog);
            });
        }

        bottomSheetDialog.show();

    }

    private void saveBookingToDatabase(RoomDataModel room, String date, String time, String status, String message,
                                       TextView sheetReason, String _id, String firstname, String lastname,
                                       DatabaseHelper db, BottomSheetDialog dialog) {
        String reason = (sheetReason != null && sheetReason.getText() != null && !sheetReason.getText().toString().trim().isEmpty())
                ? sheetReason.getText().toString().trim() : "No reason provided";

        BookingDataModel newBooking = new BookingDataModel(
                room.getRoomId(),
                room.getRoomName(),
                room.getRoomImage(),
                _id,
                firstname,
                lastname,
                date,
                time,
                reason,
                status // will say approved for managers, pending for employees
        );

        db.insertBooking(newBooking);
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();

        dialog.dismiss();
        getParentFragmentManager().popBackStack();
    }
}

