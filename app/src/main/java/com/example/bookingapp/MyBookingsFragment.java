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

        UserDataModel activeUser = UserSession.getInstance().getCurrentUser();
        int userId = (activeUser != null) ? activeUser.getUserId() : 1; // null fallback to prevent crashing before user logs in

        DatabaseHelper db = new DatabaseHelper(requireContext());
        List<BookingDataModel> myBookings = db.getUserBookings(userId);

        BookingAdapter adapter = new BookingAdapter(myBookings, booking -> { // See BookingAdapter. Gets data and passes it to openBookingDetails
            openBookingDetails(booking);
        });

        recyclerView.setAdapter(adapter);
        return view;
    }

    // passes values from roomdata to bookingdetailsfragment
    private void openBookingDetails(BookingDataModel booking) {
        Bundle args = new Bundle();
        args.putInt("bookingId", booking.getBookingId()); // pass bookingid to bookingdetails fragment

        BookingDetailsFragment detailsFragment = new BookingDetailsFragment();
        detailsFragment.setArguments(args); // pass data to bookingdetails fragment

        getParentFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, detailsFragment)
                .addToBackStack(null) // allows user to go back to previous fragment
                .commit();
    }
}
