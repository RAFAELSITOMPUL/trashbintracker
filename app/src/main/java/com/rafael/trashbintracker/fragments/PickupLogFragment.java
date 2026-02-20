package com.rafael.trashbintracker.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rafael.trashbintracker.adapter.PickupLogAdapter;
import com.rafael.trashbintracker.database.AppDatabase;
import com.rafael.trashbintracker.databinding.FragmentPickupLogBinding;

public class PickupLogFragment extends Fragment {

    private FragmentPickupLogBinding binding;
    private PickupLogAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentPickupLogBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        adapter = new PickupLogAdapter();
        binding.rvPickupLogs.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvPickupLogs.setAdapter(adapter);

        AppDatabase db = AppDatabase.getDatabase(getActivity().getApplication());
        db.pickupLogDao().getAllLogs().observe(getViewLifecycleOwner(), logs -> {
            adapter.setLogs(logs);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
