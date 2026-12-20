package com.example.bookingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainRoomsFragment extends Fragment {

    public MainRoomsFragment() {} // empty constructor required for fragment

    private RecyclerView recyclerView; // declare here so accessible in thread class
    private ProgressBar progressBar;


    @Nullable // fragment can be null
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.mainrooms, container, false);

        // recyclerview
        recyclerView = view.findViewById(R.id.bookingcardrecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext())); // requirecontext so it can use the fragment's context
        progressBar = view.findViewById(R.id.progressBar2);

        if (progressBar != null) progressBar.setVisibility(View.VISIBLE);

        FetchRooms fetchRooms = new FetchRooms();
        fetchRooms.start();

        return view;
    }

    private class FetchRooms extends Thread { // moved fetch rooms db query into separate thread to load in background
        @Override
        public void run() {
            DatabaseHelper db = new DatabaseHelper(requireContext());
            List<RoomDataModel> rooms = db.getAllRooms();

            if (getActivity() != null) {
                requireActivity().runOnUiThread(() -> {
                    if (progressBar != null) progressBar.setVisibility(View.GONE);
                    RoomAdapter adapter = new RoomAdapter(rooms, room -> openRoomDetails(room));
                    recyclerView.setAdapter(adapter);
                });
            }
        }
    }

    private void openRoomDetails(RoomDataModel room) { // assigns values to roomdetails fragment
            Bundle args = new Bundle();
            args.putInt("roomId", room.getRoomId()); // only pass room id to roomdetailspage, get rest from database

            RoomDetailsFragment detailsFragment = new RoomDetailsFragment(); // passes data to roomdetailsfragment
            detailsFragment.setArguments(args);

            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainer, detailsFragment)
                    .addToBackStack(null)
                    .commit();
    }

    // TODO: implement threading
    //       fetching rooms from database can be done on background thread
    //       show loading spinner while fetching
}