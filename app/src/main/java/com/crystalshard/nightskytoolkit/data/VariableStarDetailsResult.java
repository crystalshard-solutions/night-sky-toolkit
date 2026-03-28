package com.crystalshard.nightskytoolkit.data;

import com.crystalshard.tables.VariableStars;

public class VariableStarDetailsResult {
    private double declination;
    private String epochMax;
    private String id;
    private String magMax;
    private String magMin1;
    private String magMin2;
    private String name;
    private String outburstYear;
    private String period;
    private String photometricSystem;
    private double ra;
    private String risingTime;
    private String spectralType;
    private String variableType;

    public VariableStarDetailsResult() {
    }

    public VariableStarDetailsResult(String id, String name, double ra, double declination, String magMax, String magMin1, String magMin2, String period, String variableType, String spectralType, String epochMax, String outburstYear, String risingTime, String photometricSystem) {
        this.id = id;
        this.name = name;
        this.ra = ra;
        this.declination = declination;
        this.magMax = magMax;
        this.magMin1 = magMin1;
        this.magMin2 = magMin2;
        this.period = period;
        this.variableType = variableType;
        this.spectralType = spectralType;
        this.epochMax = epochMax;
        this.outburstYear = outburstYear;
        this.risingTime = risingTime;
        this.photometricSystem = photometricSystem;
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

    public double getRA() {
        return this.ra;
    }

    public double getDeclination() {
        return this.declination;
    }

    public String getMagnitudeMax() {
        return this.magMax.trim();
    }

    public String getMagnitudeMin1() {
        return this.magMin1.trim();
    }

    public String getMagnitudeMin2() {
        return this.magMin2.trim();
    }

    public String getCombinedMagnitude() {
        String mag;
        if (getMagnitudeMax().length() == 0) {
            mag = "?-";
        } else {
            mag = getMagnitudeMax() + "-";
        }
        if (getMagnitudeMin1().length() == 0) {
            return mag + "?";
        }
        String mag2 = mag + getMagnitudeMin1();
        if (getMagnitudeMin2().length() != 0) {
            return mag2 + "," + getMagnitudeMin2();
        }
        return mag2;
    }

    public String getSpectralType() {
        return this.spectralType.trim();
    }

    public String getEpochMax() {
        return this.epochMax.trim();
    }

    public String getOutburstYear() {
        return this.outburstYear.trim();
    }

    public String getRisingTime() {
        return this.risingTime.trim();
    }

    public String getPhotometricSystem() {
        return this.photometricSystem.trim();
    }

    public String getPeriod() {
        return this.period.trim();
    }

    public String getVariableType() {
        String[] types = this.variableType.trim().replace(":", "").split("\\+");
        String fullType = "";
        for (String str : types) {
            String t = VariableStars.getVariableType(str);
            if (fullType.length() == 0) {
                fullType = t;
            } else if (!fullType.contains(t)) {
                fullType = fullType + "," + t;
            }
        }
        return fullType;
    }

    public String getVariableClass() {
        String[] types = this.variableType.trim().replace(":", "").split("\\+");
        String fullType = "";
        for (String str : types) {
            String t = VariableStars.getVariableClass(str);
            if (fullType.length() == 0) {
                fullType = t;
            } else if (!fullType.contains(t)) {
                fullType = fullType + "," + t;
            }
        }
        return fullType;
    }
}
