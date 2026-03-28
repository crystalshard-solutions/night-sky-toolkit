package com.crystalshard.tables;

public class BinaryStars {
    public static double getEccentricAnomaly(double eccentricity, double meanAnomaly) {
        double eccAnomaly;
        double delta = Math.pow(10.0d, -30.0d);
        if (eccentricity < 0.8d) {
            eccAnomaly = meanAnomaly;
        } else {
            eccAnomaly = 180.0d;
        }
        double f = (eccAnomaly - (Math.sin(meanAnomaly) * eccentricity)) - meanAnomaly;
        for (int i = 0; Math.abs(f) > delta && i < 200; i++) {
            eccAnomaly -= f / (1.0d - (Math.cos(eccAnomaly) * eccentricity));
            f = (eccAnomaly - (Math.sin(eccAnomaly) * eccentricity)) - meanAnomaly;
        }
        return eccAnomaly;
    }

    public static double getApparentAngle(double year, double periastronTime, double revolutionPeriod, double sma, double trueEcc, double inclination, double ascNode, double periastron) {
        double timeSinceEpoch = year - periastronTime;
        double meanAnomaly = (360.0d / revolutionPeriod) * timeSinceEpoch;
        double E = MathExt.radToDeg(getEccentricAnomaly(trueEcc, MathExt.degToRad(MathExt.putIn360Deg(meanAnomaly))));
        double tanV2 = Math.sqrt((1.0d + trueEcc) / (1.0d - trueEcc)) * MathExt.tan(E / 2.0d);
        double V2 = MathExt.atan(tanV2);
        double v = V2 * 2.0d;
        double y = MathExt.sin(v + periastron) * MathExt.cos(inclination);
        double x = MathExt.cos(v + periastron);
        double apparentAngle = MathExt.atan(y / x);
        return MathExt.putIn360Deg(MathExt.tanQuadrant(x, y, apparentAngle) + ascNode);
    }

    public static double getApparentSeparation(double year, double periastronTime, double revolutionPeriod, double sma, double trueEcc, double inclination, double ascNode, double periastron) {
        double timeSinceEpoch = year - periastronTime;
        double meanAnomaly = (360.0d / revolutionPeriod) * timeSinceEpoch;
        double E = MathExt.radToDeg(getEccentricAnomaly(trueEcc, MathExt.degToRad(MathExt.putIn360Deg(meanAnomaly))));
        double distance = sma * (1.0d - (MathExt.cos(E) * trueEcc));
        double tanV2 = Math.sqrt((1.0d + trueEcc) / (1.0d - trueEcc)) * MathExt.tan(E / 2.0d);
        double V2 = MathExt.atan(tanV2);
        double v = V2 * 2.0d;
        double y = MathExt.sin(v + periastron) * MathExt.cos(inclination);
        double x = MathExt.cos(v + periastron);
        double apparentAngle = MathExt.atan(y / x);
        double apparentDistance = (MathExt.cos(v + periastron) * distance) / MathExt.cos((MathExt.tanQuadrant(x, y, apparentAngle) + ascNode) - ascNode);
        return apparentDistance;
    }
}
