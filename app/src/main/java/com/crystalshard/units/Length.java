package com.crystalshard.units;

import com.crystalshard.tables.Constant;

public class Length {
    public static double KMToMiles(double val) {
        return 0.62137d * val;
    }

    public static double MilesToKM(double val) {
        return val / 0.62137d;
    }

    public static double FeetToMeters(double val) {
        return val / 3.2808d;
    }

    public static double MetersToFeet(double val) {
        return 3.2808d * val;
    }

    public static double MetersToMiles(double val) {
        return 6.21371E-4d * val;
    }

    public static double MilesToMeters(double val) {
        return val / 6.21371E-4d;
    }

    public static double AUToMeters(double val) {
        return Constant.AU * val;
    }

    public static double MetersToAU(double val) {
        return val / Constant.AU;
    }

    public static double MetersToKM(double val) {
        return val / 1000.0d;
    }

    public static double KMToMeters(double val) {
        return 1000.0d * val;
    }

    public static double ParsecToLightyear(double val) {
        return 3.26163344d * val;
    }

    public static double MetersToMM(double val) {
        return 1000.0d * val;
    }

    public static double MMToMeters(double val) {
        return val / 1000.0d;
    }

    public static double MetersToNM(double val) {
        return 1.0E9d * val;
    }

    public static double NMToMeters(double val) {
        return val / 1.0E9d;
    }
}
