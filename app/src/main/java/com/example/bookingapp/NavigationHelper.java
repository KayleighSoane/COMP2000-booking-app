package com.example.bookingapp;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.navigation.NavigationBarView;

public class NavigationHelper {

    public static void setupBottomNav(AppCompatActivity activity, int currentTabId) {
        NavigationBarView nav = activity.findViewById(R.id.bottomNavigationView);

        // Highlight current tab icon
        nav.setSelectedItemId(currentTabId);

    }
}