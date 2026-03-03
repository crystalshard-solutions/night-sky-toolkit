package com.crystalshard.nightskytoolkit.data;

import com.crystalshard.tables.DateTime;

import java.util.Calendar;

public class CometSearchResult {
    private double absoluteMagnitude;
    private double ascendingNode;
    private double eccentricity;
    private String id;
    private double inclination;
    private String name;
    private double perihelionDistance;
    private double perihelionJD;
    private double perihelionLongitude;
    private double period;
    private double perturbedEpochJD;
    private double slopeParameter;
    private String type;

    public CometSearchResult(String name1, String type1, String id1) {
        this.id = id1;
        this.name = name1;
        this.type = type1;
    }

    public CometSearchResult(String id2, String name2, double perihelionJD2, double perihelionDistance2, double perihelionLongitude2, double ascendingNode2, double inclination2, double period2, double absoluteMagnitude2, double slopeParameter2, double eccentricity2, double perturbedEpochJD2, String type2) {
        this.id = id2;
        this.name = name2;
        this.perihelionJD = perihelionJD2;
        this.perihelionDistance = perihelionDistance2;
        this.perihelionLongitude = perihelionLongitude2;
        this.ascendingNode = ascendingNode2;
        this.inclination = inclination2;
        this.period = period2;
        this.absoluteMagnitude = absoluteMagnitude2;
        this.slopeParameter = slopeParameter2;
        this.eccentricity = eccentricity2;
        this.perturbedEpochJD = perturbedEpochJD2;
        this.type = type2;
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

    public String getType() {
        return this.type.trim();
    }

    public double getPerihelionJD() {
        return this.perihelionJD;
    }

    public Calendar getPerihelionUTCDate() {
        return DateTime.getDateFromJD(this.perihelionJD);
    }

    public double getPerihelionDistance() {
        return this.perihelionDistance;
    }

    public double getSemiMajorAxis() {
        return this.perihelionDistance / (1.0d - this.eccentricity);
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

    public double getPerturbedEpochJD() {
        return this.perturbedEpochJD;
    }
}
