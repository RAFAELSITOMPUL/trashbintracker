package com.rafael.trashbintracker.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.rafael.trashbintracker.databinding.ItemBinBinding;
import com.rafael.trashbintracker.model.Bin;
import java.util.ArrayList;
import java.util.List;

public class BinAdapter extends RecyclerView.Adapter<BinAdapter.BinViewHolder> {

    private List<Bin> binList = new ArrayList<>();

    public void setBins(List<Bin> bins) {
        this.binList = bins;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BinViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemBinBinding binding = ItemBinBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new BinViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull BinViewHolder holder, int position) {
        Bin bin = binList.get(position);
        // Map to existing IDs in item_bin.xml
        holder.binding.tvBinName.setText("Type: " + bin.getType());
        holder.binding.tvBinLocation.setText("Location: " + bin.getLocation());
        holder.binding.tvStatusBadge.setText(bin.getStatus());
        holder.binding.pbFillLevel.setProgress(bin.getFillLevel());
        holder.binding.tvFillPercentage.setText("Fill Level: " + bin.getFillLevel() + "%");
    }

    @Override
    public int getItemCount() {
        return binList.size();
    }

    static class BinViewHolder extends RecyclerView.ViewHolder {
        ItemBinBinding binding;

        BinViewHolder(ItemBinBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
