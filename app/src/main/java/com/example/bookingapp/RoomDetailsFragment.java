package com.example.bookingapp;

import android.os.Bundle;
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

        Bundle args = getArguments(); // loads id from mainroomsfragment
        int roomId = (args != null) ? args.getInt("roomId", 1) : 1; // get roomid from mainroomsfragment

        DatabaseHelper db = new DatabaseHelper(requireContext());
        RoomDataModel room = db.getRoomById(roomId);

        // find views
        ImageView roomimage = view.findViewById(R.id.imageView7);
        TextView roomheader = view.findViewById(R.id.rtHeaderTitle);
        TextView roomcapacity = view.findViewById(R.id.textView15);
        TextView roomincludes = view.findViewById(R.id.textView16);

        // put variables into views
        if (room != null) {
            if (roomimage != null) { roomimage.setImageResource(room.getRoomImage()); }
            if (roomheader != null) { roomheader.setText(room.getRoomName()); }
            if (roomcapacity != null) { roomcapacity.setText(String.valueOf(room.getRoomCapacity())); }
            if (roomincludes != null) { roomincludes.setText(room.getRoomIncludes()); }
        }

        ImageButton backButton = view.findViewById(R.id.roomdetback);
        if (backButton != null) {
            backButton.setOnClickListener(v -> {
                getParentFragmentManager().popBackStack(); // go back to previous fragment
            });
        }

        CalendarView calendarView = view.findViewById(R.id.calendarView);
        if (calendarView != null) {
            calendarView.setMinDate(System.currentTimeMillis() - 1000); // prevent users from being able to book past dates. Greyed out and disabled.

            calendarView.setOnDateChangeListener((view1, year, month, dayOfMonth) -> {
                Calendar cal = Calendar.getInstance();
                cal.set(year, month, dayOfMonth);

                SimpleDateFormat formatter = new SimpleDateFormat("EEE d MMMM", Locale.getDefault()); // output date as day, number, month
                String selectedDate = formatter.format(cal.getTime()); // get date from calendar

                Bundle timeArgs = new Bundle();
                timeArgs.putInt("roomId", roomId); // pass roomid to bookingtimes fragment
                timeArgs.putString("selectedDate", selectedDate);

                RoomTimesFragment timesFragment = new RoomTimesFragment();
                timesFragment.setArguments(timeArgs); // pass calendar data to bookingtimes fragment

                ((MainActivity) requireActivity()).replaceFragment(timesFragment); // replace fragment with bookingtimes fragment
            });
        }

        return view;

    }
}
