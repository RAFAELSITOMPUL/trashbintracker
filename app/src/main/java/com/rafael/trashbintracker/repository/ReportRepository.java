package com.rafael.trashbintracker.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.rafael.trashbintracker.dao.ReportDao;
import com.rafael.trashbintracker.database.AppDatabase;
import com.rafael.trashbintracker.model.Report;
import java.util.List;

public class ReportRepository {
    private ReportDao mReportDao;
    private LiveData<List<Report>> mAllReports;

    public ReportRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        mReportDao = db.reportDao();
        mAllReports = mReportDao.getAllReports();
    }

    public LiveData<List<Report>> getAllReports() {
        return mAllReports;
    }

    public void insert(Report report) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            mReportDao.insert(report);
        });
    }

    public void update(Report report) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            mReportDao.update(report);
        });
    }
}
