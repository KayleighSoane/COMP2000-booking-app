package com.example.bookingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.card.MaterialCardView;

public class ProfilePageFragment extends Fragment {

    public ProfilePageFragment() {} // empty constructor required for fragment

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.profilepage, container, false);

        // display user's username
        UserDataModel activeUser = UserSession.getInstance().getCurrentUser();
        TextView username = view.findViewById(R.id.username);
        if (username != null && activeUser != null) {
            username.setText(activeUser.getFirstname() + " " + activeUser.getLastname());
        } else if (username != null) {
            username.setText("Guest"); // default fallback for testing
        }

        // identify cards and set listeners
        View viewNotifications = view.findViewById(R.id.viewnotifications);
        View editProfile = view.findViewById(R.id.editprofile);
        View logout = view.findViewById(R.id.logout);
// TODO: Profile page and notification system
        if (viewNotifications != null) {
            viewNotifications.setOnClickListener(v -> {
                getParentFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new NotificationFragment())
                        .addToBackStack(null)
                        .commit();
            });
        }

        editProfile.setOnClickListener(v -> {
            // Edit profile
        });

        logout.setOnClickListener(v -> {
            // Log out
        });


        return view;
    }

}
