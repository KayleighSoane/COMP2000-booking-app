package com.example.bookingapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    public interface OnBookingClickListener {
        void onBookingClick(BookingDataModel booking);
    }

    private final List<BookingDataModel> bookingList;
    private final OnBookingClickListener clickListener;

    public BookingAdapter(List<BookingDataModel> bookingList, OnBookingClickListener clickListener) {
        this.bookingList = bookingList;
        this.clickListener = clickListener;
    }

    static class BookingViewHolder extends RecyclerView.ViewHolder {
        TextView tvRoom;
        TextView tvDate;
        TextView tvTime;
        TextView tvStatus;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRoom = itemView.findViewById(R.id.textView14);
            tvDate = itemView.findViewById(R.id.textView19);
            tvTime = itemView.findViewById(R.id.textView18);
            tvStatus = itemView.findViewById(R.id.textView20);
        }
    }

    @NonNull
    @Override
    // create cards
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.templatebookingcard, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    // bind data to cards
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        BookingDataModel booking = bookingList.get(position);
        holder.tvRoom.setText(booking.getRoomName());
        holder.tvDate.setText(booking.getBookingDate());
        holder.tvTime.setText(booking.getBookingTime());
        holder.tvStatus.setText(booking.getBookingStatus());

        holder.itemView.setOnClickListener(v -> clickListener.onBookingClick(booking));
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    } // need item count for recyclerview to know how many items to render

}
