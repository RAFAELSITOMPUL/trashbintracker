package com.rafael.trashbintracker.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rafael.trashbintracker.activities.AdminDashboardActivity;
import com.rafael.trashbintracker.activities.ChatActivity;
import com.rafael.trashbintracker.activities.ScanActivity;
import com.rafael.trashbintracker.adapter.BinAdapter;
import com.rafael.trashbintracker.adapter.PickupLogAdapter;
import com.rafael.trashbintracker.database.AppDatabase;
import com.rafael.trashbintracker.databinding.FragmentHomeBinding;
import com.rafael.trashbintracker.repository.BinRepository;

import java.util.stream.Collectors;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private PickupLogAdapter pickupLogAdapter;
    private BinAdapter nearestBinAdapter;
    private BinRepository binRepository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binRepository = new BinRepository(getActivity().getApplication());
        
        setupRecyclerViews();
        observeData();
    }

    private void setupRecyclerViews() {
        pickupLogAdapter = new PickupLogAdapter();
        binding.rvRecentLogs.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvRecentLogs.setAdapter(pickupLogAdapter);

        nearestBinAdapter = new BinAdapter();
        binding.rvNearestBin.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvNearestBin.setAdapter(nearestBinAdapter);
    }

    private void observeData() {
        AppDatabase db = AppDatabase.getDatabase(getActivity().getApplication());
        
        db.pickupLogDao().getAllLogs().observe(getViewLifecycleOwner(), logs -> {
            // Only show recent logs (e.g., top 2 as in mockup)
            pickupLogAdapter.setLogs(logs.stream().limit(2).collect(Collectors.toList()));
        });

        binRepository.getAllBins().observe(getViewLifecycleOwner(), bins -> {
            binding.tvTotalCount.setText(String.valueOf(bins.size()));
            long fullCount = bins.stream().filter(b -> b.getFillLevel() >= 90).count();
            long emptyCount = bins.stream().filter(b -> b.getFillLevel() <= 30).count();
            
            binding.tvFullCount.setText(String.valueOf(fullCount));
            binding.tvEmptyCount.setText(String.valueOf(emptyCount));

            // Populate nearest full bins (limit 1 as in mockup)
            nearestBinAdapter.setBins(bins.stream()
                    .filter(b -> b.getFillLevel() >= 90)
                    .limit(1)
                    .collect(Collectors.toList()));
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
