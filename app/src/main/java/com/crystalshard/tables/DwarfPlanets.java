package com.crystalshard.tables;
import java.util.Calendar;

public class DwarfPlanets {
    private static DwarfPlanetConstants planetConstants = new DwarfPlanetConstants();

    public static double getMeanLongitude(double meanAnomaly, double perihelionLong) {
        return meanAnomaly + perihelionLong;
    }

    public static double getPerihelionDateInMillis(DwarfPlanetEnum planet) {
        double timediff = (((planetConstants.planets[planet.ordinal()].meanAnomaly * planetConstants.planets[planet.ordinal()].orbitalPeriod) * 86000.0d) * 1000.0d) / 360.0d;
        double periDate = planetConstants.planets[planet.ordinal()].epoch.getTimeInMillis() - timediff;
        return periDate;
    }

    public static double getMeanAnomaly(Calendar date, DwarfPlanetEnum planet) {
        double time = date.getTimeInMillis();
        double meanAnomaly = (360.0d * (time - getPerihelionDateInMillis(planet))) / ((planetConstants.planets[planet.ordinal()].orbitalPeriod * 86000.0d) * 1000.0d);
        return meanAnomaly;
    }

    public static double getEccentricAnomaly(Calendar date, DwarfPlanetEnum planet) {
        double eccAnomaly;
        double meanAnomaly = MathExt.degToRad(getMeanAnomaly(date, planet));
        double eccentricity = planetConstants.planets[planet.ordinal()].eccentricity;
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

    public static double getTrueAnomaly(Calendar date, DwarfPlanetEnum planet) {
        double val = Math.sqrt((1.0d - planetConstants.planets[planet.ordinal()].eccentricity) / (planetConstants.planets[planet.ordinal()].eccentricity + 1.0d)) * MathExt.tan(getEccentricAnomaly(date, planet) / 2.0d);
        double trueAnomaly = 2.0d * MathExt.atan(val);
        return trueAnomaly;
    }

    public static double getOrbitRadius(Calendar date, DwarfPlanetEnum planet) {
        double a = 1.0d - (planetConstants.planets[planet.ordinal()].eccentricity * planetConstants.planets[planet.ordinal()].eccentricity);
        double b = 1.0d + (planetConstants.planets[planet.ordinal()].eccentricity * MathExt.cos(getTrueAnomaly(date, planet)));
        double radius = planetConstants.planets[planet.ordinal()].semiMajorAxis * (a / b);
        return radius;
    }

    public static EclipticCoordinate getEclipticPosition(Calendar date, DwarfPlanetEnum planet) {
        double radiusPlanet = getOrbitRadius(date, planet);
        double trueAnomalyPlanet = getTrueAnomaly(date, planet);
        double ascendingNodePlanet = planetConstants.planets[planet.ordinal()].ascendingNode;
        double perihelionPlanet = planetConstants.planets[planet.ordinal()].perihelionLongitude;
        double inclinationPlanet = planetConstants.planets[planet.ordinal()].inclination;
        double meanAnomalyEarth = Planets.getMeanAnomalyWithDate(date, PlanetEnum.Earth);
        double trueAnomalyEarth = getTrueAnomaly(0.01671022d, getEccentricAnomaly(0.01671022d, meanAnomalyEarth));
        HeliocentricPosition earthPos = Planets.getHeliocentricPos(date, PlanetEnum.Earth);
        double xPlanet = radiusPlanet * ((MathExt.cos(ascendingNodePlanet) * MathExt.cos(perihelionPlanet + trueAnomalyPlanet)) - ((MathExt.sin(ascendingNodePlanet) * MathExt.sin(perihelionPlanet + trueAnomalyPlanet)) * MathExt.cos(inclinationPlanet)));
        double yPlanet = radiusPlanet * ((MathExt.sin(ascendingNodePlanet) * MathExt.cos(perihelionPlanet + trueAnomalyPlanet)) - ((MathExt.cos(ascendingNodePlanet) * MathExt.sin(perihelionPlanet + trueAnomalyPlanet)) * MathExt.cos(inclinationPlanet)));
        double zPlanet = radiusPlanet * MathExt.sin(perihelionPlanet + trueAnomalyPlanet) * MathExt.sin(inclinationPlanet);
        double xEarth = earthPos.radius * ((MathExt.cos(0.0d) * MathExt.cos(102.93768193d + trueAnomalyEarth)) - ((MathExt.sin(0.0d) * MathExt.sin(102.93768193d + trueAnomalyEarth)) * MathExt.cos(0.0d)));
        double yEarth = earthPos.radius * ((MathExt.sin(0.0d) * MathExt.cos(102.93768193d + trueAnomalyEarth)) - ((MathExt.cos(0.0d) * MathExt.sin(102.93768193d + trueAnomalyEarth)) * MathExt.cos(0.0d)));
        double zEarth = earthPos.radius * MathExt.sin(102.93768193d + trueAnomalyEarth) * MathExt.sin(0.0d);
        double xPos = xPlanet - xEarth;
        double yPos = yPlanet - yEarth;
        double zPos = zPlanet - zEarth;
        EclipticCoordinate eclPos = new EclipticCoordinate();
        eclPos.longitude = MathExt.atan(yPos / xPos);
        eclPos.longitude = MathExt.tanQuadrant(xPos, yPos, eclPos.longitude);
        eclPos.longitude = MathExt.putIn360Deg(eclPos.longitude);
        eclPos.latitude = MathExt.atan(zPos / Math.sqrt((xPos * xPos) + (yPos * yPos)));
        eclPos.latitude = MathExt.tanQuadrant(Math.sqrt((xPos * xPos) + (yPos * yPos)), zPos, eclPos.latitude);
        eclPos.latitude = MathExt.putInPlusMinus180Deg(eclPos.latitude);
        return eclPos;
    }

    public static EquatorialCoordinate getApparentEquPos(Calendar date, DwarfPlanetEnum planet) {
        double T = DateTime.getTFromUT(date);
        double oblique = Earth.getEclipticObliquityT(T);
        NutationDeltas nutationDeltas = Earth.getNutationT(T);
        return Coordinate.convertEclToEqu(nutationDeltas.obliquity + oblique, getEclipticPosition(date, planet));
    }

    public static double getDistanceToEarth(Calendar date, DwarfPlanetEnum planet) {
        double radiusPlanet = getOrbitRadius(date, planet);
        double trueAnomalyPlanet = getTrueAnomaly(date, planet);
        double ascendingNodePlanet = planetConstants.planets[planet.ordinal()].ascendingNode;
        double perihelionPlanet = planetConstants.planets[planet.ordinal()].perihelionLongitude;
        double inclinationPlanet = planetConstants.planets[planet.ordinal()].inclination;
        double meanAnomalyEarth = Planets.getMeanAnomalyWithDate(date, PlanetEnum.Earth);
        double trueAnomalyEarth = getTrueAnomaly(0.01671022d, getEccentricAnomaly(0.01671022d, meanAnomalyEarth));
        HeliocentricPosition earthPos = Planets.getHeliocentricPos(date, PlanetEnum.Earth);
        double xPlanet = radiusPlanet * ((MathExt.cos(ascendingNodePlanet) * MathExt.cos(perihelionPlanet + trueAnomalyPlanet)) - ((MathExt.sin(ascendingNodePlanet) * MathExt.sin(perihelionPlanet + trueAnomalyPlanet)) * MathExt.cos(inclinationPlanet)));
        double yPlanet = radiusPlanet * ((MathExt.sin(ascendingNodePlanet) * MathExt.cos(perihelionPlanet + trueAnomalyPlanet)) - ((MathExt.cos(ascendingNodePlanet) * MathExt.sin(perihelionPlanet + trueAnomalyPlanet)) * MathExt.cos(inclinationPlanet)));
        double zPlanet = radiusPlanet * MathExt.sin(perihelionPlanet + trueAnomalyPlanet) * MathExt.sin(inclinationPlanet);
        double xEarth = earthPos.radius * ((MathExt.cos(0.0d) * MathExt.cos(102.93768193d + trueAnomalyEarth)) - ((MathExt.sin(0.0d) * MathExt.sin(102.93768193d + trueAnomalyEarth)) * MathExt.cos(0.0d)));
        double yEarth = earthPos.radius * ((MathExt.sin(0.0d) * MathExt.cos(102.93768193d + trueAnomalyEarth)) - ((MathExt.cos(0.0d) * MathExt.sin(102.93768193d + trueAnomalyEarth)) * MathExt.cos(0.0d)));
        double zEarth = earthPos.radius * MathExt.sin(102.93768193d + trueAnomalyEarth) * MathExt.sin(0.0d);
        double xPos = xPlanet - xEarth;
        double yPos = yPlanet - yEarth;
        double zPos = zPlanet - zEarth;
        double distance = Math.sqrt((xPos * xPos) + (yPos * yPos) + (zPos * zPos));
        return distance;
    }

    public static String getRise(Calendar ut, double timezone, double longitude, double latitude, DwarfPlanetEnum planet) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentEquPos(date, planet);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = getApparentEquPos(date, planet);
        date.add(6, 2);
        EquatorialCoordinate equCoord3 = getApparentEquPos(date, planet);
        return General.calcRising(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3, -0.5667d);
    }

