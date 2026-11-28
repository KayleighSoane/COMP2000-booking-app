package com.example.bookingapp;

import android.os.Bundle;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.CalendarView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class RoomDetailsFragment extends Fragment {

    public RoomDetailsFragment() {} // empty constructor required for fragment

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.roomdetails, container, false);

        Bundle args = getArguments(); // loads data from mainroomsfragment
        int roomimage = args.getInt("roomImage", R.drawable.room1);
        String roomname = args.getString("roomName");
        String roomcapacity = args.getString("roomCapacity");
        String roomincludes = args.getString("roomIncludes");

        // find views
        ImageView roomimageview = view.findViewById(R.id.imageView7);
        TextView roomheader = view.findViewById(R.id.rtHeaderTitle);
        TextView roomcapacitytext = view.findViewById(R.id.textView15);
        TextView roomincludestext = view.findViewById(R.id.textView16);

        // put variables into views
        if (roomimageview != null) { roomimageview.setImageResource(roomimage); }
        if (roomname != null) { roomheader.setText(roomname); }
        if (roomcapacity != null) { roomcapacitytext.setText(String.valueOf(roomcapacity)); }
        if (roomincludes != null) { roomincludestext.setText(roomincludes); }

        ImageButton backButton = view.findViewById(R.id.backbtn);
        if (backButton != null) {
            backButton.setOnClickListener(v -> {
                getParentFragmentManager().popBackStack(); // go back to previous fragment
            });
        }

        CalendarView calendarView = view.findViewById(R.id.calendarView);

        calendarView.setOnDateChangeListener ((view1, year, month, dayOfMonth) -> {
                Calendar cal = Calendar.getInstance();
                cal.set(year, month, dayOfMonth);

                SimpleDateFormat formatter = new SimpleDateFormat("EEE d MMMM", Locale.getDefault()); // output date as day, number, month
                String selectedDate = formatter.format(cal.getTime()); // get date from calendar

                Bundle timeArgs = new Bundle();
                timeArgs.putInt("roomImage", roomimage);
                timeArgs.putString("selectedDate", selectedDate);
                timeArgs.putString("roomName", roomname != null ? roomname : "Room 1"); // ? = if roomname is not null, use it, otherwise use "Room 1"

                BookingTimesFragment timesFragment = new BookingTimesFragment();
                timesFragment.setArguments(timeArgs); // pass data to bookingtimes fragment

                getParentFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, timesFragment)
                        .addToBackStack(null)
                        .commit();
        });

        return view;

    }
}
