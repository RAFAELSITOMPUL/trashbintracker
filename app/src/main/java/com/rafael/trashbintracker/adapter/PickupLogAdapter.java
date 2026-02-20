package com.rafael.trashbintracker.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.rafael.trashbintracker.databinding.ItemPickupLogBinding;
import com.rafael.trashbintracker.model.PickupLog;
import java.util.ArrayList;
import java.util.List;

public class PickupLogAdapter extends RecyclerView.Adapter<PickupLogAdapter.PickupLogViewHolder> {

    private List<PickupLog> logList = new ArrayList<>();

    public void setLogs(List<PickupLog> logs) {
        this.logList = logs;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PickupLogViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemPickupLogBinding binding = ItemPickupLogBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new PickupLogViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull PickupLogViewHolder holder, int position) {
        PickupLog log = logList.get(position);
        // Note: For now, location is not in the model, we use a placeholder or add it later
        holder.binding.tvPickupLocation.setText("Bin ID: " + log.getBinId());
        holder.binding.tvOfficerName.setText(log.getOfficerName());
        holder.binding.tvPickupTime.setText("Selesai " + log.getTimestamp());
    }

    @Override
    public int getItemCount() {
        return logList.size();
    }

    static class PickupLogViewHolder extends RecyclerView.ViewHolder {
        ItemPickupLogBinding binding;
        PickupLogViewHolder(ItemPickupLogBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
