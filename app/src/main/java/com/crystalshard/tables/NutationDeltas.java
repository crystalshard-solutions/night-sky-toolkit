package com.crystalshard.tables;

public class NutationDeltas {
    public double longitude = 0.0d;
    public double obliquity = 0.0d;

    public void setLongitudeDMS(int deg, int min, double sec) {
        this.longitude = Coordinate.convertDMSToDec(deg, min, sec);
    }

    public void setObliquityDMS(int deg, int min, double sec) {
        this.obliquity = Coordinate.convertDMSToDec(deg, min, sec);
    }

    public DMS getLongitudeDMS() {
        return new DMS(this.longitude);
    }

    public DMS getObliquityDMS() {
        return new DMS(this.obliquity);
    }
}
