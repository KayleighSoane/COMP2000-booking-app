package com.example.bookingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomsheet.BottomSheetDialog;

public class BookingDetailsFragment extends Fragment {

    public BookingDetailsFragment() {} // empty constructor required for fragment

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.bookingdetails, container, false);

        Bundle args = getArguments();
        int roomimage = args.getInt("roomImage", R.drawable.room1);
        String roomname = args.getString("roomName");
        String roomdate = args.getString("roomDate");
        String roomtime = args.getString("roomTime");
        String roomstatus = args.getString("roomStatus");

        ImageView roomimageview = view.findViewById(R.id.imageView8);
        TextView roomnametext = view.findViewById(R.id.textView21);
        TextView roomdatetext = view.findViewById(R.id.textView22);
        TextView roomtimetext = view.findViewById(R.id.textView23);
        TextView roomstatustext = view.findViewById(R.id.textView25);

        if (roomimageview != null) { roomimageview.setImageResource(roomimage); }
        if (roomname != null) { roomnametext.setText(roomname); }
        if (roomdate != null) { roomdatetext.setText(roomdate); }
        if (roomtime != null) { roomtimetext.setText(roomtime); }
        if (roomstatus != null) { roomstatustext.setText(roomstatus); }

        ImageButton backButton = view.findViewById(R.id.backbut2);
        if (backButton != null) {
            backButton.setOnClickListener(v -> {
                getParentFragmentManager().popBackStack();
            });
        }

        return view;

    }

    private void showCancelBottomSheet(String roomName, String date, String time) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        View sheetview = getLayoutInflater().inflate(R.layout.cancel_bottomsheet, null); // inflate the bottom sheet
        bottomSheetDialog.setContentView(sheetview);

        if (bottomSheetDialog.getWindow() != null) {
            bottomSheetDialog.getWindow().findViewById(com.google.android.material.R.id.design_bottom_sheet)
                    .setBackgroundResource(android.R.color.transparent); // ets background transparent instead of white
        }

        TextView cancelroom = sheetview.findViewById(R.id.cancelroomname);
        TextView canceldate = sheetview.findViewById(R.id.canceldate);
        TextView canceltime = sheetview.findViewById(R.id.canceltime);
        Button cancelbutton = sheetview.findViewById(R.id.cancelbutton);

        if (cancelroom != null) { cancelroom.setText(roomName); }
        if (canceldate != null) { canceldate.setText(date); }
        if (canceltime != null) { canceltime.setText(time); }

        if(cancelbutton != null) {
            cancelbutton.setOnClickListener(v -> {
                bottomSheetDialog.dismiss();
                getParentFragmentManager().popBackStack(); // dismiss the bottom sheet and go back to previous fragment
            });

        }

        bottomSheetDialog.show();
    }
}
