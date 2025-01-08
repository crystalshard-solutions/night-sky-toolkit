package com.crystalshard.tables;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

public class Planets {
    private static PlanetConstants planetConstants = new PlanetConstants();

    public static double getSaturnRingTilt(Calendar ut) {
        double T = DateTime.getTFromUT(ut);
        double i = (28.075216d - (0.012998d * T)) + (4.0E-6d * T * T);
        double ascNode = 169.50847d + (1.394681d * T) + (4.12E-4d * T * T);
        HeliocentricPosition saturnPos = getHeliocentricPos(ut, PlanetEnum.Saturn);
        HeliocentricPosition earthPos = getHeliocentricPos(ut, PlanetEnum.Earth);
        double x = ((saturnPos.radius * MathExt.cos(saturnPos.latitude)) * MathExt.cos(saturnPos.longitude)) - ((earthPos.radius * MathExt.cos(earthPos.latitude)) * MathExt.cos(earthPos.longitude));
        double y = ((saturnPos.radius * MathExt.cos(saturnPos.latitude)) * MathExt.sin(saturnPos.longitude)) - ((earthPos.radius * MathExt.cos(earthPos.latitude)) * MathExt.sin(earthPos.longitude));
        double z = (saturnPos.radius * MathExt.sin(saturnPos.latitude)) - (earthPos.radius * MathExt.sin(earthPos.latitude));
        double geoLongitude = MathExt.tanQuadrant(x, y, MathExt.atan(y / x));
        double atan = MathExt.atan(z / Math.sqrt((x * x) + (y * y)));
        double geoLatitude = MathExt.tanQuadrant(z, Math.sqrt((x * x) + (y * y)), geoLongitude);
        return MathExt.atan(((MathExt.sin(i) * MathExt.cos(geoLatitude)) * MathExt.sin(geoLongitude - ascNode)) - (MathExt.cos(i) * MathExt.sin(geoLatitude)));
    }

