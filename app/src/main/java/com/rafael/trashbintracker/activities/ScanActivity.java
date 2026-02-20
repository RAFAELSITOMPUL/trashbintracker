package com.rafael.trashbintracker.activities;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.zxing.ResultPoint;
import com.journeyapps.barcodescanner.BarcodeCallback;
import com.journeyapps.barcodescanner.BarcodeResult;
import com.journeyapps.barcodescanner.CaptureManager;
import com.rafael.trashbintracker.database.AppDatabase;
import com.rafael.trashbintracker.databinding.ActivityScanBinding;
import com.rafael.trashbintracker.model.PickupLog;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ScanActivity extends AppCompatActivity {

    private CaptureManager capture;
    private ActivityScanBinding binding;
    private boolean isProcessing = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityScanBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        capture = new CaptureManager(this, binding.zxingBarcodeScanner);
        capture.initializeFromIntent(getIntent(), savedInstanceState);
        capture.setShowMissingCameraPermissionDialog(false);

        // Menambahkan callback untuk menangani hasil scan
        binding.zxingBarcodeScanner.decodeContinuous(new BarcodeCallback() {
            @Override
            public void barcodeResult(BarcodeResult result) {
                if (result.getText() != null && !isProcessing) {
                    isProcessing = true;
                    handleScanResult(result.getText());
                }
            }

            @Override
            public void possibleResultPoints(List<ResultPoint> resultPoints) {}
        });

        binding.btnMulaiScan.setOnClickListener(v -> {
            isProcessing = false;
            Toast.makeText(this, "Siap memindai...", Toast.LENGTH_SHORT).show();
        });
    }

    private void handleScanResult(String qrData) {
        try {
            // Asumsi: QR Code berisi ID tempat sampah (angka)
            int binId = Integer.parseInt(qrData);
            savePickupLog(binId);
        } catch (NumberFormatException e) {
            runOnUiThread(() -> {
                Toast.makeText(this, "Format QR Code tidak valid: " + qrData, Toast.LENGTH_LONG).show();
                isProcessing = false;
            });
        }
    }

    private void savePickupLog(int binId) {
        String timestamp = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(new Date());
        String officerName = "Petugas Lapangan"; // Bisa diganti dengan nama user yang login

        PickupLog log = new PickupLog(binId, timestamp, officerName);

        AppDatabase.databaseWriteExecutor.execute(() -> {
            AppDatabase db = AppDatabase.getDatabase(getApplicationContext());
            db.pickupLogDao().insert(log);

            runOnUiThread(() -> {
                Toast.makeText(this, "Pickup Bin #" + binId + " Berhasil Dicatat!", Toast.LENGTH_SHORT).show();
                finish(); // Kembali setelah berhasil scan
            });
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        capture.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        capture.onPause();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        capture.onDestroy();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        capture.onSaveInstanceState(outState);
    }
}
