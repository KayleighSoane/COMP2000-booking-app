package com.example.bookingapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState == null) {
            loadFragment(new MainRoomsFragment());
        }

        NavigationBarView nav = findViewById(R.id.bottomNavigationView);

        if (nav!= null) {
            nav.setOnItemSelectedListener(item -> {
                int id = item.getItemId();
                if (id == R.id.rooms) {
                    loadFragment(new MainRoomsFragment());
                    return true;
                } else if (id == R.id.bookings) {
                    loadFragment(new MyBookingsFragment());
                    return true;
                } else if (id == R.id.requests) {
                    loadFragment(new RequestsPageFragment());
                    return true;
                }
                return false;
            });
        }
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}
