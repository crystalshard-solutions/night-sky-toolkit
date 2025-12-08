package com.crystalshard.tables;

import java.util.Calendar;

public class JupitersMoons {
    public static double[] getCorrectedMoonAngles(double[] angles, double d, double distance) {
        double G = 331.18d + (50.310482d * (d - (distance / 173.0d)));
        double H = 87.4d + (21.569231d * (d - (distance / 173.0d)));
        angles[0] = angles[0] + (0.473d * MathExt.sin(2.0d * (angles[0] - angles[1])));
        angles[1] = angles[1] + (1.065d * MathExt.sin(2.0d * (angles[1] - angles[2])));
        angles[2] = angles[2] + (0.165d * MathExt.sin(G));
        angles[3] = angles[3] + (0.841d * MathExt.sin(H));
        return angles;
    }

    public static double[] getMoonAngles(double d, double distance, double phi, double B) {
        double[] angles = {((163.8067d + (203.4058643d * (d - (distance / 173.0d)))) + phi) - B, ((358.4108d + (101.2916334d * (d - (distance / 173.0d)))) + phi) - B, ((5.7129d + (50.2345179d * (d - (distance / 173.0d)))) + phi) - B, ((224.8151d + (21.4879801d * (d - (distance / 173.0d)))) + phi) - B};
        return angles;
    }

    public static double[] getMoonAnglesDate(Calendar utcDate) {
        double d = DateTime.getJ2000FromUT(utcDate);
        double jupiterMeanAnomaly = Planets.getMeanAnomalyWithDate(utcDate, PlanetEnum.Jupiter);
        double earthMeanAnomaly = Planets.getMeanAnomalyWithDate(utcDate, PlanetEnum.Earth);
        double J = earthMeanAnomaly - jupiterMeanAnomaly;
        double distance = Planets.getDistanceToEarth(utcDate, PlanetEnum.Jupiter);
        double A = (1.915d * MathExt.sin(earthMeanAnomaly)) + (0.02d * MathExt.sin(2.0d * earthMeanAnomaly));
        double B = (5.555d * MathExt.sin(jupiterMeanAnomaly)) + (0.168d * MathExt.sin(2.0d * jupiterMeanAnomaly));
        double K = (J + A) - B;
        HeliocentricPosition earthPos = Planets.getHeliocentricPos(utcDate, PlanetEnum.Earth);
        double phi = MathExt.asin((earthPos.radius / distance) * MathExt.sin(K));
        return getMoonAngles(d, distance, phi, B);
    }

    public static double[] getMoonDistances(double[] angles, double d, double distance) {
        double G = 331.18d + (50.310482d * (d - (distance / 173.0d)));
        double H = 87.4d + (21.569231d * (d - (distance / 173.0d)));
        double[] distances = {5.9073d - (0.244d * MathExt.cos(2.0d * (angles[0] - angles[2]))), 9.3991d - (0.0882d * MathExt.cos(2.0d * (angles[2] - angles[3]))), 14.9924d - (0.216d * MathExt.cos(G)), 26.3699d - (0.1935d * MathExt.cos(H))};
        return distances;
    }

    public static double[] getMoonDistancesDate(Calendar utcDate, double[] angles) {
        double d = DateTime.getJ2000FromUT(utcDate);
        double distance = Planets.getDistanceToEarth(utcDate, PlanetEnum.Jupiter);
        return getMoonDistances(angles, d, distance);
    }

    public static Point[] getMoonRectPositions(Calendar utcDate) {
        double d = DateTime.getJ2000FromUT(utcDate);
        double jupiterMeanAnomaly = Planets.getMeanAnomalyWithDate(utcDate, PlanetEnum.Jupiter);
        double earthMeanAnomaly = Planets.getMeanAnomalyWithDate(utcDate, PlanetEnum.Earth);
        HeliocentricPosition earthPos = Planets.getHeliocentricPos(utcDate, PlanetEnum.Earth);
        HeliocentricPosition jupiterPos = Planets.getHeliocentricPos(utcDate, PlanetEnum.Jupiter);
        double J = MathExt.putIn360Deg(earthPos.longitude) - MathExt.putIn360Deg(jupiterPos.longitude);
        double J2 = MathExt.putIn360Deg(J);
        double distance = Planets.getDistanceToEarth(utcDate, PlanetEnum.Jupiter);
        double A = (1.915d * MathExt.sin(earthMeanAnomaly)) + (0.02d * MathExt.sin(2.0d * earthMeanAnomaly));
        double B = (5.555d * MathExt.sin(jupiterMeanAnomaly)) + (0.168d * MathExt.sin(2.0d * jupiterMeanAnomaly));
        double K = (J2 + A) - B;
        double phi = MathExt.asin((earthPos.radius / distance) * MathExt.sin(K));
        double DS = 3.12d * MathExt.sin(jupiterPos.longitude + 42.8d);
        double DE = (DS - ((2.22d * MathExt.sin(phi)) * MathExt.cos(jupiterPos.longitude + 22.0d))) - (1.3d * (((jupiterPos.radius - distance) / distance) * MathExt.sin(jupiterPos.longitude - 100.5d)));
        double[] angles = getMoonAngles(d, distance, phi, B);
        double[] distances = getMoonDistances(angles, d, distance);
        Point[] positions = new Point[4];
        for (int i = 0; i < angles.length; i++) {
            positions[i] = new Point(distances[i] * MathExt.sin(angles[i]), (-1.0d) * distances[i] * MathExt.cos(angles[i]) * MathExt.sin(DE));
        }
        return positions;
    }
}