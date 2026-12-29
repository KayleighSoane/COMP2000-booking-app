package com.example.bookingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MyBookingsFragment extends Fragment {

    public MyBookingsFragment() {} // empty constructor required for fragment

    private RecyclerView recyclerView;
    private TextView empty;
    private ProgressBar progressBar;
    private List<BookingDataModel> fullBookingsList = new ArrayList<>();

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

        ImageButton btnFilter = view.findViewById(R.id.imageButton2);
        TextView txtFilter = view.findViewById(R.id.textView10);

        if (btnFilter != null) {
            btnFilter.setOnClickListener(v -> {
                PopupMenu popup = new PopupMenu(requireContext(), btnFilter); // built-in popup anchors to filter icon
                popup.getMenu().add("All");
                popup.getMenu().add("Approved");
                popup.getMenu().add("Rejected");
                popup.getMenu().add("Pending");
                popup.getMenu().add("Cancelled");
                popup.getMenu().add("Expired");
                popup.show();

                popup.setOnMenuItemClickListener(item -> {
                    String selectedOption = item.getTitle().toString();
                    txtFilter.setText(selectedOption);

                    applyFilter(selectedOption);
                    return true;
                });

                popup.show();
            });

        }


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

                    fullBookingsList = myBookings; // save full list for filtering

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
        
        ((MainActivity) requireActivity()).replaceFragment(detailsFragment); // replace fragment with bookingdetails fragment
    }

    // filter bookings by status
    // doesn't query database so is faster and doesn't block threads
    private void applyFilter(String selectedFilter) {
        if ("All".equalsIgnoreCase(selectedFilter)) { // if set to all, dont filter
            recyclerView.setAdapter(new BookingAdapter(fullBookingsList, booking -> openBookingDetails(booking)));

        } else { // else filter by status
            List<BookingDataModel> filteredList = new ArrayList<>(); // creates new list
            for (BookingDataModel booking : fullBookingsList) {
                if (booking.getBookingStatus().equalsIgnoreCase(selectedFilter)) { // adds bookings whose status matches the filter to the new list
                    filteredList.add(booking);
                }
            }
            recyclerView.setAdapter(new BookingAdapter(filteredList, booking -> openBookingDetails(booking)));
        }
    }
}
