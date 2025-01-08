package com.crystalshard.tables;

public class HeliocentricPosition {
    public double latitude = 0.0d;
    public double longitude = 0.0d;
    public double radius = 0.0d;

    public DMS getLongDMS() {
        return new DMS(this.longitude);
    }

    public DMS getLatDMS() {
        return new DMS(this.latitude);
    }
}
