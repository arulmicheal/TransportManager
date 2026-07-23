package com.transportmanager.trip;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.transportmanager.R;
import com.transportmanager.models.Trip;
import java.util.List;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.TripViewHolder> {

    private List<Trip> tripList;

    public TripAdapter(List<Trip> tripList) {
        this.tripList = tripList;
    }

    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_trip, parent, false);
        return new TripViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        Trip trip = tripList.get(position);
        holder.tvDestination.setText(trip.getDestination());
        holder.tvDate.setText(trip.getDate());
        holder.tvAmount.setText(String.format("$%.2f", trip.getAmount()));
    }

    @Override
    public int getItemCount() {
        return tripList.size();
    }

    public void updateData(List<Trip> newTrips) {
        this.tripList = newTrips;
        notifyDataSetChanged();
    }

    static class TripViewHolder extends RecyclerView.ViewHolder {
        TextView tvDestination, tvDate, tvAmount;

        public TripViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDestination = itemView.findViewById(R.id.tvTripDestination);
            tvDate = itemView.findViewById(R.id.tvTripDate);
            tvAmount = itemView.findViewById(R.id.tvTripAmount);
        }
    }
}
