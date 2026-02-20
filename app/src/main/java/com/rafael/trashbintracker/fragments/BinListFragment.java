package com.rafael.trashbintracker.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.tabs.TabLayout;
import com.rafael.trashbintracker.adapter.BinAdapter;
import com.rafael.trashbintracker.databinding.FragmentBinListBinding;
import com.rafael.trashbintracker.repository.BinRepository;
import com.rafael.trashbintracker.utils.Constants;

public class BinListFragment extends Fragment {

    private FragmentBinListBinding binding;
    private BinAdapter adapter;
    private BinRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentBinListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        repository = new BinRepository(getActivity().getApplication());
        adapter = new BinAdapter();

        binding.rvBins.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvBins.setAdapter(adapter);

        setupTabs();

        repository.getAllBins().observe(getViewLifecycleOwner(), bins -> {
            adapter.setBins(bins);
        });
    }

    private void setupTabs() {
        binding.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                String selected = tab.getText().toString();
                if (selected.equals("All")) {
                    repository.getAllBins().observe(getViewLifecycleOwner(), bins -> adapter.setBins(bins));
                } else if (selected.equals("Organic")) {
                    repository.getBinsByType(Constants.BIN_TYPE_ORGANIC).observe(getViewLifecycleOwner(), bins -> adapter.setBins(bins));
                } else if (selected.equals("Plastic")) {
                    repository.getBinsByType(Constants.BIN_TYPE_INORGANIC).observe(getViewLifecycleOwner(), bins -> adapter.setBins(bins));
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
