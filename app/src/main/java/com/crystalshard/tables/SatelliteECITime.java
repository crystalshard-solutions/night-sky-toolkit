package com.crystalshard.tables;

public class SatelliteECITime extends SatelliteECI {
    public double julianDate;

    public SatelliteECITime(SatelliteVector pos, SatelliteVector vel, double julianDate2) {
        this.position = pos;
        this.velocity = vel;
        this.julianDate = julianDate2;
    }

    public SatelliteECITime(SatelliteECI eci, double julianDate2) {
        this.position = eci.position;
        this.velocity = eci.velocity;
        this.julianDate = julianDate2;
    }

    public SatelliteECITime(SatelliteGeoCoord geo, double julianDate2) {
        super(geo, julianDate2);
        this.julianDate = julianDate2;
    }
}
