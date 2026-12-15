package com.example.bookingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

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

        if (viewNotifications != null) {
            viewNotifications.setOnClickListener(v -> {
                getParentFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new NotificationFragment())
                        .addToBackStack(null)
                        .commit();
            });
        }

        editProfile.setOnClickListener(v -> {
            // TODO: implement edit profile
            // leave for now - not sure if it is necessary for coursework
            // open new fragment with edit profile
            // edit profile needs to call API to get user data
            // needs to format as JSON and call API to update user data
            // include threads for fetching and updating user data
        });

        logout.setOnClickListener(v -> {
            // show confirmation dialog
            new MaterialAlertDialogBuilder(requireContext()) // alert popup in java, not xml. has built-in methods for animation, styling and accessibility
                    .setTitle("Log out")
                    .setMessage("Are you sure you want to log out?\nYou will be redirected to the login page.")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        UserSession.getInstance().logout();
                        Intent intent = new Intent(requireContext(), LoginPage.class); // login page is an activity, not a fragment
                        startActivity(intent);
                        requireActivity().finish(); // closes MainActivity (hosting the fragment) completely
                        })
                    .setNegativeButton("No", (dialog, which) -> {
                        dialog.dismiss();
                    })
                    .show();
        });


        return view;
    }

}