    public static Calendar getNextGreatRedSpotTransit(Calendar utDate) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(2015, 4, 23);
        double redSpotMeridian = 226.0d + ((double) Math.round(((DateTime.getJulianDay(utDate) - DateTime.getJulianDay(gregorianCalendar)) / 30.0d) * 1.2d));
        double julianDay = DateTime.getJulianDay(utDate);
        double jupiterMean = ((julianDay - 2455636.938d) * 360.0d) / 4332.89709d;
        double equationCentre = 5.55d * MathExt.sin(jupiterMean);
        double angle = (((julianDay - 2451870.628d) * 360.0d) / 398.884d) - equationCentre;
        return DateTime.getDateFromJD(julianDay + ((((360.0d + redSpotMeridian) - (((181.62d + (870.1869147d * julianDay)) + ((((11.0d * MathExt.sin(angle)) + (5.0d * MathExt.cos(angle))) - (1.25d * MathExt.cos(jupiterMean))) - equationCentre)) % 360.0d)) % 360.0d) / 870.1869147d));
    }

    public static List<Calendar> getRedSpotTransitsForDay(Calendar date, double timezone) {
        Calendar spotDate;
        Calendar zoneDate = DateTime.getZoneTime(date, -1.0d * timezone);
        Calendar endDate = (Calendar) zoneDate.clone();
        endDate.add(6, 1);
        List<Calendar> dateList = new ArrayList<>();
        do {
            spotDate = getNextGreatRedSpotTransit(zoneDate);
            zoneDate = (Calendar) spotDate.clone();
            zoneDate.add(10, 1);
            if (spotDate.getTimeInMillis() < endDate.getTimeInMillis()) {
                dateList.add((Calendar) spotDate.clone());
            }
        } while (spotDate.getTimeInMillis() < endDate.getTimeInMillis());
        return dateList;
    }

    public static double getMeanLongitudeT(double T, PlanetEnum planet) {
        return MathExt.putIn360Deg(planetConstants.planets[planet.ordinal()].orbitalElements.meanLongitude[0] + (planetConstants.planets[planet.ordinal()].orbitalElements.meanLongitude[1] * T) + (planetConstants.planets[planet.ordinal()].orbitalElements.meanLongitude[2] * T * T) + (planetConstants.planets[planet.ordinal()].orbitalElements.meanLongitude[3] * T * T * T));
    }

    public static double getMeanLongitude(Calendar date, PlanetEnum planet) {
        return getMeanLongitudeT(DateTime.getTFromUT(date), planet);
    }

    public static double getSemiMajorAxisT(double T, PlanetEnum planet) {
        return planetConstants.planets[planet.ordinal()].orbitalElements.semiMajorAxis[0] + (planetConstants.planets[planet.ordinal()].orbitalElements.semiMajorAxis[1] * T) + (planetConstants.planets[planet.ordinal()].orbitalElements.semiMajorAxis[2] * T * T) + (planetConstants.planets[planet.ordinal()].orbitalElements.semiMajorAxis[3] * T * T * T);
    }

    public static double getSemiMajorAxisfunction(Calendar date, PlanetEnum planet) {
        return getSemiMajorAxisT(DateTime.getTFromUT(date), planet);
    }

    public static double getEccentricityT(double T, PlanetEnum planet) {
        return planetConstants.planets[planet.ordinal()].orbitalElements.eccentricity[0] + (planetConstants.planets[planet.ordinal()].orbitalElements.eccentricity[1] * T) + (planetConstants.planets[planet.ordinal()].orbitalElements.eccentricity[2] * T * T) + (planetConstants.planets[planet.ordinal()].orbitalElements.eccentricity[3] * T * T * T);
    }

    public static double getEccentricity(Calendar date, PlanetEnum planet) {
        return getEccentricityT(DateTime.getTFromUT(date), planet);
    }

    public static double getInclinationT(double T, PlanetEnum planet) {
        return planetConstants.planets[planet.ordinal()].orbitalElements.inclination[0] + (planetConstants.planets[planet.ordinal()].orbitalElements.inclination[1] * T) + (planetConstants.planets[planet.ordinal()].orbitalElements.inclination[2] * T * T) + (planetConstants.planets[planet.ordinal()].orbitalElements.inclination[3] * T * T * T);
    }

    public static double getInclination(Calendar date, PlanetEnum planet) {
        return getInclinationT(DateTime.getTFromUT(date), planet);
    }

    public static double getAscendingNodeT(double T, PlanetEnum planet) {
        return MathExt.putIn360Deg(planetConstants.planets[planet.ordinal()].orbitalElements.ascendingNode[0] + (planetConstants.planets[planet.ordinal()].orbitalElements.ascendingNode[1] * T) + (planetConstants.planets[planet.ordinal()].orbitalElements.ascendingNode[2] * T * T) + (planetConstants.planets[planet.ordinal()].orbitalElements.ascendingNode[3] * T * T * T));
    }

    public static double getAscendingNode(Calendar date, PlanetEnum planet) {
        return getAscendingNodeT(DateTime.getTFromUT(date), planet);
    }

    public static double getPerihelionLongitudeT(double T, PlanetEnum planet) {
        return MathExt.putIn360Deg(planetConstants.planets[planet.ordinal()].orbitalElements.perihelionLongitude[0] + (planetConstants.planets[planet.ordinal()].orbitalElements.perihelionLongitude[1] * T) + (planetConstants.planets[planet.ordinal()].orbitalElements.perihelionLongitude[2] * T * T) + (planetConstants.planets[planet.ordinal()].orbitalElements.perihelionLongitude[3] * T * T * T));
    }

    public static double getPerihelionLongitude(Calendar date, PlanetEnum planet) {
        return getPerihelionLongitudeT(DateTime.getTFromUT(date), planet);
    }

    public static double getMeanAnomaly(double meanLongitude, double perihelionLong) {
        return meanLongitude - perihelionLong;
    }

    public static double getMeanAnomalyWithDate(Calendar date, PlanetEnum planet) {
        double T = DateTime.getTFromUT(date);
        return getMeanAnomaly(getMeanLongitudeT(T, planet), getPerihelionLongitudeT(T, planet));
    }

    public static Calendar getPerihelionDate(Calendar date, PlanetEnum planet) {
        double time = (double) date.getTimeInMillis();
        double meanAnomaly = getMeanAnomalyWithDate(date, planet);
        double orbitalPeriod = planetConstants.planets[planet.ordinal()].orbitalPeriod;
        Calendar perihelionDate = new GregorianCalendar();
        perihelionDate.setTimeInMillis(Math.round((time - ((((meanAnomaly * orbitalPeriod) * 86000.0d) * 1000.0d) / 360.0d)) + (86000.0d * orbitalPeriod * 1000.0d)));
        return perihelionDate;
    }

    public static Calendar getAphelionDate(Calendar date, PlanetEnum planet) {
        double time = (double) date.getTimeInMillis();
        double meanAnomaly = getMeanAnomalyWithDate(date, planet);
        double orbitalPeriod = planetConstants.planets[planet.ordinal()].orbitalPeriod;
        Calendar aphelionDate = new GregorianCalendar();
        aphelionDate.setTimeInMillis(Math.round((time - ((((meanAnomaly * orbitalPeriod) * 86000.0d) * 1000.0d) / 360.0d)) + (((86000.0d * orbitalPeriod) * 1000.0d) / 2.0d)));
        return aphelionDate;
    }

    public static HeliocentricPosition getHeliocentricPos(Calendar date, PlanetEnum planet) {
        double T = DateTime.getTFromUT(date) / 10.0d;
        HeliocentricPosition pos = new HeliocentricPosition();
        for (int i = 0; i < 6; i++) {
            pos.longitude += Math.pow(T, (double) i) * PeriodicTerms.getTermL(planet, i, T);
        }
        pos.longitude = MathExt.radToDeg(pos.longitude);
        pos.longitude = MathExt.putIn360Deg(pos.longitude);
        for (int i2 = 0; i2 < 6; i2++) {
            pos.latitude += Math.pow(T, (double) i2) * PeriodicTerms.getTermB(planet, i2, T);
        }
        pos.latitude = MathExt.radToDeg(pos.latitude);
        for (int i3 = 0; i3 < 6; i3++) {
            pos.radius += Math.pow(T, (double) i3) * PeriodicTerms.getTermR(planet, i3, T);
        }
        return pos;
    }

    public static EclipticCoordinate getEclipticPosition(Calendar date, PlanetEnum planet) {
        HeliocentricPosition planetPos = getHeliocentricPos(date, planet);
        HeliocentricPosition earthPos = getHeliocentricPos(date, PlanetEnum.Earth);
        double x = ((planetPos.radius * MathExt.cos(planetPos.latitude)) * MathExt.cos(planetPos.longitude)) - ((earthPos.radius * MathExt.cos(earthPos.latitude)) * MathExt.cos(earthPos.longitude));
        double y = ((planetPos.radius * MathExt.cos(planetPos.latitude)) * MathExt.sin(planetPos.longitude)) - ((earthPos.radius * MathExt.cos(earthPos.latitude)) * MathExt.sin(earthPos.longitude));
        double z = (planetPos.radius * MathExt.sin(planetPos.latitude)) - (earthPos.radius * MathExt.sin(earthPos.latitude));
        EclipticCoordinate eclPos = new EclipticCoordinate();
        eclPos.longitude = MathExt.atan(y / x);
        eclPos.longitude = MathExt.tanQuadrant(x, y, eclPos.longitude);
        eclPos.longitude = MathExt.putIn360Deg(eclPos.longitude);
        eclPos.latitude = MathExt.atan(z / Math.sqrt((x * x) + (y * y)));
        eclPos.latitude = MathExt.tanQuadrant(Math.sqrt((x * x) + (y * y)), z, eclPos.latitude);
        eclPos.latitude = MathExt.putInPlusMinus180Deg(eclPos.latitude);
        return eclPos;
    }

    public static EquatorialCoordinate getApparentEquPos(Calendar date, PlanetEnum planet) {
        double T = DateTime.getTFromUT(date);
        return Coordinate.convertEclToEqu(Earth.getNutationT(T).obliquity + Earth.getEclipticObliquityT(T), getEclipticPosition(date, planet));
    }

    public static double getDistanceToEarth(Calendar date, PlanetEnum planet) {
        HeliocentricPosition planetPos = getHeliocentricPos(date, planet);
        HeliocentricPosition earthPos = getHeliocentricPos(date, PlanetEnum.Earth);
        double x = ((planetPos.radius * MathExt.cos(planetPos.latitude)) * MathExt.cos(planetPos.longitude)) - ((earthPos.radius * MathExt.cos(earthPos.latitude)) * MathExt.cos(earthPos.longitude));
        double y = ((planetPos.radius * MathExt.cos(planetPos.latitude)) * MathExt.sin(planetPos.longitude)) - ((earthPos.radius * MathExt.cos(earthPos.latitude)) * MathExt.sin(earthPos.longitude));
        double z = (planetPos.radius * MathExt.sin(planetPos.latitude)) - (earthPos.radius * MathExt.sin(earthPos.latitude));
        return Math.sqrt((x * x) + (y * y) + (z * z));
    }

    public static double getPhase(Calendar date, PlanetEnum planet) {
        HeliocentricPosition planetPos = getHeliocentricPos(date, planet);
        HeliocentricPosition earthPos = getHeliocentricPos(date, PlanetEnum.Earth);
        double distance = getDistanceToEarth(date, planet);
        return (((planetPos.radius + distance) * (planetPos.radius + distance)) - (earthPos.radius * earthPos.radius)) / ((4.0d * planetPos.radius) * distance);
    }

    public static double getMagnitude(Calendar date, PlanetEnum planet) {
        HeliocentricPosition planetPos = getHeliocentricPos(date, planet);
        double incl = getInclination(date, planet);
        double distance = getDistanceToEarth(date, planet);
        if (planet == PlanetEnum.Mercury) {
            return 1.16d + (5.0d * MathExt.log10(planetPos.radius * distance)) + (0.02838d * (incl - 50.0d)) + (1.023E-4d * (incl - 50.0d) * (incl - 50.0d));
        }
        if (planet == PlanetEnum.Venus) {
            return -4.0d + (5.0d * MathExt.log10(planetPos.radius * distance)) + (0.01322d * incl) + (4.2471023E-7d * incl * incl * incl);
        }
        if (planet == PlanetEnum.Mars) {
            return -1.3d + (5.0d * MathExt.log10(planetPos.radius * distance)) + (0.01486d * incl);
        }
        if (planet == PlanetEnum.Jupiter) {
            return -8.93d + (5.0d * MathExt.log10(planetPos.radius * distance));
        }
        if (planet == PlanetEnum.Saturn) {
            return -8.68d + (5.0d * MathExt.log10(planetPos.radius * distance));
        }
        if (planet == PlanetEnum.Uranus) {
            return -6.85d + (5.0d * MathExt.log10(planetPos.radius * distance));
        }
        if (planet == PlanetEnum.Neptune) {
            return -7.05d + (5.0d * MathExt.log10(planetPos.radius * distance));
        }
        return 0.0d;
    }

    public static double getAngDiam(Calendar date, PlanetEnum planet) {
        double distance = getDistanceToEarth(date, planet);
        if (planet != PlanetEnum.Earth) {
            return (planetConstants.planets[planet.ordinal()].angularDiameter / 3600.0d) / distance;
        }
        return 0.0d;
    }

    public static String getRise(Calendar ut, double timezone, double longitude, double latitude, PlanetEnum planet) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentEquPos(date, planet);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = getApparentEquPos(date, planet);
        date.add(6, 2);
        return General.calcRising(date, timezone, longitude, latitude, equCoord1, equCoord2, getApparentEquPos(date, planet), -0.5667d);
    }

    public static String getTransit(Calendar ut, double timezone, double longitude, double latitude, PlanetEnum planet) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentEquPos(date, planet);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = getApparentEquPos(date, planet);
        date.add(6, 2);
        return General.calcTransit(date, timezone, longitude, latitude, equCoord1, equCoord2, getApparentEquPos(date, planet));
    }

    public static String getSet(Calendar ut, double timezone, double longitude, double latitude, PlanetEnum planet) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentEquPos(date, planet);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = getApparentEquPos(date, planet);
        date.add(6, 2);
        return General.calcSetting(date, timezone, longitude, latitude, equCoord1, equCoord2, getApparentEquPos(date, planet), -0.5667d);
    }

    public static List<Calendar> getOppositionDates(int year, PlanetEnum planet) {
        List<Calendar> dates = new ArrayList<>();
        double y = ((double) year) - 0.5d;
        double prevK = -9.9999999E7d;
        while (y < ((double) (year + 1))) {
            double k = Math.ceil((((365.2425d * y) + 1721060.0d) - planetConstants.planets[planet.ordinal()].oppositionA) / planetConstants.planets[planet.ordinal()].oppositionB);
            if (prevK == k) {
                y += 0.2d;
            } else {
                prevK = k;
                double JDE = planetConstants.planets[planet.ordinal()].oppositionA + (planetConstants.planets[planet.ordinal()].oppositionB * k);
                PlanetEnum planetEnum = planet;
                double JDE2 = JDE + PeriodicTerms.getOppositionCorrection(planetEnum, (JDE - 2451545.0d) / 36525.0d, planetConstants.planets[planet.ordinal()].oppositionM0 + (planetConstants.planets[planet.ordinal()].oppositionM1 * k));
                if (DateTime.getDateFromJD(JDE2).get(1) == year) {
                    dates.add(DateTime.getDateFromJD(JDE2));
                }
                y += 0.2d;
            }
        }
        return dates;
    }

    public static Calendar getNextOppositionDate(Calendar currentDate, PlanetEnum planet) {
        double y = ((double) currentDate.get(1)) - 0.5d;
        double prevK = -9.9999999E7d;
        while (y < ((double) (currentDate.get(1) + 3))) {
            double k = Math.ceil((((365.2425d * y) + 1721060.0d) - planetConstants.planets[planet.ordinal()].oppositionA) / planetConstants.planets[planet.ordinal()].oppositionB);
            if (prevK == k) {
                y += 0.2d;
            } else {
                prevK = k;
                double JDE = planetConstants.planets[planet.ordinal()].oppositionA + (planetConstants.planets[planet.ordinal()].oppositionB * k);
                PlanetEnum planetEnum = planet;
                Calendar eventDate = DateTime.getDateFromJD(JDE + PeriodicTerms.getOppositionCorrection(planetEnum, (JDE - 2451545.0d) / 36525.0d, planetConstants.planets[planet.ordinal()].oppositionM0 + (planetConstants.planets[planet.ordinal()].oppositionM1 * k)));
                if (eventDate.getTimeInMillis() > currentDate.getTimeInMillis()) {
                    return eventDate;
                }
                y += 0.2d;
            }
        }
        return null;
    }

    public static Calendar getNextConjunctionDate(Calendar currentDate, PlanetEnum planet) {
        double y = ((double) currentDate.get(1)) - 0.5d;
        double prevK = -9.9999999E7d;
        while (y < ((double) (currentDate.get(1) + 3))) {
            double k = Math.ceil((((365.2425d * y) + 1721060.0d) - planetConstants.planets[planet.ordinal()].conjunctionA) / planetConstants.planets[planet.ordinal()].conjunctionB);
            if (prevK == k) {
                y += 0.2d;
            } else {
                prevK = k;
                double JDE = planetConstants.planets[planet.ordinal()].conjunctionA + (planetConstants.planets[planet.ordinal()].conjunctionB * k);
                PlanetEnum planetEnum = planet;
                Calendar eventDate = DateTime.getDateFromJD(JDE + PeriodicTerms.getConjunctionCorrection(planetEnum, (JDE - 2451545.0d) / 36525.0d, planetConstants.planets[planet.ordinal()].conjunctionM0 + (planetConstants.planets[planet.ordinal()].conjunctionM1 * k)));
                if (eventDate.getTimeInMillis() > currentDate.getTimeInMillis()) {
                    return eventDate;
                }
                y += 0.2d;
            }
        }
        return null;
    }

    public static List<Calendar> getConjunctionDates(int year, PlanetEnum planet) {
        List<Calendar> dates = new ArrayList<>();
        double y = ((double) year) - 0.5d;
        double prevK = -9.9999999E7d;
        while (y < ((double) (year + 1))) {
            double k = Math.ceil((((365.2425d * y) + 1721060.0d) - planetConstants.planets[planet.ordinal()].conjunctionA) / planetConstants.planets[planet.ordinal()].conjunctionB);
            if (prevK == k) {
                y += 0.2d;
            } else {
                prevK = k;
                double JDE = planetConstants.planets[planet.ordinal()].conjunctionA + (planetConstants.planets[planet.ordinal()].conjunctionB * k);
                PlanetEnum planetEnum = planet;
                double JDE2 = JDE + PeriodicTerms.getConjunctionCorrection(planetEnum, (JDE - 2451545.0d) / 36525.0d, planetConstants.planets[planet.ordinal()].conjunctionM0 + (planetConstants.planets[planet.ordinal()].conjunctionM1 * k));
                if (DateTime.getDateFromJD(JDE2).get(1) == year) {
                    dates.add(DateTime.getDateFromJD(JDE2));
                }
                y += 0.2d;
            }
        }
        return dates;
    }

    public static List<Elongation> getGreatestEasternElongation(int year, PlanetEnum planet) {
        List<Elongation> dates = new ArrayList<>();
        double y = ((double) year) - 0.5d;
        double prevK = -9.9999999E7d;
        while (y < ((double) year) + 1.5d) {
            double k = Math.ceil((((365.2425d * y) + 1721060.0d) - planetConstants.planets[planet.ordinal()].oppositionA) / planetConstants.planets[planet.ordinal()].oppositionB);
            if (prevK == k) {
                y += 0.2d;
            } else {
                prevK = k;
                double JDE = planetConstants.planets[planet.ordinal()].oppositionA + (planetConstants.planets[planet.ordinal()].oppositionB * k);
                double M = planetConstants.planets[planet.ordinal()].oppositionM0 + (planetConstants.planets[planet.ordinal()].oppositionM1 * k);
                double T = (JDE - 2451545.0d) / 36525.0d;
                double JDE2 = JDE + PeriodicTerms.getEasternElongationCorrection(planet, T, M);
                double elong = PeriodicTerms.getEasternElongation(planet, T, M);
                if (DateTime.getDateFromJD(JDE2).get(1) == year) {
                    Elongation elongation = new Elongation();
                    elongation.date = DateTime.getDateFromJD(JDE2);
                    elongation.elongation = elong;
                    dates.add(elongation);
                }
                y += 0.2d;
            }
        }
        return dates;
    }

    public static Elongation getNextGreatestEasternElongation(Calendar currentDate, PlanetEnum planet) {
        double y = ((double) currentDate.get(1)) - 0.5d;
        double prevK = -9.9999999E7d;
        while (y < ((double) (currentDate.get(1) + 3))) {
            double k = Math.ceil((((365.2425d * y) + 1721060.0d) - planetConstants.planets[planet.ordinal()].oppositionA) / planetConstants.planets[planet.ordinal()].oppositionB);
            if (prevK == k) {
                y += 0.2d;
            } else {
                prevK = k;
                double JDE = planetConstants.planets[planet.ordinal()].oppositionA + (planetConstants.planets[planet.ordinal()].oppositionB * k);
                double M = planetConstants.planets[planet.ordinal()].oppositionM0 + (planetConstants.planets[planet.ordinal()].oppositionM1 * k);
                double T = (JDE - 2451545.0d) / 36525.0d;
                double JDE2 = JDE + PeriodicTerms.getEasternElongationCorrection(planet, T, M);
                double elong = PeriodicTerms.getEasternElongation(planet, T, M);
                if (DateTime.getDateFromJD(JDE2).getTimeInMillis() > currentDate.getTimeInMillis()) {
                    Elongation elongation = new Elongation();
                    elongation.date = DateTime.getDateFromJD(JDE2);
                    elongation.elongation = elong;
                    return elongation;
                }
                y += 0.2d;
            }
        }
        return null;
    }

    public static List<Elongation> getGreatestWesternElongation(int year, PlanetEnum planet) {
        List<Elongation> dates = new ArrayList<>();
        double y = ((double) year) - 0.5d;
        double prevK = -9.9999999E7d;
        while (y < ((double) year) + 1.5d) {
            double k = Math.ceil((((365.2425d * y) + 1721060.0d) - planetConstants.planets[planet.ordinal()].oppositionA) / planetConstants.planets[planet.ordinal()].oppositionB);
            if (prevK == k) {
                y += 0.2d;
            } else {
                prevK = k;
                double JDE = planetConstants.planets[planet.ordinal()].oppositionA + (planetConstants.planets[planet.ordinal()].oppositionB * k);
                double M = planetConstants.planets[planet.ordinal()].oppositionM0 + (planetConstants.planets[planet.ordinal()].oppositionM1 * k);
                double T = (JDE - 2451545.0d) / 36525.0d;
                double JDE2 = JDE + PeriodicTerms.getWesternElongationCorrection(planet, T, M);
                double elong = PeriodicTerms.getWesternElongation(planet, T, M);
                if (DateTime.getDateFromJD(JDE2).get(1) == year) {
                    Elongation elongation = new Elongation();
                    elongation.date = DateTime.getDateFromJD(JDE2);
                    elongation.elongation = elong;
                    dates.add(elongation);
                }
                y += 0.2d;
            }
        }
        return dates;
    }

    public static Elongation getNextGreatestWesternElongation(Calendar currentDate, PlanetEnum planet) {
        double y = ((double) currentDate.get(1)) - 0.5d;
        double prevK = -9.9999999E7d;
        while (y < ((double) currentDate.get(1)) + 1.5d) {
            double k = Math.ceil((((365.2425d * y) + 1721060.0d) - planetConstants.planets[planet.ordinal()].oppositionA) / planetConstants.planets[planet.ordinal()].oppositionB);
            if (prevK == k) {
                y += 0.2d;
            } else {
                prevK = k;
                double JDE = planetConstants.planets[planet.ordinal()].oppositionA + (planetConstants.planets[planet.ordinal()].oppositionB * k);
                double M = planetConstants.planets[planet.ordinal()].oppositionM0 + (planetConstants.planets[planet.ordinal()].oppositionM1 * k);
                double T = (JDE - 2451545.0d) / 36525.0d;
                double JDE2 = JDE + PeriodicTerms.getWesternElongationCorrection(planet, T, M);
                double elong = PeriodicTerms.getWesternElongation(planet, T, M);
                if (DateTime.getDateFromJD(JDE2).getTimeInMillis() > currentDate.getTimeInMillis()) {
                    Elongation elongation = new Elongation();
                    elongation.date = DateTime.getDateFromJD(JDE2);
                    elongation.elongation = elong;
                    return elongation;
                }
                y += 0.2d;
            }
        }
        return null;
    }
}
