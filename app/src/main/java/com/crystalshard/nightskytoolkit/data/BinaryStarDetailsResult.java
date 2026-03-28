package com.crystalshard.nightskytoolkit.data;

public class BinaryStarDetailsResult {
    private double ascendingNode;
    private double declination;
    private double eccentricity;
    private int grade;
    private String id;
    private double inclination;
    private double magnitudeA;
    private double magnitudeB;
    private String name;
    private String otherDesignations;
    private double periastronDate;
    private double periastronLong;
    private double period;
    private double ra;
    private double sma;

    public BinaryStarDetailsResult() {
    }

    public BinaryStarDetailsResult(String id, String name, String otherDesignations, double ra, double declination, double magA, double magB, double period, double sma, double inclination, double ascendingNode, double periastronDate, double eccentricity, double periastronLong, int grade) {
        this.id = id;
        this.name = name;
        this.otherDesignations = otherDesignations;
        this.ra = ra;
        this.declination = declination;
        this.magnitudeA = magA;
        this.magnitudeB = magB;
        this.period = period;
        this.sma = sma;
        this.inclination = inclination;
        this.ascendingNode = ascendingNode;
        this.periastronDate = periastronDate;
        this.eccentricity = eccentricity;
        this.periastronLong = periastronLong;
        this.grade = grade;
    }

    public String toString() {
        return this.id + ". " + this.name;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getOtherDesignations() {
        return this.otherDesignations.replace("|", ",").replace(",", ", ").replace("HIP", "HIP ").replace("HD", "HD ").replace("ADS", "ADS ").replace("WDS", "WDS ");
    }

    public int getGrade() {
        return this.grade;
    }

    public double getRA() {
        return this.ra;
    }

    public double getDeclination() {
        return this.declination;
    }

    public double getMagnitudeA() {
        return this.magnitudeA;
    }

    public double getMagnitudeB() {
        return this.magnitudeB;
    }

    public double getPeriod() {
        return this.period;
    }

    public double getSemiMajorAxis() {
        return this.sma;
    }

    public double getInclination() {
        return this.inclination;
    }

    public double getAscendingNode() {
        return this.ascendingNode;
    }

    public double getPeriastronDate() {
        return this.periastronDate;
    }

    public double getEccentricity() {
        return this.eccentricity;
    }

    public double getPeriastronLong() {
        return this.periastronLong;
    }
}
