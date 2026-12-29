package com.example.bookingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RequestRoomsFragment extends Fragment {

    public RequestRoomsFragment() {} // empty constructor required for fragment

    private RecyclerView recyclerView;
    private ProgressBar progressBar;

    @Nullable // fragment can be null
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.requestrooms, container, false);

        recyclerView = view.findViewById(R.id.reqrecyclerView);

        boolean isTablet = getResources().getConfiguration().smallestScreenWidthDp >= 600;
        int columns = isTablet ? 3 : 2; // if tablet layout, 3 columns, else 2 columns
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), columns)); // sets 2 columns
        progressBar = view.findViewById(R.id.progressBar4);

        if (progressBar != null) progressBar.setVisibility(View.VISIBLE);

        FetchRequests fetchRequests = new FetchRequests();
        fetchRequests.start();

        return view;
    }

    private class FetchRequests extends Thread {
        @Override
        public void run() {
            DatabaseHelper db = new DatabaseHelper(requireContext());
            List<RoomDataModel> roomRequests = db.getAllRooms();

            if (getActivity() != null) {
                requireActivity().runOnUiThread(() -> {
                    if (progressBar != null) progressBar.setVisibility(View.GONE);
                    RoomAdapter adapter = new RoomAdapter(roomRequests, true, room -> {
                        requestRooms(room);
                    });
                    recyclerView.setAdapter(adapter);
                });
                }
        }
    }

    private void requestRooms(RoomDataModel room) {
            Bundle args = new Bundle();
            args.putInt("roomId", room.getRoomId()); // only pass room id to requests page, get rest from database

            RequestsPageFragment detailsFragment = new RequestsPageFragment();
            detailsFragment.setArguments(args); // send data to requestspagefragment / go to requestspage fragment

            ((MainActivity) requireActivity()).replaceFragment(detailsFragment);

    }
}