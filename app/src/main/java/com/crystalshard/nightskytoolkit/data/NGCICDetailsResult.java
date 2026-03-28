package com.crystalshard.nightskytoolkit.data;

import android.content.Context;
import com.crystalshard.tables.NGCIC;

public class NGCICDetailsResult {
    private double BV;
    private double bMag;
    private String constellation;
    private double declination;
    private String id;
    private double largeDiameter;
    private String name;
    private String objectType;
    private String otherDesignations;
    private double positionAngle;
    private double ra;
    private double redshift;
    private double redshiftDistance;
    private double smallDiameter;
    private double surfaceBrightness;
    private double vMag;

    public NGCICDetailsResult() {
    }

    public NGCICDetailsResult(String id, String name, String otherDesignations, double ra, double declination, double surfaceBrightness, double largeDiameter, double smallDiameter, double positionAngle, String objectType, String constellation, double redshift, double redshiftDistance, double bMag, double vMag, double BV) {
        this.id = id;
        this.name = name;
        this.otherDesignations = otherDesignations;
        this.ra = ra;
        this.declination = declination;
        this.surfaceBrightness = surfaceBrightness;
        this.largeDiameter = largeDiameter;
        this.smallDiameter = smallDiameter;
        this.positionAngle = positionAngle;
        this.objectType = objectType;
        this.constellation = constellation;
        this.redshift = redshift;
        this.redshiftDistance = redshiftDistance;
        this.bMag = bMag;
        this.vMag = vMag;
        this.BV = BV;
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

    public String getOtherDesignations() {
        return this.otherDesignations.replace("|", ",").replace(",", ", ").replace("PGC", "PGC ").replace("KCPG", "KCPG ").replace("UCG", "UCG ").replace("CGCG", "CGCG ").replace("IRAS", "IRAS ").replace("UGC", "UGC ").replace("M", "M ").replace("VV", "VV ").replace("KARA", "KARA ").replace("Arp", "Arp ").replace("M CG", "MCG ").replace("M K", "MK ");
    }

    public String getConstellation() {
        return this.constellation;
    }

    public String getType() {
        return this.objectType;
    }

    public String getTypeDescription(Context context) {
        String[] types = getType().trim().split("\\+");
        String description = "";
        for (String str : types) {
            String t = NGCIC.getObjectType(context, str);
            if (description.length() == 0) {
                description = t;
            } else if (!description.contains(t)) {
                description = description + "," + t;
            }
        }
        return description;
    }

    public double getRA() {
        return this.ra;
    }

    public double getDeclination() {
        return this.declination;
    }

    public double getSurfaceBrightness() {
        return this.surfaceBrightness;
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

    public double getBMag() {
        return this.bMag;
    }

    public double getVMag() {
        return this.vMag;
    }

    public double getBV() {
        return this.BV;
    }

    public double getRedshift() {
        return this.redshift;
    }

    public double getRedshiftDistance() {
        return this.redshiftDistance;
    }
}
