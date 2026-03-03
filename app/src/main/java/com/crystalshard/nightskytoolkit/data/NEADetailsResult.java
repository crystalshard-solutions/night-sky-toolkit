package com.crystalshard.nightskytoolkit.data;

import com.crystalshard.tables.DateTime;
import java.util.Calendar;

public class NEADetailsResult {
    private double absoluteMagnitude;
    private double ascendingNode;
    private double eccentricity;
    private String id;
    private double inclination;
    private String name;
    private double perihelionJD;
    private double perihelionLongitude;
    private double period;
    private double semimajorAxis;
    private double slopeParameter;

    public NEADetailsResult() {
    }

    public NEADetailsResult(String id, String name, double perihelionJD, double perihelionLongitude, double ascendingNode, double inclination, double period, double absoluteMagnitude, double slopeParameter, double eccentricity, double semimajorAxis) {
        this.id = id;
        this.name = name;
        this.perihelionJD = perihelionJD;
        this.perihelionLongitude = perihelionLongitude;
        this.ascendingNode = ascendingNode;
        this.inclination = inclination;
        this.period = period;
        this.absoluteMagnitude = absoluteMagnitude;
        this.slopeParameter = slopeParameter;
        this.eccentricity = eccentricity;
        this.semimajorAxis = semimajorAxis;
    }

    public String toString() {
        return this.id + ". " + this.name;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name.trim();
    }

    public double getPerihelionJD() {
        return this.perihelionJD;
    }

    public Calendar getPerihelionUTCDate() {
        return DateTime.getDateFromJD(this.perihelionJD);
    }

    public double getPerihelionDistance() {
        return this.semimajorAxis * (1.0d - this.eccentricity);
    }

    public double getSemiMajorAxis() {
        return this.semimajorAxis;
    }

    public double getPerihelionLongitude() {
        return this.perihelionLongitude;
    }

    public double getAscendingNode() {
        return this.ascendingNode;
    }

    public double getInclination() {
        return this.inclination;
    }

    public double getEccentricity() {
        return this.eccentricity;
    }

    public double getAbsoluteMagnitude() {
        return this.absoluteMagnitude;
    }

    public double getPeriod() {
        return this.period;
    }

    public double getSlopeParameter() {
        return this.slopeParameter;
    }
}
