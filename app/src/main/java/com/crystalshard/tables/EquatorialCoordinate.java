package com.crystalshard.tables;

public class EquatorialCoordinate {
    public double declination = 0.0d;
    public double rightAscension = 0.0d;

    public EquatorialCoordinate() {
    }

    public EquatorialCoordinate(double ra, double declination2) {
        this.rightAscension = ra;
        this.declination = declination2;
    }

    public void setRightAscensionHMS(int hour, int min, double sec) {
        this.rightAscension = Coordinate.convertHMSToDec(hour, min, sec);
    }

    public double getRightAscensionDeg() {
        return this.rightAscension * 15.0d;
    }

    public void setDeclinationDMS(int deg, int min, double sec) {
        this.declination = Coordinate.convertDMSToDec(deg, min, sec);
    }

    public HMS getRightAscensionHMS() {
        return new HMS(this.rightAscension);
    }

    public DMS getDeclinationDMS() {
        return new DMS(this.declination);
    }
}
