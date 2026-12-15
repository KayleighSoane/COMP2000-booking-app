package com.example.bookingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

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

        Bundle args = getArguments(); // get data from previous fragment - mybookingsfragment
        int bookingId = (args != null) ? args.getInt("bookingId", 1) : 1; // get roomid from mybookingsfragment

        DatabaseHelper db = new DatabaseHelper(requireContext());
        BookingDataModel booking = db.getBookingById(bookingId);

        ImageView roomimageview = view.findViewById(R.id.imageView8);
        TextView bookingname = view.findViewById(R.id.roomheader);
        TextView bookingdate = view.findViewById(R.id.dateinput);
        TextView bookingtime = view.findViewById(R.id.timeinput);
        TextView bookinguser = view.findViewById(R.id.userinput);
        TextView bookingreason = view.findViewById(R.id.reasoninput);
        TextView bookingstatus = view.findViewById(R.id.statusinput);

        TextView bookingheader = view.findViewById(R.id.vbHeaderTitle);
        boolean fromChip = (args != null) && args.getBoolean("fromChip", false);
        if (bookingheader != null) {
            if (fromChip) {
                bookingheader.setText(booking.getRoomName());
            } else {
                bookingheader.setText("My Bookings");
            };
        }

        if (booking != null) {
            if (roomimageview != null) { roomimageview.setImageResource(booking.getRoomImage()); }
            if (bookingname != null) { bookingname.setText(booking.getRoomName()); }
            if (bookingdate != null) { bookingdate.setText(booking.getBookingDate()); }
            if (bookingtime != null) { bookingtime.setText(booking.getBookingTime()); }
            if (bookinguser != null) { bookinguser.setText(booking.getUserFirstName() + " " + booking.getUserLastName()); }
            if (bookingreason != null) { bookingreason.setText(booking.getBookingReason()); }
            if (bookingstatus != null) { bookingstatus.setText(booking.getBookingStatus()); }
        }

        ImageButton backButton = view.findViewById(R.id.bookdetback);
        if (backButton != null) {
            backButton.setOnClickListener(v -> {
                getParentFragmentManager().popBackStack(); // go back to previous fragment if back button pressed
            });
        }

        Button btnCancelBooking = view.findViewById(R.id.cancelbookbut);
        if (btnCancelBooking != null) {
            btnCancelBooking.setOnClickListener(v -> {
                showCancelBottomSheet(booking, db);
            });
        }

        return view;
    }

    private void showCancelBottomSheet(BookingDataModel booking, DatabaseHelper db) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        View sheetview = getLayoutInflater().inflate(R.layout.cancel_bottomsheet, null); // inflate the bottom sheet
        bottomSheetDialog.setContentView(sheetview);

        if (bottomSheetDialog.getWindow() != null) {
            bottomSheetDialog.getWindow().findViewById(com.google.android.material.R.id.design_bottom_sheet)
                    .setBackgroundResource(android.R.color.transparent); // sets background transparent instead of white when bottomsheet appears
        }

        TextView cancelroom = sheetview.findViewById(R.id.cancelroomname);
        TextView cancelusername = sheetview.findViewById(R.id.cancelusername);
        TextView canceldate = sheetview.findViewById(R.id.canceldate);
        TextView canceltime = sheetview.findViewById(R.id.canceltime);
        Button cancelbutton = sheetview.findViewById(R.id.cancelbutton);

        TextView cancelreasoninput = sheetview.findViewById(R.id.cancelinputreason);
        String cancelreason = cancelreasoninput.getText().toString();

        if (cancelroom != null) { cancelroom.setText(booking.getRoomName()); }
        if (cancelusername != null) { cancelusername.setText(booking.getUserFirstName() + " " + booking.getUserLastName()); }
        if (canceldate != null) { canceldate.setText(booking.getBookingDate()); }
        if (canceltime != null) { canceltime.setText(booking.getBookingTime()); }

        if(cancelbutton != null) {
            cancelbutton.setOnClickListener(v -> {
                db.updateBookingStatus(booking.getBookingId(), "Cancelled", cancelreason); // update booking status to cancelled
                Toast.makeText(requireContext(), "Booking cancelled", Toast.LENGTH_SHORT).show();

                bottomSheetDialog.dismiss(); // dismiss bottom sheet
                getParentFragmentManager().popBackStack(); // go back to previous fragment
            });

        }
// TODO : implement cancellation reason
        bottomSheetDialog.show();
    }
}
