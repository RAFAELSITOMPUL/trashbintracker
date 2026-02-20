package com.rafael.trashbintracker.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.rafael.trashbintracker.dao.BinDao;
import com.rafael.trashbintracker.database.AppDatabase;
import com.rafael.trashbintracker.model.Bin;
import java.util.List;

public class BinRepository {
    private BinDao mBinDao;
    private LiveData<List<Bin>> mAllBins;

    public BinRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        mBinDao = db.binDao();
        mAllBins = mBinDao.getAllBins();
    }

    public LiveData<List<Bin>> getAllBins() {
        return mAllBins;
    }

    public void insert(Bin bin) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            mBinDao.insert(bin);
        });
    }

    public void update(Bin bin) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            mBinDao.update(bin);
        });
    }

    public void delete(Bin bin) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            mBinDao.delete(bin);
        });
    }
    
    public Bin getBinByQrCode(String qrCode) {
        return mBinDao.getBinByQrCode(qrCode);
    }

    public LiveData<List<Bin>> getBinsByType(String type) {
        return mBinDao.getBinsByType(type);
    }
}
