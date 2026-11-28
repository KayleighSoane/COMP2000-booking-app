package com.example.bookingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class RequestsPageFragment extends Fragment {

    public RequestsPageFragment() {} // empty constructor required for fragment

    @Nullable // fragment can be null
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.requestspage, container, false);

        Bundle args = getArguments(); // get room name from pressed room card in requestroomsfragment
        String selectedRoomName = args.getString("roomName");

        TextView tvRoomHeader = view.findViewById(R.id.tvSelectedRoom);
        if (tvRoomHeader != null) {
            tvRoomHeader.setText(selectedRoomName);
        }

        RecyclerView recyclerView = view.findViewById(R.id.reqrecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext())); // requirecontext so it can use the fragment's context

        List<Request> requests = getRequests(selectedRoomName);
        RequestAdapter adapter = new RequestAdapter(requests, new RequestAdapter.OnRequestActionListener() {
            @Override
            public void onAccept(Request request) {
                Toast.makeText(requireContext(), "Request accepted: " + request.getName(), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onReject(Request request) {
                Toast.makeText(requireContext(), "Request rejected: " + request.getName(), Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setAdapter(adapter); // binds adapter to recycler view so android can render the cards
        return view;
    }

    private List<Request> getRequests (String roomName){ // temporary request data for testing
        List<Request> list = new ArrayList<>();
        list.add(new Request("Tue 3 November", "Kayleigh Soane", roomName, "08:00 - 08:45"));
        list.add(new Request("Tue 3 November", "John Smith", roomName, "08:45 - 09:30"));
        return list;
    }

}