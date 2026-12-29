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

            // hide requests page if user is not a manager
            if (!UserSession.getInstance().isManager()) {
                nav.getMenu().findItem(R.id.requests).setVisible(false);
            }

            nav.setOnItemSelectedListener(item -> {
                int id = item.getItemId();
                if (id == R.id.rooms) {
                    loadFragment(new MainRoomsFragment());
                    return true;
                } else if (id == R.id.bookings) {
                    loadFragment(new MyBookingsFragment());
                    return true;
                } else if (id == R.id.requests) {
                    loadFragment(new RequestRoomsFragment());
                    return true;
                } else if (id == R.id.profile) {
                    loadFragment(new ProfilePageFragment());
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

    public void replaceFragment(Fragment fragment) { // one method to replace fragments, so I don't have to rewrite it in every fragment
        // load all fragment in single fragment in phone layout
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit();
    }
}
