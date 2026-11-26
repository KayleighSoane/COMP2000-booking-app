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

public class MyBookingsFragment extends Fragment {

    public MyBookingsFragment() {} // empty constructor required for fragment

    @Nullable // fragment can be null
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.mybookings, container, false);

        // Set up RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.mybookingsrecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext())); // cards scroll vertically

        return view;
    }
}
