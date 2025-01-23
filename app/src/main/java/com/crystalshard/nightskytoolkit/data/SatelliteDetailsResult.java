package com.crystalshard.nightskytoolkit.data;

import com.crystalshard.tables.DateTime;

import java.util.Calendar;

public class SatelliteDetailsResult {
    private String name;
    private String internationalIdentifier;
    private String epoch;
    private double meanMotion;
    private double eccentricity;
    private double inclination;
    private double ascendingNode;
    private double perigeeLongitude;
    private double meanAnomaly;
    private int ephemeris;
    private String classification;
    private String noradId;
    private double epochRevNumber;
    private double bstar;
    private double firstDerivativeMeanMotion;
    private double secondDerivativeMeanMotion;

    public SatelliteDetailsResult() {
    }

    public SatelliteDetailsResult(String name, String internationalIdentifier, String epoch, double meanMotion, double eccentricity, double inclination, double ascendingNode, double perigeeLongitude, double meanAnomaly, int ephemeris, String classification, String noradId, double epochRevNumber, double bstar, double firstDerivativeMeanMotion, double secondDerivativeMeanMotion) {
        this.name = name;
        this.internationalIdentifier = internationalIdentifier;
        this.epoch = epoch;
        this.meanMotion = meanMotion;
        this.eccentricity = eccentricity;
        this.inclination = inclination;
        this.ascendingNode = ascendingNode;
        this.perigeeLongitude = perigeeLongitude;
        this.meanAnomaly = meanAnomaly;
        this.ephemeris = ephemeris;
        this.classification = classification;
        this.noradId = noradId;
        this.epochRevNumber = epochRevNumber;
        this.bstar = bstar;
        this.firstDerivativeMeanMotion = firstDerivativeMeanMotion;
        this.secondDerivativeMeanMotion = secondDerivativeMeanMotion;
    }


    public double getEphemeris() {
        return this.ephemeris;
    }
    public String getEpoch() {
        return this.epoch.trim();
    }

    public String getInternationalIdentifier() {
        return this.internationalIdentifier.trim();
    }

    public String getClassification() {
        return this.classification.trim();
    }

    public String getNoradId() {
        return this.noradId.trim();
    }

    public String getName() {
        return this.name.trim();
    }

    public double getBStar() {
        return this.bstar;
    }

    public double getSemiMajorAxis() {
        return 6.6228d / Math.pow(this.meanMotion, 0.6666666666666666d);
    }

    public double getPerigeeLongitude() {
        return this.perigeeLongitude;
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

    public double getFirstDerivativeMeanMotion() {
        return this.firstDerivativeMeanMotion;
    }

    public double getSecondDerivativeMeanMotion() {
        return this.secondDerivativeMeanMotion;
    }

    public double getMeanAnomaly() {
        return this.meanAnomaly;
    }

    public double getMeanMotion() {
        return this.meanMotion;
    }

    public double getEpochRevNumber() {
        return this.epochRevNumber;
    }
}
