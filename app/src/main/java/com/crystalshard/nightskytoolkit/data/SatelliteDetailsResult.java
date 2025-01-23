package com.crystalshard.nightskytoolkit.data;

import com.crystalshard.tables.DateTime;

import java.util.Calendar;

public class SatelliteDetailsResult {
    private double ascendingNode;
    private double bstar;
    private String classification;
    private double eccentricity;
    private double epochJD;
    private double epochRevNumber;
    private double firstDerivativeMeanMotion;
    private String id;
    private double inclination;
    private String internationalIdentifier;
    private double meanAnomaly;
    private double meanMotion;
    private String name;
    private String noradId;
    private double perigeeLongitude;
    private String satClass;
    private double secondDerivativeMeanMotion;
    private String type;

    public SatelliteDetailsResult() {
    }

    public SatelliteDetailsResult(String id2, String noradId2, String internationalIdentifier2, String classification2, String name2, String type2, double bstar2, double firstDerivativeMeanMotion2, double secondDerivativeMeanMotion2, double epochJD2, double inclination2, double ascendingNode2, double eccentricity2, double perigeeLongitude2, double meanAnomaly2, double meanMotion2, double epochRevNumber2, String satClass2) {
        this.id = id2;
        this.name = name2;
        this.classification = classification2;
        this.noradId = noradId2;
        this.internationalIdentifier = internationalIdentifier2;
        this.type = type2;
        this.bstar = bstar2;
        this.firstDerivativeMeanMotion = firstDerivativeMeanMotion2;
        this.secondDerivativeMeanMotion = secondDerivativeMeanMotion2;
        this.perigeeLongitude = perigeeLongitude2;
        this.ascendingNode = ascendingNode2;
        this.inclination = inclination2;
        this.eccentricity = eccentricity2;
        this.epochJD = epochJD2;
        this.meanAnomaly = meanAnomaly2;
        this.meanMotion = meanMotion2;
        this.epochRevNumber = epochRevNumber2;
        this.satClass = satClass2;
    }

    public String toString() {
        return this.id + ". " + this.name;
    }

    public String getId() {
        return this.id;
    }

    public String getSatClass() {
        return this.satClass;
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

    public String getType() {
        return this.type.trim();
    }

    public double getEpochJD() {
        return this.epochJD;
    }

    public Calendar getEpochUTCDate() {
        return DateTime.getDateFromJD(this.epochJD);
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
