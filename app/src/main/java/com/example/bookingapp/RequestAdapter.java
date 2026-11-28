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
        void onAccept(Request request);
        void onReject(Request request);
    }

    private final List<Request> requestList;
    private final OnRequestActionListener requestActionListener;

    public RequestAdapter(List<Request> requestList, OnRequestActionListener requestActionListener) {
        this.requestList = requestList;
        this.requestActionListener = requestActionListener;
    }

    static class RequestViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate;
        TextView tvName;
        TextView tvRoom;
        TextView tvTime;
        Button btnAccept;
        Button btnReject;

        public RequestViewHolder(@NonNull View itemView) { // links to the request card template
            super(itemView);
            tvDate = itemView.findViewById(R.id.reqdate);
            tvName = itemView.findViewById(R.id.reqname);
            tvRoom = itemView.findViewById(R.id.reqroom);
            tvTime = itemView.findViewById(R.id.reqtime);
            btnAccept = itemView.findViewById(R.id.reqaccept);
            btnReject = itemView.findViewById(R.id.redreject);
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
        Request request = requestList.get(position);
        holder.tvDate.setText(request.getDate());
        holder.tvName.setText(request.getName());
        holder.tvRoom.setText(request.getRoom());
        holder.tvTime.setText(request.getTime());

        holder.btnAccept.setOnClickListener(v -> requestActionListener.onAccept(request));
        holder.btnReject.setOnClickListener(v -> requestActionListener.onReject(request));
    }

    @Override
    public int getItemCount() {
        return requestList.size();
    }

}
