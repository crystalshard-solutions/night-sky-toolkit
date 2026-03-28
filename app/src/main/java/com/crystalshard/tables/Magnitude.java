package com.crystalshard.tables;

public class Magnitude {
    public static double getVisualMag(double distance, double absoluteMag) {
        double mag = (absoluteMag - 5.0d) + (MathExt.log10(distance / Constant.PARSEC) * 5.0d);
        return mag;
    }

    public static double getDistance(double visualMag, double absoluteMag) {
        double distance = Math.pow(10.0d, ((visualMag - absoluteMag) + 5.0d) / 5.0d);
        return distance * Constant.PARSEC;
    }

    public static double getAbsoluteMag(double distance, double visualMag) {
        double mag = (visualMag + 5.0d) - (MathExt.log10(distance / Constant.PARSEC) * 5.0d);
        return mag;
    }

    public static double getBrightMag(double dimMag, double ratio) {
        double magDiff = 2.5d * MathExt.log10(ratio);
        return dimMag - magDiff;
    }

    public static double getDimMag(double ratio, double brightMag) {
        double magDiff = 2.5d * MathExt.log10(ratio);
        return brightMag + magDiff;
    }

    public static double getBrightnessRatio(double dimMag, double brightMag) {
        double x = 0.4d * (dimMag - brightMag);
        double ratio = Math.pow(10.0d, x);
        return ratio;
    }

    public static double getCombinedMag(double[] mags) {
        double x = 0.0d;
        for (double d : mags) {
            x += Math.pow(10.0d, (-0.4d) * d);
        }
        double combinedMag = (-2.5d) * MathExt.log10(x);
        return combinedMag;
    }
}
