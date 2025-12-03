package com.crystalshard.tables;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class DwarfPlanetData {
    public double absoluteMagnitude;
    public double angularDiameter;
    public double ascendingNode;
    public double avgAlbedo;
    public double avgDensity;
    public double avgOrbitalVelocity;
    public int color;
    public double eccentricity;
    public Calendar epoch = new GregorianCalendar();
    public double equatorialRadius;
    public double escapeVelocity;
    public double inclination;
    public double mass;
    public double maxOrbitRadius;
    public double meanAnomaly;
    public double minOrbitRadius;
    public int name;
    public int numberSatellites;
    public double oblateness;
    public double orbitalPeriod;
    public double perihelionLongitude;
    public double rotationPeriod;
    public double semiMajorAxis;
    public double siderealPeriod;
    public double surfaceGravity;
    public double tilt;
    public int type;

    public DwarfPlanetData() {
        this.epoch.set(11, 0);
        this.epoch.set(12, 0);
        this.epoch.set(13, 0);
        this.epoch.set(14, 0);
    }
}