    public static String getTransit(Calendar ut, double timezone, double longitude, double latitude, DwarfPlanetEnum planet) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentEquPos(date, planet);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = getApparentEquPos(date, planet);
        date.add(6, 2);
        EquatorialCoordinate equCoord3 = getApparentEquPos(date, planet);
        return General.calcTransit(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3);
    }

    public static String getSet(Calendar ut, double timezone, double longitude, double latitude, DwarfPlanetEnum planet) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentEquPos(date, planet);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = getApparentEquPos(date, planet);
        date.add(6, 2);
        EquatorialCoordinate equCoord3 = getApparentEquPos(date, planet);
        return General.calcSetting(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3, -0.5667d);
    }

    public static double getMagnitude(Calendar date, DwarfPlanetEnum planet) {
        double distanceToEarth = getDistanceToEarth(date, planet);
        double distanceToSun = getOrbitRadius(date, planet);
        double mag = planetConstants.planets[planet.ordinal()].absoluteMagnitude + (2.5d * MathExt.log10(distanceToEarth * distanceToEarth * distanceToSun * distanceToSun));
        return mag;
    }

    public static double getAngDiam(Calendar date, DwarfPlanetEnum planet) {
        double distance = getDistanceToEarth(date, planet);
        double angDiam = (planetConstants.planets[planet.ordinal()].angularDiameter / 3600.0d) / distance;
        return angDiam;
    }
}
