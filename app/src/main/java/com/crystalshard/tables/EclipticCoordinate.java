package com.crystalshard.tables;

public class EclipticCoordinate {
    public double latitude = 0.0d;
    public double longitude = 0.0d;

    public void setLongitudeDMS(int deg, int min, double sec) {
        this.longitude = Coordinate.convertDMSToDec(deg, min, sec);
    }

    public void setLatitudeDMS(int deg, int min, double sec) {
        this.latitude = Coordinate.convertDMSToDec(deg, min, sec);
    }

    public DMS getLongitudeDMS() {
        return new DMS(this.longitude);
    }

    public DMS getLatitudeDMS() {
        return new DMS(this.latitude);
    }
}
