package com.example.bookingapp;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {

    public interface OnRoomClickListener {
        void onRoomClick(RoomDataModel room);
    } // when a card is tapped, method is triggered

    private final List<RoomDataModel> roomList; // declares variable to hold all rooms in a list. defined in RoomMain.java
    private final OnRoomClickListener clickListener; // action to take when room is tapped
    private final boolean isRequestsPage; // determine whether to show request count

    // constructor - receives list of rooms and click listener to save in their assigned variables
    // room list is taken from RoomMain.java and stored in roomList
    // click listener is taken from RoomMain.java and stored in clickListener

    // constructor for requests page
    public RoomAdapter(List<RoomDataModel> roomList, boolean isRequestsPage, OnRoomClickListener clickListener) {
        this.roomList = roomList;
        this.isRequestsPage = isRequestsPage; // set to true
        this.clickListener = clickListener;
    }

    //alternative constructor for when not requests page
    public RoomAdapter(List<RoomDataModel> roomList, OnRoomClickListener clickListener) {
        this.roomList = roomList;
        this.isRequestsPage = false;
        this.clickListener = clickListener;
    }

    // links to the room card template
    static class RoomViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle;
        TextView tvSubtitle;
        TextView tvTypetitle;
        ImageView imageView;

        public RoomViewHolder(@NonNull View itemView, boolean isRequestsPage) {
            super(itemView); // super means the parent class

            if (isRequestsPage) { // if requests page, only need room title and no.requests.
                tvTitle = itemView.findViewById(R.id.reqroomtitle);
                tvSubtitle = itemView.findViewById(R.id.reqcount);
            } else {
                tvTitle = itemView.findViewById(R.id.titleRoom1);
                tvSubtitle = itemView.findViewById(R.id.textView3);
                tvTypetitle = itemView.findViewById(R.id.textView1);
                imageView = itemView.findViewById(R.id.imageView1);
            }
        }
    }

    // creates room card
    @NonNull
    @Override
    // viewholder = room card
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layoutId = isRequestsPage ? R.layout.templaterequestroom : R.layout.templateroomcard;
        // if requests page, use templaterequestroom, else use templateroomcard

        View view = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        return new RoomViewHolder(view, isRequestsPage);
        // instead of directly inflating remplateroomcard, inflates templaterequestroom if it is true
    }

    @Override // binds data to room cards
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        RoomDataModel room = roomList.get(position);
        holder.tvTitle.setText(room.getRoomName());
        MaterialCardView card = holder.itemView.findViewById(R.id.reqroomcard);
        int count = room.getRoomRequestCount();

        if (isRequestsPage) {
            if (count == 1) holder.tvSubtitle.setText(count + " request"); // if only one request, show request, not plural
            else holder.tvSubtitle.setText(count + " requests"); // if requests page opened, show request count

            if (room.getRoomRequestCount() > 0) {
                holder.tvSubtitle.setTypeface(null, Typeface.BOLD);
                card.setStrokeWidth(6);
            }
        } else {
            if (holder.tvTypetitle != null) {
                holder.tvTypetitle.setText(room.getRoomType()); }
            holder.tvSubtitle.setText("Capacity: " + room.getRoomCapacity());
            holder.imageView.setImageResource(room.getRoomImage());
        }
        holder.itemView.setOnClickListener(v -> clickListener.onRoomClick(room));
    }

    // identifies number of cards to render based on room list size
    @Override
    public int getItemCount() {
        return roomList.size();
    }

}
