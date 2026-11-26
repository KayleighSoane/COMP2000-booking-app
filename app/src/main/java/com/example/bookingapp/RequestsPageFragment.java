package com.example.bookingapp;

import android.content.Intent;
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

public class RequestsPageFragment extends Fragment {

    public RequestsPageFragment() {} // empty constructor required for fragment

    @Nullable // fragment can be null
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.requestspage, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.reqrecyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2)); // cards scroll horizontally

        List<Room> roomRequests = RoomData.getRooms();
        RoomAdapter adapter = new RoomAdapter(roomRequests, true, this::requestRooms);

        recyclerView.setAdapter(adapter); // binds adapter to recycler view so android can render the cards
        return view;
    }

    private void requestRooms(Room room) {
            Bundle args = new Bundle();
            args.putInt("roomImage", room.getImageResId());
            args.putString("roomName", room.getName());
            args.putString("roomType", room.getType());
            args.putString("roomCapacity", room.getCapacity());
            args.putString("roomIncludes", room.getIncludes());
            args.putString("roomDescription", room.getDescription());
            args.putInt("roomRequestCount", room.getRequestCount());

//            RoomDetailsFragment detailsFragment = new RoomDetailsFragment();
//            detailsFragment.setArguments(args);
//
//            getParentFragmentManager().beginTransaction()
//                    .replace(R.id.fragmentContainer, detailsFragment)
//                    .addToBackStack(null)
//                    .commit();
//
    }
}