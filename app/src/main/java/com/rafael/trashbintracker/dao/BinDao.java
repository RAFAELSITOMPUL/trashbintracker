package com.rafael.trashbintracker.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.rafael.trashbintracker.model.Bin;

import java.util.List;

@Dao
public interface BinDao {
    @Insert
    long insert(Bin bin);

    @Update
    void update(Bin bin);

    @Delete
    void delete(Bin bin);

    @Query("SELECT * FROM bins")
    LiveData<List<Bin>> getAllBins();

    @Query("SELECT * FROM bins WHERE qrCode = :qrCode LIMIT 1")
    Bin getBinByQrCode(String qrCode);

    @Query("SELECT * FROM bins WHERE type = :type")
    LiveData<List<Bin>> getBinsByType(String type);
}
