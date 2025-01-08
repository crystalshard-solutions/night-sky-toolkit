package com.crystalshard.tables;

public class EquatorialHourAngleCoordinate {
    public double declination = 0.0d;
    public double hourAngle = 0.0d;

    public void setHourAngleHMS(int hour, int min, int sec) {
        this.hourAngle = Coordinate.convertHMSToDec(hour, min, (double) sec);
    }

    public double getHourAngleDeg() {
        return this.hourAngle * 15.0d;
    }

    public void setDeclinationDMS(int deg, int min, double sec) {
        this.declination = Coordinate.convertDMSToDec(deg, min, sec);
    }

    public HMS getHourAngleHMS() {
        return new HMS(this.hourAngle);
    }

    public DMS getDeclinationDMS() {
        return new DMS(this.declination);
    }
}
