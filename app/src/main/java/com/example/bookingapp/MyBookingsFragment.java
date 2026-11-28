package com.example.bookingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MyBookingsFragment extends Fragment {

    public MyBookingsFragment() {} // empty constructor required for fragment

    @Nullable // fragment can be null
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.mybookings, container, false);

        // Set up RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.mybookingsrecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        List<Booking> myBookings = getMyBookings(); // get temporary booking data from below
        BookingAdapter adapter = new BookingAdapter(myBookings, booking -> { // See BookingAdapter. Gets data and passes it to openBookingDetails
            openBookingDetails(booking.getRoomName(), booking.getDate(), booking.getTime(), booking.getStatus(), R.drawable.room1);
        }); // openBookingDetails is below

        recyclerView.setAdapter(adapter);
        return view;
    }

    private List<Booking> getMyBookings() { // temporary booking data for testing
        List<Booking> list = new ArrayList<>();
        list.add(new Booking("Room 1", "Tue 3 November", "08:00 - 08:45", "Accepted"));
        list.add(new Booking("Room 2", "Tue 3 November", "08:45 - 09:30", "Accepted"));
        return list;
    }


    // passes values from roomdata to bookingdetailsfragment
    private void openBookingDetails(String roomName, String date, String time, String status, int imageResId) {
        Bundle args = new Bundle();
        args.putString("roomName", roomName);
        args.putString("date", date);
        args.putString("time", time);
        args.putString("username", "Kayleigh Soane");
        args.putString("status", status);
        args.putInt("imageResId", imageResId); // string

        BookingDetailsFragment detailsFragment = new BookingDetailsFragment();
        detailsFragment.setArguments(args); // pass data to bookingdetails fragment

        getParentFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, detailsFragment)
                .addToBackStack(null) // allows user to go back to previous fragment
                .commit();
    }
}
