package com.rafael.trashbintracker.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.rafael.trashbintracker.model.PickupLog;

import java.util.List;

@Dao
public interface PickupLogDao {
    @Insert
    void insert(PickupLog log);

    @Query("SELECT * FROM pickup_logs WHERE binId = :binId ORDER BY timestamp DESC")
    LiveData<List<PickupLog>> getLogsForBin(int binId);

    @Query("SELECT * FROM pickup_logs ORDER BY timestamp DESC")
    LiveData<List<PickupLog>> getAllLogs();
}
