package com.example.bookingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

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
        boolean isManager = UserSession.getInstance().isManager();

        DatabaseHelper db = new DatabaseHelper(requireContext());
        List<NotificationDataModel> notifications = db.getUserNotifications(userId, isManager);

        TextView empty = view.findViewById(R.id.notificationmessage);
        if (notifications.isEmpty()) {
            empty.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            empty.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }

        ImageButton backButton = view.findViewById(R.id.notifback);
        if (backButton != null) {
            backButton.setOnClickListener(v -> {
                getParentFragmentManager().popBackStack(); // go back to previous fragment if back button pressed
            });
        }

        NotificationAdapter adapter = new NotificationAdapter(notifications);
        recyclerView.setAdapter(adapter);

        return view;
    }
}
