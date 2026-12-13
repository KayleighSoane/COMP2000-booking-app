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

public class NotificationFragment extends Fragment {

    public NotificationFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.notifications, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.notifcardrecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        UserDataModel user = UserSession.getInstance().getCurrentUser();
        String userId = (user != null) ? user.get_id() : "1";

        DatabaseHelper db = new DatabaseHelper(requireContext());
        List<NotificationDataModel> notifications = db.getUserNotifications(userId);

        NotificationAdapter adapter = new NotificationAdapter(notifications);
        recyclerView.setAdapter(adapter);

        return view;
    }
}
