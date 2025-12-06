package com.crystalshard.nightskytoolkit.data;

public class CaldwellDetailsResult {
    private String constellation;
    private double declination;
    private String diameterText;
    private String distance;
    private String id;
    private double largeDiameter;
    private double mag;
    private String name;
    private String objectType;
    private String otherDesignations;
    private double positionAngle;
    private double ra;
    private double smallDiameter;

    public CaldwellDetailsResult() {
    }

    public CaldwellDetailsResult(String id, String name, String otherDesignations, double ra, double declination, String diameterText, double largeDiameter, double smallDiameter, double positionAngle, String objectType, String distance, double mag, String constellation) {
        this.id = id;
        this.name = name;
        this.otherDesignations = otherDesignations;
        this.ra = ra;
        this.declination = declination;
        this.diameterText = diameterText;
        this.largeDiameter = largeDiameter;
        this.smallDiameter = smallDiameter;
        this.positionAngle = positionAngle;
        this.objectType = objectType;
        this.distance = distance;
        this.mag = mag;
        this.constellation = constellation;
    }

    public String toString() {
        return this.id + ". " + this.name;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name.replace("NGC", "NGC ").replace("IC", "IC ");
    }

    public String getConstellation() {
        return this.constellation;
    }

    public String getOtherDesignations() {
        return this.otherDesignations.replace("|", ", ").replace("NGC", "NGC ").replace("IC", "IC ");
    }

    public String getDiameterText() {
        return this.diameterText;
    }

    public String getType() {
        return this.objectType;
    }

    public double getRA() {
        return this.ra;
    }

    public double getDeclination() {
        return this.declination;
    }

    public double getLargeDiameter() {
        return this.largeDiameter;
    }

    public double getSmallDiameter() {
        return this.smallDiameter;
    }

    public double getPositionAngle() {
        return this.positionAngle;
    }

    public double getMag() {
        return this.mag;
    }

    public String getDistance() {
        return this.distance;
    }
}
