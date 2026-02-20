package com.rafael.trashbintracker.activities;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.zxing.WriterException;
import com.rafael.trashbintracker.R;
import com.rafael.trashbintracker.databinding.ActivityAdminDashboardBinding;
import com.rafael.trashbintracker.model.Bin;
import com.rafael.trashbintracker.repository.BinRepository;
import com.rafael.trashbintracker.repository.ReportRepository;
import com.rafael.trashbintracker.utils.Constants;
import com.rafael.trashbintracker.utils.QRGenerator;

public class AdminDashboardActivity extends AppCompatActivity {

    private ActivityAdminDashboardBinding binding;
    private BinRepository binRepository;
    private ReportRepository reportRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAdminDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binRepository = new BinRepository(getApplication());
        reportRepository = new ReportRepository(getApplication());

        // Button back (manual setup if needed, or using toolbar)
        binding.btnBack.setOnClickListener(v -> finish());
        
        // Use the profile icon for something or leave as is
        binding.btnProfile.setOnClickListener(v -> Toast.makeText(this, "Profile Clicked", Toast.LENGTH_SHORT).show());

        observeData();
        
        // Click on the preview image to generate a QR for the current bin shown
        binding.ivBinAdminPreview.setOnClickListener(v -> {
            String qrData = "BIN_ID_123"; // This should be dynamic based on selection
            try {
                Bitmap qrBitmap = QRGenerator.generateQRCode(qrData, 500, 500);
                showQRDialog(qrBitmap, qrData);
            } catch (WriterException e) {
                e.printStackTrace();
            }
        });
    }

    private void observeData() {
        binRepository.getAllBins().observe(this, bins -> {
            if (!bins.isEmpty()) {
                Bin firstBin = bins.get(0);
                binding.tvBinNameStat.setText(firstBin.getType());
                binding.tvBinLocationStat.setText(firstBin.getLocation());
            }
        });

        reportRepository.getAllReports().observe(this, reports -> {
            if (!reports.isEmpty()) {
                binding.tvDamageDesc.setText(reports.get(0).getDescription());
            }
        });
    }

    private void showQRDialog(Bitmap bitmap, String data) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("QR Code for: " + data);
        
        ImageView imageView = new ImageView(this);
        imageView.setImageBitmap(bitmap);
        imageView.setPadding(20, 20, 20, 20);
        
        builder.setView(imageView);
        builder.setPositiveButton("Close", null);
        builder.show();
    }
}
