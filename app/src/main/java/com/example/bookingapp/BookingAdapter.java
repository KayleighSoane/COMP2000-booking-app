package com.example.bookingapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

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
        MaterialCardView cardView;
        TextView tvRoom;
        TextView tvDate;
        TextView tvTime;
        TextView tvStatus;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = (MaterialCardView) itemView;
            tvRoom = itemView.findViewById(R.id.bookingtempname);
            tvDate = itemView.findViewById(R.id.bookingtempdate);
            tvTime = itemView.findViewById(R.id.bookingtemptime);
            tvStatus = itemView.findViewById(R.id.bookingtempstatus);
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

        String status = booking.getBookingStatus();
        Context context = holder.itemView.getContext();

        if ("Approved".equalsIgnoreCase(status)) {
            holder.cardView.setStrokeColor(context.getResources().getColor(R.color.green));
            holder.tvStatus.setTextColor(context.getResources().getColor(R.color.green));
            holder.itemView.setAlpha(1.0f); // enable click listener and normal brightness for other bookings
            holder.itemView.setOnClickListener(v -> clickListener.onBookingClick(booking));

        } else if ("Pending".equalsIgnoreCase(status)) {
            holder.cardView.setStrokeColor(context.getResources().getColor(R.color.yellow));
            holder.tvStatus.setTextColor(context.getResources().getColor(R.color.yellow));
            holder.itemView.setAlpha(1.0f);
            holder.itemView.setOnClickListener(v -> clickListener.onBookingClick(booking));

        } else if ("Rejected".equalsIgnoreCase(status) || "Cancelled".equalsIgnoreCase(status)) {
            holder.cardView.setStrokeColor(context.getResources().getColor(R.color.red));
            holder.tvStatus.setTextColor(context.getResources().getColor(R.color.red));
            holder.itemView.setOnClickListener(null); // disable click listener for cancelled bookings
            holder.itemView.setClickable(false); // disable click listener for cancelled bookings
            holder.itemView.setAlpha(0.5f); // dim the card to show its unavailability

        } else if ("Expired".equalsIgnoreCase(status)) {
            holder.cardView.setStrokeColor(context.getResources().getColor(R.color.grey));
            holder.tvStatus.setTextColor(context.getResources().getColor(R.color.grey));
            holder.itemView.setAlpha(0.6f);
            holder.itemView.setOnClickListener(null);
        }
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    } // need item count for recyclerview to know how many items to render

}
