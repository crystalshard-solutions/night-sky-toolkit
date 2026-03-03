package com.crystalshard.tables;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class NEA {
    public static double getMeanLongitude(double meanAnomaly, double perihelionLong) {
        return meanAnomaly + perihelionLong;
    }

    public static Calendar getPerihelionDate(Calendar meanAnomalyEpoch, double meanAnomaly, double orbitalPeriod) {
        double time = meanAnomalyEpoch.getTimeInMillis();
        double perihelionMilli = time - ((((meanAnomaly * orbitalPeriod) * 86000.0d) * 1000.0d) / 360.0d);
        Calendar perihelionDate = new GregorianCalendar();
        perihelionDate.setTimeInMillis(Math.round(perihelionMilli));
        return perihelionDate;
    }

    public static double getMeanAnomaly(Calendar date, Calendar perihelionDate, double orbitalPeriod) {
        double time = date.getTimeInMillis();
        double perihelionMilli = perihelionDate.getTimeInMillis();
        double meanAnomaly = (360.0d * (time - perihelionMilli)) / ((86000.0d * orbitalPeriod) * 1000.0d);
        return meanAnomaly;
    }

    public static double getEccentricAnomaly(Calendar date, Calendar perihelionDate, double orbitalPeriod, double eccentricity) {
        double eccAnomaly;
        double meanAnomaly = MathExt.degToRad(getMeanAnomaly(date, perihelionDate, orbitalPeriod));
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
        return MathExt.radToDeg(eccAnomaly);
    }

    public static double getEccentricAnomaly(double eccentricity, double meanAnomaly) {
        double eccAnomaly;
        double delta = Math.pow(10.0d, -30.0d);
        double meanAnomaly2 = MathExt.degToRad(meanAnomaly);
        if (eccentricity < 0.8d) {
            eccAnomaly = meanAnomaly2;
        } else {
            eccAnomaly = 180.0d;
        }
        double f = (eccAnomaly - (Math.sin(meanAnomaly2) * eccentricity)) - meanAnomaly2;
        for (int i = 0; Math.abs(f) > delta && i < 200; i++) {
            eccAnomaly -= f / (1.0d - (Math.cos(eccAnomaly) * eccentricity));
            f = (eccAnomaly - (Math.sin(eccAnomaly) * eccentricity)) - meanAnomaly2;
        }
        return MathExt.radToDeg(eccAnomaly);
    }

    public static double getTrueAnomaly(double eccentricity, double eccentricAnomaly) {
        double val = Math.sqrt((1.0d - eccentricity) / (1.0d + eccentricity)) * MathExt.tan(eccentricAnomaly / 2.0d);
        double trueAnomaly = 2.0d * MathExt.atan(val);
        return trueAnomaly;
    }

    public static double getTrueAnomaly(Calendar date, Calendar perihelionDate, double orbitalPeriod, double eccentricity) {
        double val = Math.sqrt((1.0d - eccentricity) / (1.0d + eccentricity)) * MathExt.tan(getEccentricAnomaly(date, perihelionDate, orbitalPeriod, eccentricity) / 2.0d);
        double trueAnomaly = 2.0d * MathExt.atan(val);
        return trueAnomaly;
    }

    public static double getOrbitRadius(Calendar date, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis) {
        double a = 1.0d - (eccentricity * eccentricity);
        double b = 1.0d + (MathExt.cos(getTrueAnomaly(date, perihelionDate, orbitalPeriod, eccentricity)) * eccentricity);
        double radius = semiMajorAxis * (a / b);
        return radius;
    }

    public static EclipticCoordinate getEclipticPosition(Calendar date, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis, double ascendingNode, double perihelionLongitude, double inclination) {
        double radiusComet = getOrbitRadius(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis);
        double trueAnomalyComet = getTrueAnomaly(date, perihelionDate, orbitalPeriod, eccentricity);
        double meanAnomalyEarth = Planets.getMeanAnomalyWithDate(date, PlanetEnum.Earth);
        double trueAnomalyEarth = getTrueAnomaly(0.01671022d, getEccentricAnomaly(0.01671022d, meanAnomalyEarth));
        HeliocentricPosition earthPos = Planets.getHeliocentricPos(date, PlanetEnum.Earth);
        double xComet = radiusComet * ((MathExt.cos(ascendingNode) * MathExt.cos(perihelionLongitude + trueAnomalyComet)) - ((MathExt.sin(ascendingNode) * MathExt.sin(perihelionLongitude + trueAnomalyComet)) * MathExt.cos(inclination)));
        double yComet = radiusComet * ((MathExt.sin(ascendingNode) * MathExt.cos(perihelionLongitude + trueAnomalyComet)) - ((MathExt.cos(ascendingNode) * MathExt.sin(perihelionLongitude + trueAnomalyComet)) * MathExt.cos(inclination)));
        double zComet = radiusComet * MathExt.sin(perihelionLongitude + trueAnomalyComet) * MathExt.sin(inclination);
        double xEarth = earthPos.radius * ((MathExt.cos(0.0d) * MathExt.cos(102.93768193d + trueAnomalyEarth)) - ((MathExt.sin(0.0d) * MathExt.sin(102.93768193d + trueAnomalyEarth)) * MathExt.cos(0.0d)));
        double yEarth = earthPos.radius * ((MathExt.sin(0.0d) * MathExt.cos(102.93768193d + trueAnomalyEarth)) - ((MathExt.cos(0.0d) * MathExt.sin(102.93768193d + trueAnomalyEarth)) * MathExt.cos(0.0d)));
        double zEarth = earthPos.radius * MathExt.sin(102.93768193d + trueAnomalyEarth) * MathExt.sin(0.0d);
        double xPos = xComet - xEarth;
        double yPos = yComet - yEarth;
        double zPos = zComet - zEarth;
        EclipticCoordinate eclPos = new EclipticCoordinate();
        eclPos.longitude = MathExt.atan(yPos / xPos);
        eclPos.longitude = MathExt.tanQuadrant(xPos, yPos, eclPos.longitude);
        eclPos.longitude = MathExt.putIn360Deg(eclPos.longitude);
        eclPos.latitude = MathExt.atan(zPos / Math.sqrt((xPos * xPos) + (yPos * yPos)));
        eclPos.latitude = MathExt.tanQuadrant(Math.sqrt((xPos * xPos) + (yPos * yPos)), zPos, eclPos.latitude);
        eclPos.latitude = MathExt.putInPlusMinus180Deg(eclPos.latitude);
        return eclPos;
    }

    public static EquatorialCoordinate getApparentEquPos(Calendar date, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis, double ascendingNode, double perihelionLongitude, double inclination) {
        double T = DateTime.getTFromUT(date);
        double oblique = Earth.getEclipticObliquityT(T);
        NutationDeltas nutationDeltas = Earth.getNutationT(T);
        return Coordinate.convertEclToEqu(nutationDeltas.obliquity + oblique, getEclipticPosition(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination));
    }

    public static double getDistanceToEarth(Calendar date, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis, double ascendingNode, double perihelionLongitude, double inclination) {
        double radiusComet = getOrbitRadius(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis);
        double trueAnomalyComet = getTrueAnomaly(date, perihelionDate, orbitalPeriod, eccentricity);
        double meanAnomalyEarth = Planets.getMeanAnomalyWithDate(date, PlanetEnum.Earth);
        double trueAnomalyEarth = getTrueAnomaly(0.01671022d, getEccentricAnomaly(0.01671022d, meanAnomalyEarth));
        HeliocentricPosition earthPos = Planets.getHeliocentricPos(date, PlanetEnum.Earth);
        double xComet = radiusComet * ((MathExt.cos(ascendingNode) * MathExt.cos(perihelionLongitude + trueAnomalyComet)) - ((MathExt.sin(ascendingNode) * MathExt.sin(perihelionLongitude + trueAnomalyComet)) * MathExt.cos(inclination)));
        double yComet = radiusComet * ((MathExt.sin(ascendingNode) * MathExt.cos(perihelionLongitude + trueAnomalyComet)) - ((MathExt.cos(ascendingNode) * MathExt.sin(perihelionLongitude + trueAnomalyComet)) * MathExt.cos(inclination)));
        double zComet = radiusComet * MathExt.sin(perihelionLongitude + trueAnomalyComet) * MathExt.sin(inclination);
        double xEarth = earthPos.radius * ((MathExt.cos(0.0d) * MathExt.cos(102.93768193d + trueAnomalyEarth)) - ((MathExt.sin(0.0d) * MathExt.sin(102.93768193d + trueAnomalyEarth)) * MathExt.cos(0.0d)));
        double yEarth = earthPos.radius * ((MathExt.sin(0.0d) * MathExt.cos(102.93768193d + trueAnomalyEarth)) - ((MathExt.cos(0.0d) * MathExt.sin(102.93768193d + trueAnomalyEarth)) * MathExt.cos(0.0d)));
        double zEarth = earthPos.radius * MathExt.sin(102.93768193d + trueAnomalyEarth) * MathExt.sin(0.0d);
        double xPos = xComet - xEarth;
        double yPos = yComet - yEarth;
        double zPos = zComet - zEarth;
        double distance = Math.sqrt((xPos * xPos) + (yPos * yPos) + (zPos * zPos));
        return distance;
    }

    public static String getRise(Calendar ut, double timezone, double longitude, double latitude, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis, double ascendingNode, double perihelionLongitude, double inclination) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        date.add(6, 2);
        EquatorialCoordinate equCoord3 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        return General.calcRising(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3, -0.5667d);
    }

    public static String getTransit(Calendar ut, double timezone, double longitude, double latitude, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis, double ascendingNode, double perihelionLongitude, double inclination) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        date.add(6, 2);
        EquatorialCoordinate equCoord3 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        return General.calcTransit(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3);
    }

    public static String getSet(Calendar ut, double timezone, double longitude, double latitude, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis, double ascendingNode, double perihelionLongitude, double inclination) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        date.add(6, 2);
        EquatorialCoordinate equCoord3 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        return General.calcSetting(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3, -0.5667d);
    }

    public static double getApparentMagnitude(Calendar date, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis, double ascendingNode, double perihelionLongitude, double inclination, double absoluteMagnitude, double slopeParameter) {
        double distanceToEarth = getDistanceToEarth(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        double distanceToSun = getOrbitRadius(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis);
        double mag = (5.0d * MathExt.log10(distanceToEarth)) + absoluteMagnitude + (2.5d * slopeParameter * MathExt.log10(distanceToSun));
        return mag;
    }
}
