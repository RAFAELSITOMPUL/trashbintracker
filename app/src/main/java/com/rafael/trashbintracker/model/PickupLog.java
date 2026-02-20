package com.rafael.trashbintracker.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "pickup_logs")
public class PickupLog {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int binId;
    private String timestamp;
    private String officerName;

    public PickupLog(int binId, String timestamp, String officerName) {
        this.binId = binId;
        this.timestamp = timestamp;
        this.officerName = officerName;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getBinId() { return binId; }
    public void setBinId(int binId) { this.binId = binId; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    public String getOfficerName() { return officerName; }
    public void setOfficerName(String officerName) { this.officerName = officerName; }
}
