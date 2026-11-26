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

            // Set up RecyclerView
            RecyclerView recyclerView = view.findViewById(R.id.bookingcardrecycler);
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext())); // cards scroll vertically

            // Load rooms and set up adapter
            List<Room> rooms = RoomData.getRooms();
            RoomAdapter adapter = new RoomAdapter(rooms, room -> {
                openRoomDetails(room);
            });

            recyclerView.setAdapter(adapter);
            return view;
    }

    private void openRoomDetails(Room room) {
            Bundle args = new Bundle();
            args.putInt("roomImage", room.getImageResId());
            args.putString("roomName", room.getName());
            args.putString("roomType", room.getType());
            args.putString("roomCapacity", room.getCapacity());
            args.putString("roomIncludes", room.getIncludes());
            args.putString("roomDescription", room.getDescription());

//            RoomDetailsFragment detailsFragment = new RoomDetailsFragment();
//            detailsFragment.setArguments(args);
//
//            getParentFragmentManager().beginTransaction()
//                    .replace(R.id.fragmentContainer, detailsFragment)
//                    .addToBackStack(null)
//                    .commit();
    }
}