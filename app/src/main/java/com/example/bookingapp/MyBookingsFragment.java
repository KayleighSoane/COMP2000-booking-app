package com.example.bookingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MyBookingsFragment extends Fragment {

    public MyBookingsFragment() {} // empty constructor required for fragment

    private RecyclerView recyclerView;
    private TextView empty;
    private ProgressBar progressBar;

    @Nullable // fragment can be null
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.mybookings, container, false);

        // Set up RecyclerView
        recyclerView = view.findViewById(R.id.mybookingsrecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        empty = view.findViewById(R.id.notificationmessage2);
        progressBar = view.findViewById(R.id.progressBar3);

        UserDataModel activeUser = UserSession.getInstance().getCurrentUser(); // get current user id
        String _id = (activeUser != null) ? activeUser.get_id() : "1"; // null fallback to prevent crashing before user logs in

        if (progressBar != null) progressBar.setVisibility(View.VISIBLE);

        FetchBookings fetchBookings = new FetchBookings(_id);
        fetchBookings.start();


        return view;
    }

    private class FetchBookings extends Thread {
        private final String _id; // get id from oncreate

        public FetchBookings(String _id) { // constructor to pass user id
            this._id = _id;
        }

        @Override
        public void run() {
            DatabaseHelper db = new DatabaseHelper(requireContext());
            List<BookingDataModel> myBookings = db.getUserBookings(_id);

            if (getActivity() != null) {
                requireActivity().runOnUiThread(() -> {
                    if (progressBar != null) progressBar.setVisibility(View.GONE);

                    if (myBookings.isEmpty()) {
                        empty.setVisibility(View.VISIBLE);
                        recyclerView.setVisibility(View.GONE);
                    } else {
                        empty.setVisibility(View.GONE);
                        recyclerView.setVisibility(View.VISIBLE);
                    }

                    BookingAdapter adapter = new BookingAdapter(myBookings, booking -> openBookingDetails(booking));
                    recyclerView.setAdapter(adapter);
                });
            }
        }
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
