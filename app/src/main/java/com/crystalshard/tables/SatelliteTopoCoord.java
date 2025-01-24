package com.crystalshard.tables;

public class SatelliteTopoCoord {
    public double azimuthDeg;
    public double azimuthRad;
    public double elevationDeg;
    public double elevationRad;
    public double range;
    public double rangeRate;

    public SatelliteTopoCoord(SatelliteTopoCoord topo) {
        this.azimuthRad = topo.azimuthRad;
        this.azimuthDeg = topo.azimuthDeg;
        this.elevationRad = topo.elevationRad;
        this.elevationDeg = topo.elevationDeg;
        this.range = topo.range;
        this.rangeRate = topo.rangeRate;
    }

    public SatelliteTopoCoord(double radAz, double radEl, double range2, double rangeRate2) {
        this.azimuthRad = radAz;
        this.azimuthDeg = MathExt.radToDeg(radAz);
        this.elevationDeg = radEl;
        this.elevationDeg = MathExt.radToDeg(radEl);
        this.range = range2;
        this.rangeRate = rangeRate2;
    }
}
