package com.crystalshard.tables;

import java.util.Calendar;

public class Sun {
    public static double getSolarMELT(double T) {
        return MathExt.putIn360Deg(((((280.4664567d + (36000.76982779d * T)) + ((3.032028E-4d * T) * T)) + (((T * T) * T) / 49931.0d)) - ((((T * T) * T) * T) / 15299.0d)) - (((((T * T) * T) * T) * T) / 1988000.0d));
    }

    public static double getSolarMEL(Calendar date) {
        return getSolarMELT(DateTime.getTFromUT(date));
    }

    public static double getSunEarthEccT(double T) {
        return (0.016708617d - (4.2037E-5d * T)) - ((1.236E-7d * T) * T);
    }

    public static double getSunEarthEcc(Calendar date) {
        return getSunEarthEccT(DateTime.getTFromUT(date));
    }

    public static double getSunMeanAnomalyT(double T) {
        return MathExt.putIn360Deg(((357.5291d + (35999.0503d * T)) - ((1.559E-4d * T) * T)) - (((4.8E-7d * T) * T) * T));
    }

    public static double getSunMeanAnomaly(Calendar date) {
        return getSunMeanAnomalyT(DateTime.getTFromUT(date));
    }

    public static double getSunEquationOfCenter(double T, double meanAnomaly) {
        return (((1.9146d - (0.004817d * T)) - ((1.4E-5d * T) * T)) * MathExt.sin(meanAnomaly)) + ((0.019993d - (1.01E-4d * T)) * MathExt.sin(2.0d * meanAnomaly)) + (2.9E-4d * MathExt.sin(3.0d * meanAnomaly));
    }

    public static double getSunTrueLongitude(double MEL, double center) {
        return MEL + center;
    }

    public static double getSunTrueAnomaly(double meanAnomaly, double center) {
        return meanAnomaly + center;
    }

    public static EclipticCoordinate getTrueEclSunPosT(double T) {
        double MEL = getSolarMELT(T);
        double C = getSunEquationOfCenter(T, getSunMeanAnomalyT(T));
        EclipticCoordinate sunPos = new EclipticCoordinate();
        sunPos.longitude = MathExt.putIn360Deg(MEL + C);
        sunPos.latitude = 0.0d;
        return sunPos;
    }

    public static EclipticCoordinate getTrueEclSunPos(Calendar date) {
        return getTrueEclSunPosT(DateTime.getTFromUT(date));
    }

    public static EquatorialCoordinate getApparentSunPos(Calendar date) {
        double T = DateTime.getTFromUT(date);
        double obliquity = Earth.getEclipticObliquityT(T);
        NutationDeltas nutationDeltas = Earth.getNutationT(T);
        EclipticCoordinate sunPos = getTrueEclSunPosT(T);
        sunPos.longitude += nutationDeltas.longitude;
        sunPos.longitude = MathExt.putIn360Deg(sunPos.longitude);
        return Coordinate.convertEclToEqu(nutationDeltas.obliquity + obliquity, sunPos);
    }

    public static double getSunDistance(Calendar date) {
        double T = DateTime.getTFromUT(date);
        double MEL = getSolarMELT(T);
        double ecc = getSunEarthEccT(T);
        return (1.000001018d * (1.0d - (ecc * ecc))) / (1.0d + (MathExt.cos(getSunMeanAnomalyT(T) + getSunEquationOfCenter(T, MEL)) * ecc));
    }

    public static double getSunAngDiam(Calendar date) {
        return Constant.SOLAR_ANGULARDIAMETER / getSunDistance(date);
    }

    public static double getSolarElong(Calendar date, Calendar epoch, double PRA, double PDecl) {
        return 0.0d;
    }

    public static int getCRN(Calendar date) {
        return (int) Math.floor(1690.0d + ((DateTime.getJulianDay(date) - 2444235.34d) / 27.2753d));
    }
}
