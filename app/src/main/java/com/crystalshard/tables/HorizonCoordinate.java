package com.crystalshard.tables;

public class HorizonCoordinate {
    public double altitude = 0.0d;
    public double azimuth = 0.0d;

    public void setAltitudeDMS(int deg, int min, double sec) {
        this.altitude = Coordinate.convertDMSToDec(deg, min, sec);
    }

    public void setAzimuthDMS(int deg, int min, double sec) {
        this.azimuth = Coordinate.convertDMSToDec(deg, min, sec);
    }

    public DMS getAltitudeDMS() {
        return new DMS(this.altitude);
    }

    public DMS getAzimuthDMS() {
        return new DMS(this.azimuth);
    }
}
