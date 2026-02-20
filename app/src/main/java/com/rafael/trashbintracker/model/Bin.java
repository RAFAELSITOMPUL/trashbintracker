package com.rafael.trashbintracker.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "bins")
public class Bin {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String qrCode;
    private String type; // e.g., Organic, Inorganic, Hazardous
    private int fillLevel; // percentage 0-100
    private String location;
    private String status; // e.g., Functional, Damaged

    public Bin(String qrCode, String type, String location) {
        this.qrCode = qrCode;
        this.type = type;
        this.location = location;
        this.fillLevel = 0;
        this.status = "Functional";
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getQrCode() { return qrCode; }
    public void setQrCode(String qrCode) { this.qrCode = qrCode; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getFillLevel() { return fillLevel; }
    public void setFillLevel(int fillLevel) { this.fillLevel = fillLevel; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
