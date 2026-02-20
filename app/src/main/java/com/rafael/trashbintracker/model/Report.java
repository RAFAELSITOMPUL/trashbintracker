package com.rafael.trashbintracker.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "reports")
public class Report {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int binId;
    private String description;
    private String timestamp;
    private String status; // Pending, In Progress, Resolved

    public Report(int binId, String description, String timestamp) {
        this.binId = binId;
        this.description = description;
        this.timestamp = timestamp;
        this.status = "Pending";
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getBinId() { return binId; }
    public void setBinId(int binId) { this.binId = binId; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
