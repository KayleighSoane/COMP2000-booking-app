package com.example.bookingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RequestRoomsFragment extends Fragment {

    public RequestRoomsFragment() {} // empty constructor required for fragment

    @Nullable // fragment can be null
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.requestrooms, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.reqrecyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2)); // sets 2 columns

        DatabaseHelper db = new DatabaseHelper(requireContext());
        List<RoomDataModel> roomRequests = db.getAllRooms();

        RoomAdapter adapter = new RoomAdapter(roomRequests, true, room -> {
            requestRooms(room);
        });

        recyclerView.setAdapter(adapter); // binds adapter to recycler view so android can render the cards
        return view;
    }

    private void requestRooms(RoomDataModel room) {
            Bundle args = new Bundle();
            args.putInt("roomId", room.getRoomId()); // only pass room id to requests page, get rest from database

            RequestsPageFragment detailsFragment = new RequestsPageFragment();
            detailsFragment.setArguments(args); // send data to requestspagefragment / go to requestspage fragment

            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainer, detailsFragment)
                    .addToBackStack(null)
                    .commit();

    }
}