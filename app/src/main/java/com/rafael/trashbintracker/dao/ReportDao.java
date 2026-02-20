package com.rafael.trashbintracker.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.rafael.trashbintracker.model.Report;

import java.util.List;

@Dao
public interface ReportDao {
    @Insert
    void insert(Report report);

    @Update
    void update(Report report);

    @Query("SELECT * FROM reports ORDER BY timestamp DESC")
    LiveData<List<Report>> getAllReports();
}
