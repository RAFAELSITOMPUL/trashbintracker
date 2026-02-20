package com.rafael.trashbintracker.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rafael.trashbintracker.adapter.ReportAdapter;
import com.rafael.trashbintracker.databinding.FragmentReportBinding;
import com.rafael.trashbintracker.model.Report;
import com.rafael.trashbintracker.repository.ReportRepository;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ReportFragment extends Fragment {

    private FragmentReportBinding binding;
    private ReportAdapter adapter;
    private ReportRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentReportBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        repository = new ReportRepository(getActivity().getApplication());
        adapter = new ReportAdapter();

        binding.rvReports.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvReports.setAdapter(adapter);

        binding.btnSubmitReport.setOnClickListener(v -> {
            String binIdStr = binding.etBinId.getText().toString();
            String description = binding.etDescription.getText().toString();

            if (binIdStr.isEmpty() || description.isEmpty()) {
                Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int binId = Integer.parseInt(binIdStr);
            String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

            Report report = new Report(binId, description, timestamp);
            repository.insert(report);

            binding.etBinId.setText("");
            binding.etDescription.setText("");
            Toast.makeText(getContext(), "Report submitted", Toast.LENGTH_SHORT).show();
        });

        repository.getAllReports().observe(getViewLifecycleOwner(), reports -> {
            adapter.setReports(reports);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
