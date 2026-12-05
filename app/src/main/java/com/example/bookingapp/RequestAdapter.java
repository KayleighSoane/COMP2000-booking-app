package com.example.bookingapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RequestAdapter extends RecyclerView.Adapter<RequestAdapter.RequestViewHolder> {

    public interface OnRequestActionListener {
        void onAccept(BookingDataModel request);
        void onReject(BookingDataModel request);
    }

    private final List<BookingDataModel> requestList;
    private final OnRequestActionListener requestActionListener;

    public RequestAdapter(List<BookingDataModel> requestList, OnRequestActionListener requestActionListener) {
        this.requestList = requestList;
        this.requestActionListener = requestActionListener;
    }

    static class RequestViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate;
        TextView tvName;
        TextView tvRoom;
        TextView tvTime;
        TextView tvReason;
        Button btnAccept;
        Button btnReject;

        public RequestViewHolder(@NonNull View itemView) { // links to the request card template
            super(itemView);
            tvDate = itemView.findViewById(R.id.reqdate);
            tvName = itemView.findViewById(R.id.reqname);
            tvRoom = itemView.findViewById(R.id.reqroom);
            tvTime = itemView.findViewById(R.id.reqtime);
            tvReason = itemView.findViewById(R.id.reqreason);
            btnAccept = itemView.findViewById(R.id.reqaccept);
            btnReject = itemView.findViewById(R.id.reqreject);
        }
    }

    @NonNull
    @Override
    public RequestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.templaterequestcard, parent, false);
        return new RequestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RequestViewHolder holder, int position) {
        BookingDataModel request = requestList.get(position);
        holder.tvDate.setText(request.getBookingDate());
        holder.tvName.setText(request.getUserFirstName() + " " + request.getUserLastName());
        holder.tvRoom.setText(request.getRoomName());
        holder.tvTime.setText(request.getBookingTime());
        holder.tvReason.setText("Reason: " + request.getBookingReason());

        holder.btnAccept.setOnClickListener(v -> requestActionListener.onAccept(request));
        holder.btnReject.setOnClickListener(v -> requestActionListener.onReject(request));
    }

    @Override
    public int getItemCount() {
        return requestList.size();
    }

}
