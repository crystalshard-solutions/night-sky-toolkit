package com.crystalshard.tables;

import java.util.Calendar;

public class Earth {
    public static NutationDeltas getNutationT(double T) {
        double sunMEL = Sun.getSolarMELT(T);
        double moonMEL = Moon.getMoonMELT(T);
        double moonAscNode = Moon.getMoonAscendingNodeT(T);
        NutationDeltas nutation = new NutationDeltas();
        nutation.longitude = ((((-17.2d * MathExt.sin(moonAscNode)) - (1.32d * MathExt.sin(2.0d * sunMEL))) - (0.23d * MathExt.sin(2.0d * moonMEL))) + (0.21d * MathExt.sin(2.0d * moonAscNode))) / 3600.0d;
        nutation.obliquity = ((((9.2d * MathExt.cos(moonAscNode)) + (0.57d * MathExt.cos(2.0d * sunMEL))) + (0.1d * MathExt.cos(2.0d * moonMEL))) - (0.09d * MathExt.cos(2.0d * moonAscNode))) / 3600.0d;
        return nutation;
    }

    public static NutationDeltas getNutation(Calendar date) {
        return getNutationT(DateTime.getTFromUT(date));
    }

    public static double getEclipticObliquityT(double T) {
        return 23.43929167d - ((((46.815d * T) + ((5.9E-4d * T) * T)) - (((0.001813d * T) * T) * T)) / 3600.0d);
    }

    public static double getEclipticObliquity(Calendar date) {
        return getEclipticObliquityT(DateTime.getTFromUT(date));
    }

    public static double getAtmosphericExtinctionMagnitudes(double altitude) {
        return 0.2d / MathExt.cos(altitude);
    }
}
