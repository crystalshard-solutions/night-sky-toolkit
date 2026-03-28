package com.crystalshard.nightskytoolkit.data;

import com.crystalshard.tables.VariableStars;

/* JADX INFO: loaded from: classes.dex */
public class VariableStarSearchResult {
    private String id;
    private String magMax;
    private String magMin1;
    private String magMin2;
    private String name;
    private String variableType;

    public VariableStarSearchResult() {
    }

    public VariableStarSearchResult(String id, String name, String magMax, String magMin1, String magMin2, String variableType) {
        this.id = id;
        this.name = name;
        this.magMax = magMax;
        this.magMin1 = magMin1;
        this.magMin2 = magMin2;
        this.variableType = variableType;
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
