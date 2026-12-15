package com.example.bookingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainRoomsFragment extends Fragment {

    public MainRoomsFragment() {} // empty constructor required for fragment

    @Nullable // fragment can be null
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
            View view = inflater.inflate(R.layout.mainrooms, container, false);

            // recyclerview
            RecyclerView recyclerView = view.findViewById(R.id.bookingcardrecycler);
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext())); // requirecontext so it can use the fragment's context

            // query database for rooms
            DatabaseHelper db = new DatabaseHelper(requireContext());
            List<RoomDataModel> rooms = db.getAllRooms();

            RoomAdapter adapter = new RoomAdapter(rooms, room -> {
                openRoomDetails(room);
            });

            recyclerView.setAdapter(adapter);
            return view;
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