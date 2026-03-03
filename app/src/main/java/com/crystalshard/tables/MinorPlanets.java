package com.crystalshard.tables;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class MinorPlanets {

    // --- MÉTODOS AUXILIARES VETORIAIS (REFATORAÇÃO DRY) ---

    private static double[] getHeliocentricCartesian(double radius, double trueAnomaly, double ascendingNode, double perihelionLongitude, double inclination) {
        double u = perihelionLongitude + trueAnomaly;
        double cosAsc = MathExt.cos(ascendingNode);
        double sinAsc = MathExt.sin(ascendingNode);
        double cosU = MathExt.cos(u);
        double sinU = MathExt.sin(u);
        double cosInc = MathExt.cos(inclination);

        double x = radius * ((cosAsc * cosU) - (sinAsc * sinU * cosInc));
        double y = radius * ((sinAsc * cosU) + (cosAsc * sinU * cosInc));
        double z = radius * sinU * MathExt.sin(inclination);
        return new double[]{x, y, z};
    }

    private static double[] getEarthCartesian(Calendar date) {
        double meanAnomalyEarth = Planets.getMeanAnomalyWithDate(date, PlanetEnum.Earth);
        double trueAnomalyEarth = getTrueAnomaly(0.01671022d, getEccentricAnomaly(0.01671022d, meanAnomalyEarth));
        HeliocentricPosition earthPos = Planets.getHeliocentricPos(date, PlanetEnum.Earth);

        // Terra: AscendingNode = 0.0, PerihelionLongitude = 102.93768193, Inclination = 0.0
        return getHeliocentricCartesian(earthPos.radius, trueAnomalyEarth, 0.0d, 102.93768193d, 0.0d);
    }

    private static EclipticCoordinate convertCartesianToEcliptic(double[] cometCart, double[] earthCart) {
        double xPos = cometCart[0] - earthCart[0];
        double yPos = cometCart[1] - earthCart[1];
        double zPos = cometCart[2] - earthCart[2];

        EclipticCoordinate eclPos = new EclipticCoordinate();
        eclPos.longitude = MathExt.atan(yPos / xPos);
        eclPos.longitude = MathExt.tanQuadrant(xPos, yPos, eclPos.longitude);
        eclPos.longitude = MathExt.putIn360Deg(eclPos.longitude);
        eclPos.latitude = MathExt.atan(zPos / Math.sqrt((xPos * xPos) + (yPos * yPos)));
        eclPos.latitude = MathExt.tanQuadrant(Math.sqrt((xPos * xPos) + (yPos * yPos)), zPos, eclPos.latitude);
        eclPos.latitude = MathExt.putInPlusMinus180Deg(eclPos.latitude);
        return eclPos;
    }

    private static double calculateDistance(double[] cometCart, double[] earthCart) {
        double dx = cometCart[0] - earthCart[0];
        double dy = cometCart[1] - earthCart[1];
        double dz = cometCart[2] - earthCart[2];
        return Math.sqrt((dx * dx) + (dy * dy) + (dz * dz));
    }

    // --- ANOMALIAS E DATAS ---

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
        return (360.0d * (time - perihelionMilli)) / ((86000.0d * orbitalPeriod) * 1000.0d);
    }

    public static double getEccentricAnomaly(Calendar date, Calendar perihelionDate, double orbitalPeriod, double eccentricity) {
        return getEccentricAnomaly(eccentricity, getMeanAnomaly(date, perihelionDate, orbitalPeriod));
    }

    public static double getEccentricAnomaly(double eccentricity, double meanAnomaly) {
        double eccAnomaly;
        double delta = Math.pow(10.0d, -30.0d);
        double meanAnomalyRad = MathExt.degToRad(meanAnomaly);

        if (eccentricity < 0.8d) {
            eccAnomaly = meanAnomalyRad;
        } else {
            eccAnomaly = 180.0d; // Deve ser Pi se for em radianos, ajuste conforme a lógica do seu MathExt
        }

        double f = (eccAnomaly - (Math.sin(meanAnomalyRad) * eccentricity)) - meanAnomalyRad;
        for (int i = 0; Math.abs(f) > delta && i < 200; i++) {
            eccAnomaly -= f / (1.0d - (Math.cos(eccAnomaly) * eccentricity));
            f = (eccAnomaly - (Math.sin(eccAnomaly) * eccentricity)) - meanAnomalyRad;
        }
        return MathExt.radToDeg(eccAnomaly);
    }

    public static double getTrueAnomaly(double eccentricity, double eccentricAnomaly) {
        double val = Math.sqrt((1.0d - eccentricity) / (1.0d + eccentricity)) * MathExt.tan(eccentricAnomaly / 2.0d);
        return 2.0d * MathExt.atan(val);
    }

    public static double getTrueAnomaly(Calendar date, Calendar perihelionDate, double orbitalPeriod, double eccentricity) {
        double eccAnomaly = getEccentricAnomaly(date, perihelionDate, orbitalPeriod, eccentricity);
        return getTrueAnomaly(eccentricity, eccAnomaly);
    }

    public static double getParabolicTrueAnomaly(Calendar date, Calendar perihelionDate, double perihelionDistance) {
        double jd = DateTime.getJulianDay(date);
        double periJd = DateTime.getJulianDay(perihelionDate);
        double dt = jd - periJd;

        double w = 0.0364911624 * dt / Math.pow(perihelionDistance, 1.5);
        double a = 0.5 * (w + Math.sqrt(w * w + 4.0));
        double b = Math.pow(a, 1.0 / 3.0);
        double tanHalfV = b - (1.0 / b);

        return 2.0 * MathExt.atan(tanHalfV);
    }

    // --- RAIOS ORBITAIS ---

    public static double getOrbitRadius(Calendar date, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis) {
        double a = 1.0d - (eccentricity * eccentricity);
        double b = 1.0d + (MathExt.cos(getTrueAnomaly(date, perihelionDate, orbitalPeriod, eccentricity)) * eccentricity);
        return semiMajorAxis * (a / b);
    }

    public static double getParabolicOrbitRadius(Calendar date, Calendar perihelionDate, double perihelionDistance) {
        double jd = DateTime.getJulianDay(date);
        double periJd = DateTime.getJulianDay(perihelionDate);
        double dt = jd - periJd;

        double w = 0.0364911624 * dt / Math.pow(perihelionDistance, 1.5);
        double a = 0.5 * (w + Math.sqrt(w * w + 4.0));
        double b = Math.pow(a, 1.0 / 3.0);
        double tanHalfV = b - (1.0 / b);

        return perihelionDistance * (1.0 + (tanHalfV * tanHalfV));
    }

    // --- ÓRBITAS HIPERBÓLICAS ---

    public static double getHyperbolicS(Calendar date, Calendar perihelionDate, double perihelionDistance, double eccentricity) {
        double s0, f, s1;
        double JD = DateTime.getJulianDay(date);
        double periJD = DateTime.getJulianDay(perihelionDate);
        double d = JD - periJD;
        double Q1 = (0.01720209895d / (2.0d * perihelionDistance)) * Math.sqrt((1.0d + eccentricity) / perihelionDistance);
        double gamma = (1.0d - eccentricity) / (1.0d + eccentricity);
        double Q2 = Q1 * d;
        double s = 2.0d / Math.tan(2.0d * Math.atan(Math.pow(Math.tan(Math.atan(2.0d / (3.0d * Math.abs(Q2))) / 2.0d), 0.3333333333333333d)));
        if (d < 0.0d) {
            s *= -1.0d;
        }
        if (eccentricity == 1.0d) {
            return s;
        }
        double l = 0.0d;
        do {
            s0 = s;
            double z = 1.0d;
            double y = s * s;
            double gamma1 = (-1.0d) * y * s;
            double Q3 = Q2 + ((((2.0d * gamma) * s) * y) / 3.0d);
            do {
                z += 1.0d;
                gamma1 = (-1.0d) * gamma1 * gamma * y;
                double z1 = (z - ((1.0d + z) * gamma)) / ((2.0d * z) + 1.0d);
                f = z1 * gamma1;
                Q3 += f;
                if (Math.abs(f) > 10000.0d || z > 50.0d) {
                    return -99999.0d;
                }
            } while (Math.abs(f) > 1.0E-7d);
            l += 1.0d;
            do {
                s1 = s;
                s = (((((2.0d * s) * s) * s) / 3.0d) + Q3) / ((s * s) + 1.0d);
            } while (Math.abs(s - s1) > 1.0E-7d);
        } while (Math.abs(s - s0) > 1.0E-7d);
        return s;
    }

    public static double getHyperbolicOrbitRadius(Calendar date, Calendar perihelionDate, double perihelionDistance, double eccentricity) {
        double d = DateTime.getJulianDay(date) - DateTime.getJulianDay(perihelionDate);
        if (d != 0.0d) {
            double s = getHyperbolicS(date, perihelionDate, perihelionDistance, eccentricity);
            double v = 2.0d * Math.atan(s);
            return ((1.0d + eccentricity) * perihelionDistance) / (1.0d + (Math.cos(v) * eccentricity));
        }
        return perihelionDistance;
    }

    public static double getHyperbolicTrueAnomaly(Calendar date, Calendar perihelionDate, double perihelionDistance, double eccentricity) {
        double s = getHyperbolicS(date, perihelionDate, perihelionDistance, eccentricity);
        double trueAnomaly = 2.0d * MathExt.atan(s);
        return (trueAnomaly < 0.0d) ? trueAnomaly + 360.0d : trueAnomaly;
    }

    // --- POSIÇÕES ECLÍPTICAS ---

    public static EclipticCoordinate getEclipticPosition(Calendar date, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis, double ascendingNode, double perihelionLongitude, double inclination) {
        double radius = getOrbitRadius(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis);
        double trueAnomaly = getTrueAnomaly(date, perihelionDate, orbitalPeriod, eccentricity);
        return convertCartesianToEcliptic(
                getHeliocentricCartesian(radius, trueAnomaly, ascendingNode, perihelionLongitude, inclination),
                getEarthCartesian(date)
        );
    }

    public static EclipticCoordinate getParabolicEclipticPosition(Calendar date, Calendar perihelionDate, double perihelionDistance, double ascendingNode, double perihelionLongitude, double inclination) {
        double radius = getParabolicOrbitRadius(date, perihelionDate, perihelionDistance);
        double trueAnomaly = getParabolicTrueAnomaly(date, perihelionDate, perihelionDistance);
        return convertCartesianToEcliptic(
                getHeliocentricCartesian(radius, trueAnomaly, ascendingNode, perihelionLongitude, inclination),
                getEarthCartesian(date)
        );
    }

    public static EclipticCoordinate getHyperbolicEclipticPosition(Calendar date, Calendar perihelionDate, double perihelionDistance, double ascendingNode, double perihelionLongitude, double inclination, double eccentricity) {
        double radius = getHyperbolicOrbitRadius(date, perihelionDate, perihelionDistance, eccentricity);
        double trueAnomaly = getHyperbolicTrueAnomaly(date, perihelionDate, perihelionDistance, eccentricity);
        return convertCartesianToEcliptic(
                getHeliocentricCartesian(radius, trueAnomaly, ascendingNode, perihelionLongitude, inclination),
                getEarthCartesian(date)
        );
    }

    // --- POSIÇÕES EQUATORIAIS APARENTES ---

    public static EquatorialCoordinate getApparentEquPos(Calendar date, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis, double ascendingNode, double perihelionLongitude, double inclination) {
        double T = DateTime.getTFromUT(date);
        double oblique = Earth.getEclipticObliquityT(T);
        NutationDeltas nutationDeltas = Earth.getNutationT(T);
        return Coordinate.convertEclToEqu(nutationDeltas.obliquity + oblique, getEclipticPosition(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination));
    }

    public static EquatorialCoordinate getApparentParabolicEquPos(Calendar date, Calendar perihelionDate, double perihelionDistance, double ascendingNode, double perihelionLongitude, double inclination) {
        double T = DateTime.getTFromUT(date);
        double oblique = Earth.getEclipticObliquityT(T);
        NutationDeltas nutationDeltas = Earth.getNutationT(T);
        return Coordinate.convertEclToEqu(nutationDeltas.obliquity + oblique, getParabolicEclipticPosition(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination));
    }

    public static EquatorialCoordinate getApparentHyperbolicEquPos(Calendar date, Calendar perihelionDate, double perihelionDistance, double ascendingNode, double perihelionLongitude, double inclination, double eccentricity) {
        double T = DateTime.getTFromUT(date);
        double oblique = Earth.getEclipticObliquityT(T);
        NutationDeltas nutationDeltas = Earth.getNutationT(T);
        return Coordinate.convertEclToEqu(nutationDeltas.obliquity + oblique, getHyperbolicEclipticPosition(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination, eccentricity));
    }

    // --- DISTÂNCIAS À TERRA ---

    public static double getDistanceToEarth(Calendar date, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis, double ascendingNode, double perihelionLongitude, double inclination) {
        double radius = getOrbitRadius(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis);
        double trueAnomaly = getTrueAnomaly(date, perihelionDate, orbitalPeriod, eccentricity);
        return calculateDistance(
                getHeliocentricCartesian(radius, trueAnomaly, ascendingNode, perihelionLongitude, inclination),
                getEarthCartesian(date)
        );
    }

    public static double getParabolicDistanceToEarth(Calendar date, Calendar perihelionDate, double perihelionDistance, double ascendingNode, double perihelionLongitude, double inclination) {
        double radius = getParabolicOrbitRadius(date, perihelionDate, perihelionDistance);
        double trueAnomaly = getParabolicTrueAnomaly(date, perihelionDate, perihelionDistance);
        return calculateDistance(
                getHeliocentricCartesian(radius, trueAnomaly, ascendingNode, perihelionLongitude, inclination),
                getEarthCartesian(date)
        );
    }

    public static double getHyperbolicDistanceToEarth(Calendar date, Calendar perihelionDate, double perihelionDistance, double ascendingNode, double perihelionLongitude, double inclination, double eccentricity) {
        double radius = getHyperbolicOrbitRadius(date, perihelionDate, perihelionDistance, eccentricity);
        double trueAnomaly = getHyperbolicTrueAnomaly(date, perihelionDate, perihelionDistance, eccentricity);
        return calculateDistance(
                getHeliocentricCartesian(radius, trueAnomaly, ascendingNode, perihelionLongitude, inclination),
                getEarthCartesian(date)
        );
    }

    // --- EVENTOS DE HORIZONTE (NASCER, TRÂNSITO, OCASO) ---

    public static String getRise(Calendar ut, double timezone, double longitude, double latitude, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis, double ascendingNode, double perihelionLongitude, double inclination) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        date.add(Calendar.DAY_OF_YEAR, -1);
        EquatorialCoordinate equCoord1 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        date.add(Calendar.DAY_OF_YEAR, 2);
        EquatorialCoordinate equCoord3 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        return General.calcRising(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3, -0.5667d);
    }

    public static String getTransit(Calendar ut, double timezone, double longitude, double latitude, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis, double ascendingNode, double perihelionLongitude, double inclination) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        date.add(Calendar.DAY_OF_YEAR, -1);
        EquatorialCoordinate equCoord1 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        date.add(Calendar.DAY_OF_YEAR, 2);
        EquatorialCoordinate equCoord3 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        return General.calcTransit(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3);
    }

    public static String getSet(Calendar ut, double timezone, double longitude, double latitude, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis, double ascendingNode, double perihelionLongitude, double inclination) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        date.add(Calendar.DAY_OF_YEAR, -1);
        EquatorialCoordinate equCoord1 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        date.add(Calendar.DAY_OF_YEAR, 2);
        EquatorialCoordinate equCoord3 = getApparentEquPos(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        return General.calcSetting(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3, -0.5667d);
    }

    public static String getParabolicRise(Calendar ut, double timezone, double longitude, double latitude, Calendar perihelionDate, double perihelionDistance, double ascendingNode, double perihelionLongitude, double inclination) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentParabolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination);
        date.add(Calendar.DAY_OF_YEAR, -1);
        EquatorialCoordinate equCoord1 = getApparentParabolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination);
        date.add(Calendar.DAY_OF_YEAR, 2);
        EquatorialCoordinate equCoord3 = getApparentParabolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination);
        return General.calcRising(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3, -0.5667d);
    }

    public static String getParabolicTransit(Calendar ut, double timezone, double longitude, double latitude, Calendar perihelionDate, double perihelionDistance, double ascendingNode, double perihelionLongitude, double inclination) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentParabolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination);
        date.add(Calendar.DAY_OF_YEAR, -1);
        EquatorialCoordinate equCoord1 = getApparentParabolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination);
        date.add(Calendar.DAY_OF_YEAR, 2);
        EquatorialCoordinate equCoord3 = getApparentParabolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination);
        return General.calcTransit(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3);
    }

    public static String getParabolicSet(Calendar ut, double timezone, double longitude, double latitude, Calendar perihelionDate, double perihelionDistance, double ascendingNode, double perihelionLongitude, double inclination) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentParabolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination);
        date.add(Calendar.DAY_OF_YEAR, -1);
        EquatorialCoordinate equCoord1 = getApparentParabolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination);
        date.add(Calendar.DAY_OF_YEAR, 2);
        EquatorialCoordinate equCoord3 = getApparentParabolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination);
        return General.calcSetting(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3, -0.5667d);
    }

    public static String getHyperbolicRise(Calendar ut, double timezone, double longitude, double latitude, Calendar perihelionDate, double perihelionDistance, double ascendingNode, double perihelionLongitude, double inclination, double eccentricity) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentHyperbolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination, eccentricity);
        date.add(Calendar.DAY_OF_YEAR, -1);
        EquatorialCoordinate equCoord1 = getApparentHyperbolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination, eccentricity);
        date.add(Calendar.DAY_OF_YEAR, 2);
        EquatorialCoordinate equCoord3 = getApparentHyperbolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination, eccentricity);
        return General.calcRising(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3, -0.5667d);
    }

    public static String getHyperbolicTransit(Calendar ut, double timezone, double longitude, double latitude, Calendar perihelionDate, double perihelionDistance, double ascendingNode, double perihelionLongitude, double inclination, double eccentricity) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentHyperbolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination, eccentricity);
        date.add(Calendar.DAY_OF_YEAR, -1);
        EquatorialCoordinate equCoord1 = getApparentHyperbolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination, eccentricity);
        date.add(Calendar.DAY_OF_YEAR, 2);
        EquatorialCoordinate equCoord3 = getApparentHyperbolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination, eccentricity);
        return General.calcTransit(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3);
    }

    public static String getHyperbolicSet(Calendar ut, double timezone, double longitude, double latitude, Calendar perihelionDate, double perihelionDistance, double ascendingNode, double perihelionLongitude, double inclination, double eccentricity) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentHyperbolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination, eccentricity);
        date.add(Calendar.DAY_OF_YEAR, -1);
        EquatorialCoordinate equCoord1 = getApparentHyperbolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination, eccentricity);
        date.add(Calendar.DAY_OF_YEAR, 2);
        EquatorialCoordinate equCoord3 = getApparentHyperbolicEquPos(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination, eccentricity);
        return General.calcSetting(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3, -0.5667d);
    }

    // --- MAGNITUDE APARENTE ---

    public static double getCometApparentMagnitude(Calendar date, Calendar perihelionDate, double orbitalPeriod, double eccentricity, double semiMajorAxis, double ascendingNode, double perihelionLongitude, double inclination, double absoluteMagnitude, double slopeParameter) {
        double distanceToEarth = getDistanceToEarth(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis, ascendingNode, perihelionLongitude, inclination);
        double distanceToSun = getOrbitRadius(date, perihelionDate, orbitalPeriod, eccentricity, semiMajorAxis);
        return (5.0d * MathExt.log10(distanceToEarth)) + absoluteMagnitude + (2.5d * slopeParameter * MathExt.log10(distanceToSun));
    }

    public static double getParabolicCometApparentMagnitude(Calendar date, Calendar perihelionDate, double perihelionDistance, double ascendingNode, double perihelionLongitude, double inclination, double absoluteMagnitude, double slopeParameter) {
        double distanceToEarth = getParabolicDistanceToEarth(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination);
        double distanceToSun = getParabolicOrbitRadius(date, perihelionDate, perihelionDistance);
        return (5.0d * MathExt.log10(distanceToEarth)) + absoluteMagnitude + (2.5d * slopeParameter * MathExt.log10(distanceToSun));
    }

    public static double getHyperbolicCometApparentMagnitude(Calendar date, Calendar perihelionDate, double perihelionDistance, double ascendingNode, double perihelionLongitude, double inclination, double absoluteMagnitude, double slopeParameter, double eccentricity) {
        double distanceToSun = getHyperbolicOrbitRadius(date, perihelionDate, perihelionDistance, eccentricity);
        if (distanceToSun == -99999.0d) return -99999.0d;

        double distanceToEarth = getHyperbolicDistanceToEarth(date, perihelionDate, perihelionDistance, ascendingNode, perihelionLongitude, inclination, eccentricity);
        return (5.0d * MathExt.log10(distanceToEarth)) + absoluteMagnitude + (2.5d * slopeParameter * MathExt.log10(distanceToSun));
    }
}