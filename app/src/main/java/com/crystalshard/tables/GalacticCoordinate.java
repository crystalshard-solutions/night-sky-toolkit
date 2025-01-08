package com.crystalshard.tables;

public class GalacticCoordinate {
    public double B = 0.0d;
    public double L = 0.0d;

    public void setLDMS(int deg, int min, double sec) {
        this.L = Coordinate.convertDMSToDec(deg, min, sec);
    }

    public void setBDMS(int deg, int min, double sec) {
        this.B = Coordinate.convertDMSToDec(deg, min, sec);
    }

    public DMS getLDMS() {
        return new DMS(this.L);
    }

    public DMS getBDMS() {
        return new DMS(this.B);
    }
}
