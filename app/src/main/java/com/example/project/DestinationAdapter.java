package com.example.project;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DestinationAdapter extends RecyclerView.Adapter<DestinationAdapter.ViewHolder> {

    private List<Destination> destinationList;
    private final OnItemClickListener listener;
    public interface OnItemClickListener {
        void onItemClick(Destination destination);
    }

    public DestinationAdapter(List<Destination> destinationList, OnItemClickListener listener) {
        this.destinationList = destinationList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_destination, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Destination dest = destinationList.get(position);
        holder.tvName.setText(dest.getName());
        holder.tvLocation.setText(dest.getLocation());
        holder.tvDescription.setText(dest.getDescription());
        holder.imgDestination.setImageResource(dest.getImageResId());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(dest);
        });
    }

    @Override
    public int getItemCount() {
        return destinationList.size();
    }

    public void updateList(List<Destination> newList) {
        this.destinationList = newList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgDestination;
        TextView tvName, tvLocation, tvDescription;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgDestination = itemView.findViewById(R.id.imgDestination);
            tvName = itemView.findViewById(R.id.txtName);
            tvLocation = itemView.findViewById(R.id.txtLocation);
            tvDescription = itemView.findViewById(R.id.txtDescription);
        }
    }
}