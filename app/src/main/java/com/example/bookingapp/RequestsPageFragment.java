package com.example.bookingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class RequestsPageFragment extends Fragment {

    public RequestsPageFragment() {} // empty constructor required for fragment

    @Nullable // fragment can be null
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.requestspage, container, false);

        Bundle args = getArguments(); // get room name from pressed room card in requestroomsfragment
        int roomId = (args != null) ? args.getInt("roomId", 1) : 1; // get room id from pressed room card in requestroomsfragment

        DatabaseHelper db = new DatabaseHelper(requireContext());
        RoomDataModel room = db.getRoomById(roomId);

        TextView tvRoomHeader = view.findViewById(R.id.tvSelectedRoom);
        if (tvRoomHeader != null) { tvRoomHeader.setText(room.getRoomName()); } // set room name to header

        RecyclerView recyclerView = view.findViewById(R.id.reqrecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext())); // requirecontext so it can use the fragment's context

        ImageButton backButton = view.findViewById(R.id.backbtn2);
        if (backButton != null) {
            backButton.setOnClickListener(v -> {
                getParentFragmentManager().popBackStack(); // go back to previous fragment if back button pressed
            });
        }

        refreshRequests(recyclerView, db, roomId);

        return view;
    }

    private void refreshRequests(RecyclerView recyclerView, DatabaseHelper db, int roomId) {
        List<BookingDataModel> requests = db.getRequestsForRoom(roomId);
        RequestAdapter adapter = new RequestAdapter(requests, new RequestAdapter.OnRequestActionListener() {
        final SimpleDateFormat df = new SimpleDateFormat("d MMM HH:mm", Locale.getDefault());
        final String timestamp = df.format(new Date()); // get current date and time for notification

            @Override
            public void onAccept(BookingDataModel booking) {
                db.updateBookingStatus(booking.getBookingId(), "Approved", null);
                db.insertNotification(
                        booking.getUserId(),
                        "Booking approved",
                        "Your booking for " + booking.getRoomName() + " on " + booking.getBookingDate() + " at " + booking.getBookingTime() + " has been approved",
                        timestamp

                );
                Toast.makeText(requireContext(), "Request approved", Toast.LENGTH_SHORT).show();
                refreshRequests(recyclerView, db, roomId);
            }

            @Override
            public void onReject(BookingDataModel booking) {
                db.updateBookingStatus(booking.getBookingId(), "Rejected", null);
                db.insertNotification(
                        booking.getUserId(),
                        "Booking Rejected",
                        "Your booking for " + booking.getRoomName() + " on " + booking.getBookingDate() + " at " + booking.getBookingTime() + " has been rejected",
                        timestamp
                );

                Toast.makeText(requireContext(), "Request rejected ", Toast.LENGTH_SHORT).show();
                refreshRequests(recyclerView, db, roomId);
            }
        });

        recyclerView.setAdapter(adapter);
    }

    // TODO: add notifications for managers for new requests + red notif badge when new requests
    // TODO: if a room has one or more requests, make it bold / highlighted so it is easy to see
    // TODO: show red notification badge on nav bar and also on notification button to show new notifications
// Added user profile page + notification page. Updated database version to build norifications table
//
//Notifications for employees when managers approve / reject bookings works
}