package com.crystalshard.tables;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Satellites {
    public static double getMeanLongitude(double meanAnomaly, double perigeeLong) {
        return meanAnomaly + perigeeLong;
    }

    public static Calendar getPerihelionDate(Calendar meanAnomalyEpoch, double meanAnomaly, double orbitalPeriod) {
        Calendar perihelionDate = new GregorianCalendar();
        perihelionDate.setTimeInMillis(Math.round(((double) meanAnomalyEpoch.getTimeInMillis()) - ((((meanAnomaly * orbitalPeriod) * 86000.0d) * 1000.0d) / 360.0d)));
        return perihelionDate;
    }

    public static double getMagnitude(double range) {
        return 4.0d + (5.0d * MathExt.log10(range / 1000.0d));
    }

    public static double getMagnitude(double range, double sunEarthAngle) {
        return (4.0d + (5.0d * MathExt.log10(range / 1000.0d))) - (2.5d * MathExt.log10(MathExt.sin(sunEarthAngle) + ((3.141592653589793d - MathExt.degToRad(sunEarthAngle)) * MathExt.cos(sunEarthAngle))));
    }
}
