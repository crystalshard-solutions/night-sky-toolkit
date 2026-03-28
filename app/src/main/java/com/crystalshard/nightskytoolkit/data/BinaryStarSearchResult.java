package com.crystalshard.nightskytoolkit.data;

public class BinaryStarSearchResult {
    private String id;
    private double magnitudeA;
    private double magnitudeB;
    private String name;
    private String otherDesignations;

    public BinaryStarSearchResult() {
    }

    public BinaryStarSearchResult(String id, String name, String otherDesignations, double magA, double magB) {
        this.id = id;
        this.name = name;
        this.otherDesignations = otherDesignations;
        this.magnitudeA = magA;
        this.magnitudeB = magB;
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

    public double getMagnitudeA() {
        return this.magnitudeA;
    }

    public double getMagnitudeB() {
        return this.magnitudeB;
    }
}
