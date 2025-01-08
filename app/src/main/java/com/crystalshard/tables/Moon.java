package com.crystalshard.tables;

import android.content.Context;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.units.Length;

import java.util.Calendar;

public class Moon {

    public enum MoonPhase {
        NewMoon,
        FirstQuarter,
        FullMoon,
        LastQuarter
    }

    public static double getMoonMELT(double T) {
        return MathExt.putIn360Deg((((218.3164591d + (481267.88134236d * T)) - ((0.0013268d * T) * T)) + (((T * T) * T) / 538841.0d)) - ((((T * T) * T) * T) / 6.5194E7d));
    }

    public static double getMoonMEL(Calendar date) {
        return getMoonMELT(DateTime.getTFromUT(date));
    }

    public static double getMoonMeanAnomalyT(double T) {
        return MathExt.putIn360Deg((((134.9634114d + (477198.8676313d * T)) - ((0.008997d * T) * T)) + (((T * T) * T) / 69699.0d)) - ((((T * T) * T) * T) / 1.4712E7d));
    }

    public static double getMoonMeanAnomaly(Calendar date) {
        return getMoonMeanAnomalyT(DateTime.getTFromUT(date));
    }

    public static double getMoonMeanElongationT(double T) {
        return MathExt.putIn360Deg((((297.8502042d + (445267.1115168d * T)) - ((0.00163d * T) * T)) + (((T * T) * T) / 545868.0d)) - ((((T * T) * T) * T) / 1.13065E8d));
    }

    public static double getMoonMeanElongation(Calendar date) {
        return getMoonMeanElongationT(DateTime.getTFromUT(date));
    }

    public static double getMoonArgumentOfLatitudeT(double T) {
        return MathExt.putIn360Deg(((93.27191d + (483202.017538d * T)) - ((0.0036825d * T) * T)) + (((T * T) * T) / 327270.0d));
    }

    public static double getMoonArgumentOfLatitude(Calendar date) {
        return getMoonArgumentOfLatitudeT(DateTime.getTFromUT(date));
    }

    public static double getMoonAscendingNodeT(double T) {
        return MathExt.putIn360Deg((125.04452d - (1934.136261d * T)) + (0.0020708d * T * T) + (((T * T) * T) / 450000.0d));
    }

    public static double getMoonAscendingNode(Calendar date) {
        return getMoonAscendingNodeT(DateTime.getTFromUT(date));
    }

    public static EclipticCoordinate getMoonEclPos(Calendar date) {
        double T = DateTime.getTFromUT(date);
        double moonMEL = getMoonMELT(T);
        double moonElong = getMoonMeanElongationT(T);
        double sunMeanAnomaly = Sun.getSunMeanAnomalyT(T);
        double moonMeanAnomaly = getMoonMeanAnomalyT(T);
        double F = getMoonArgumentOfLatitudeT(T);
        double A1 = MathExt.putIn360Deg(119.75d + (131.849d * T));
        double A2 = MathExt.putIn360Deg(53.09d + (479264.29d * T));
        double A3 = MathExt.putIn360Deg(313.45d + (481266.484d * T));
        double suml = getSuml(moonElong, sunMeanAnomaly, moonMeanAnomaly, F, A1, A2, moonMEL);
        double sumb = getSumb(moonElong, sunMeanAnomaly, moonMeanAnomaly, F, A1, A3, moonMEL);
        EclipticCoordinate moonEclPos = new EclipticCoordinate();
        moonEclPos.longitude = (suml / 1000000.0d) + moonMEL;
        moonEclPos.latitude = sumb / 1000000.0d;
        return moonEclPos;
    }

    public static EquatorialCoordinate getApparentMoonPos(Calendar date) {
        double T = DateTime.getTFromUT(date);
        return Coordinate.convertEclToEqu(Earth.getNutationT(T).obliquity + Earth.getEclipticObliquityT(T), getMoonEclPos(date));
    }

    public static double getMoonDistance(Calendar date) {
        double T = DateTime.getTFromUT(date);
        return 385000.56d + (getSumr(getMoonMeanElongationT(T), Sun.getSunMeanAnomalyT(T), getMoonMeanAnomalyT(T), getMoonArgumentOfLatitudeT(T)) / 1000.0d);
    }

    public static double getMoonMagnitude(Calendar date) {
        double distanceToEarth = Length.MetersToAU(Length.KMToMeters(getMoonDistance(date)));
        return 0.25d + (2.5d * MathExt.log10((distanceToEarth * distanceToEarth) / getMoonPhase(date)));
    }

    public static double getMoonDiam(Calendar date) {
        return Constant.MOON_ANGULARDIAMETER / (getMoonDistance(date) / Constant.MOON_SEMIMAJORAXIS);
    }

    public static double getMoonParallax(Calendar date) {
        return MathExt.asin(6378.14d / getMoonDistance(date));
    }

    public static String getMoonrise(Calendar ut, double timezone, double longitude, double latitude) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentMoonPos(date);
        date.add(5, -1);
        EquatorialCoordinate equCoord1 = getApparentMoonPos(date);
        date.add(5, 2);
        return General.calcRising(date, timezone, longitude, latitude, equCoord1, equCoord2, getApparentMoonPos(date), (0.7275d * getMoonParallax(date)) - 0.5666667d);
    }

    public static String getMoonTransit(Calendar ut, double timezone, double longitude, double latitude) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentMoonPos(date);
        date.add(5, -1);
        EquatorialCoordinate equCoord1 = getApparentMoonPos(date);
        date.add(5, 2);
        return General.calcTransit(date, timezone, longitude, latitude, equCoord1, equCoord2, getApparentMoonPos(date));
    }

    public static String getMoonset(Calendar ut, double timezone, double longitude, double latitude) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = getApparentMoonPos(date);
        date.add(5, -1);
        EquatorialCoordinate equCoord1 = getApparentMoonPos(date);
        date.add(5, 2);
        return General.calcSetting(date, timezone, longitude, latitude, equCoord1, equCoord2, getApparentMoonPos(date), (0.7275d * getMoonParallax(date)) - 0.5666667d);
    }

    public static double getMoonPhase(Calendar date) {
        EquatorialCoordinate sunPos = Sun.getApparentSunPos(date);
        EquatorialCoordinate moonPos = getApparentMoonPos(date);
        double sunDistance = Sun.getSunDistance(date) * Constant.AU;
        double moonDistance = getMoonDistance(date);
        double phi = MathExt.acos((MathExt.sin(sunPos.declination) * MathExt.sin(moonPos.declination)) + (MathExt.cos(sunPos.declination) * MathExt.cos(moonPos.declination) * MathExt.cos(sunPos.getRightAscensionDeg() - moonPos.getRightAscensionDeg())));
        double y = sunDistance * MathExt.sin(phi);
        double x = moonDistance - (MathExt.cos(phi) * sunDistance);
        return (1.0d + MathExt.cos(MathExt.tanQuadrant(x, y, MathExt.atan(y / x)))) / 2.0d;
    }

    public static double getMoonBrightLimb(Calendar date) {
        EquatorialCoordinate sunPos = Sun.getApparentSunPos(date);
        EquatorialCoordinate moonPos = getApparentMoonPos(date);
        double deltaRA = (sunPos.rightAscension - moonPos.rightAscension) * 15.0d;
        double Y = MathExt.cos(sunPos.declination) * MathExt.sin(deltaRA);
        double X = (MathExt.cos(moonPos.declination) * MathExt.sin(sunPos.declination)) - ((MathExt.sin(moonPos.declination) * MathExt.cos(sunPos.declination)) * MathExt.cos(deltaRA));
        return MathExt.tanQuadrant(X, Y, MathExt.atan(Y / X));
    }

    public static double getMoonAge(Calendar date) {
        double IP = (DateTime.getJulianDay(date) - 2451550.1d) / 29.530588853d;
        double IP2 = IP - Math.floor(IP);
        if (IP2 < 0.0d) {
            IP2 += 1.0d;
        }
        return IP2 * 29.530588853d;
    }

    public static double getEarthEccentricAnomaly(double T) {
        return (1.0d - (0.002516d * T)) - ((7.4E-6d * T) * T);
    }

    public static Calendar getNextMoonPhase(Calendar ut, MoonPhase phase) {
        double correction;
        double k = (DateTime.getDecimalYear(ut) - 2000.0d) * 12.3685d;
        if (phase == MoonPhase.NewMoon) {
            k = Math.ceil(k);
        }
        if (phase == MoonPhase.FirstQuarter) {
            if (k - Math.floor(k) > 0.25d) {
                k = Math.ceil(k) + 0.25d;
            } else {
                k = Math.floor(k) + 0.25d;
            }
        } else if (phase == MoonPhase.FullMoon) {
            if (k - Math.floor(k) > 0.5d) {
                k = Math.ceil(k) + 0.5d;
            } else {
                k = Math.floor(k) + 0.5d;
            }
        } else if (phase == MoonPhase.LastQuarter) {
            if (k - Math.floor(k) > 0.75d) {
                k = Math.ceil(k) + 0.75d;
            } else {
                k = Math.floor(k) + 0.75d;
            }
        }
        double T = k / 1236.85d;
        double E = getEarthEccentricAnomaly(T);
        double M = ((2.5534d + (29.10535669d * k)) - ((2.18E-5d * T) * T)) - (((1.1E-7d * T) * T) * T);
        double Mm = (((201.5643d + (385.81693525d * k)) + ((0.0107438d * T) * T)) + (((1.239E-5d * T) * T) * T)) - ((((5.8E-8d * T) * T) * T) * T);
        double F = (((160.7108d + (390.67050274d * k)) - ((0.0016341d * T) * T)) - (((2.27E-6d * T) * T) * T)) + (1.1E-8d * T * T * T * T);
        double A = (124.7746d - (1.5637558d * k)) + (0.0020691d * T * T) + (2.15E-6d * T * T * T);
        if (phase == MoonPhase.NewMoon) {
            correction = 0.0d + (-0.4072d * MathExt.sin(Mm)) + (0.17241d * E * MathExt.sin(M)) + (0.01608d * MathExt.sin(2.0d * Mm)) + (0.01039d * MathExt.sin(2.0d * F)) + (0.00739d * E * MathExt.sin(Mm - M)) + (-0.00514d * E * MathExt.sin(Mm + M)) + (0.00208d * E * E * MathExt.sin(2.0d * M)) + (-0.00111d * MathExt.sin(Mm - (2.0d * F))) + (-5.7E-4d * MathExt.sin((2.0d * F) + Mm)) + (5.6E-4d * E * MathExt.sin((2.0d * Mm) + M)) + (-4.2E-4d * MathExt.sin(3.0d * Mm)) + (4.2E-4d * E * MathExt.sin(2.0d + M)) + (3.8E-4d * E * MathExt.sin(M - 2.0d)) + (-2.4E-4d * E * MathExt.sin((2.0d * Mm) - M)) + (-1.7E-4d * MathExt.sin(A)) + (-7.0E-5d * MathExt.sin((2.0d * M) + Mm)) + (4.0E-5d * MathExt.sin((2.0d * Mm) - (2.0d * F))) + (4.0E-5d * MathExt.sin(3.0d * M)) + (3.0E-5d * MathExt.sin((Mm + M) - (2.0d * F))) + (3.0E-5d * MathExt.sin((2.0d * Mm) + (2.0d * F))) + (3.0E-5d * MathExt.sin(Mm + M + (2.0d * F))) + (3.0E-5d * MathExt.sin((Mm - M) + (2.0d * F))) + (2.0E-5d * MathExt.sin((Mm - M) - (2.0d * F))) + (2.0E-5d * MathExt.sin((3.0d * Mm) + M)) + (2.0E-5d * MathExt.sin(4.0d * Mm));
        } else if (phase == MoonPhase.FullMoon) {
            correction = 0.0d + (-0.40614d * MathExt.sin(Mm)) + (0.17302d * E * MathExt.sin(M)) + (0.01614d * MathExt.sin(2.0d * Mm)) + (0.01043d * MathExt.sin(2.0d * F)) + (0.00734d * E * MathExt.sin(Mm - M)) + (-0.00515d * E * MathExt.sin(Mm + M)) + (0.00209d * E * E * MathExt.sin(2.0d * M)) + (-0.00111d * MathExt.sin(Mm - 2.0d)) + (-5.7E-4d * MathExt.sin(2.0d + Mm)) + (5.6E-4d * E * MathExt.sin((2.0d * Mm) + M)) + (-4.2E-4d * MathExt.sin(3.0d * Mm)) + (4.2E-4d * E * MathExt.sin((2.0d * F) + M)) + (3.8E-4d * E * MathExt.sin(M - (2.0d * F))) + (-2.4E-4d * E * MathExt.sin((2.0d * Mm) - M)) + (-1.7E-4d * MathExt.sin(A)) + (-7.0E-5d * MathExt.sin((2.0d * M) + Mm)) + (4.0E-5d * MathExt.sin((2.0d * Mm) - (2.0d * F))) + (4.0E-5d * MathExt.sin(3.0d * M)) + (3.0E-5d * MathExt.sin((Mm + M) - (2.0d * F))) + (3.0E-5d * MathExt.sin((2.0d * Mm) + (2.0d * F))) + (3.0E-5d * MathExt.sin(Mm + M + (2.0d * F))) + (3.0E-5d * MathExt.sin((Mm - M) + (2.0d * F))) + (2.0E-5d * MathExt.sin((Mm - M) - (2.0d * F))) + (2.0E-5d * MathExt.sin((3.0d * Mm) + M)) + (2.0E-5d * MathExt.sin(4.0d * Mm));
        } else {
            double correction2 = 0.0d + (-0.62801d * MathExt.sin(Mm)) + (0.17172d * E * MathExt.sin(M)) + (-0.01183d * E * MathExt.sin(M + Mm)) + (0.00862d * MathExt.sin(2.0d * Mm)) + (0.00804d * MathExt.sin(2.0d * F)) + (0.00454d * E * MathExt.sin(Mm - M)) + (0.00204d * E * E * MathExt.sin(2.0d * M)) + (-0.0018d * MathExt.sin(Mm - 2.0d)) + (-7.0E-4d * MathExt.sin(2.0d + Mm)) + (4.0E-4d * MathExt.sin(3.0d * Mm)) + (-3.4E-4d * E * MathExt.sin((2.0d * Mm) - M)) + (3.2E-4d * E * MathExt.sin((2.0d * F) + M)) + (3.2E-4d * E * MathExt.sin(M - (2.0d * F))) + (-2.8E-4d * E * E * MathExt.sin((2.0d * M) + Mm)) + (2.7E-4d * E * MathExt.sin((2.0d * Mm) + M)) + (-1.7E-4d * MathExt.sin(A)) + (-5.0E-5d * MathExt.sin((Mm - M) - (2.0d * F))) + (4.0E-5d * MathExt.sin((2.0d * Mm) + (2.0d * F))) + (4.0E-5d * MathExt.sin(Mm + M + 2.0d)) + (4.0E-5d * MathExt.sin(Mm - (2.0d * M))) + (3.0E-5d * MathExt.sin((Mm + M) - (2.0d * F))) + (3.0E-5d * MathExt.sin(3.0d * M)) + (2.0E-5d * MathExt.sin((2.0d * Mm) - (2.0d * F))) + (2.0E-5d * MathExt.sin((Mm - M) + (2.0d * F))) + (2.0E-5d * MathExt.sin((3.0d * Mm) + M));
            double w = (((0.00306d - ((3.8E-4d * E) * MathExt.cos(M))) + (2.6E-4d * MathExt.cos(Mm))) - (2.0E-5d * MathExt.cos(Mm - M))) + (2.0E-5d * MathExt.cos(Mm + M)) + (2.0E-5d * MathExt.cos(2.0d * F));
            if (phase == MoonPhase.LastQuarter) {
                correction = correction2 + w;
            } else {
                correction = correction2 - w;
            }
        }
        return DateTime.getDateFromJD((((2451550.09765d + (29.530588853d * k)) + ((1.337E-4d * T) * T)) - (((1.5E-7d * T) * T) * T)) + (7.3E-10d * T * T * T * T) + correction);
    }

    public static Calendar getNextNewMoon(Calendar ut) {
        return getNextMoonPhase(ut, MoonPhase.NewMoon);
    }

    public static Calendar getNextFirstQuarter(Calendar ut) {
        return getNextMoonPhase(ut, MoonPhase.FirstQuarter);
    }

    public static Calendar getNextFullMoon(Calendar ut) {
        return getNextMoonPhase(ut, MoonPhase.FullMoon);
    }

    public static Calendar getNextLastQuarter(Calendar ut) {
        return getNextMoonPhase(ut, MoonPhase.LastQuarter);
    }

    public static Calendar getNextNewMoonOld(Calendar ut) {
        return DateTime.getDateFromJD(DateTime.getJulianDay(ut) + (29.530588853d - getMoonAge(ut)));
    }

    public static Calendar getNextFirstQuarterOld(Calendar ut) {
        double age = getMoonAge(ut);
        double JD = DateTime.getJulianDay(ut);
        double target = 7.38264721325d - age;
        if (target < 0.0d) {
            target += 29.530588853d;
        }
        return DateTime.getDateFromJD(JD + target);
    }

    public static Calendar getNextFullMoonOld(Calendar ut) {
        double age = getMoonAge(ut);
        double JD = DateTime.getJulianDay(ut);
        double target = 14.7652944265d - age;
        if (target < 0.0d) {
            target += 29.530588853d;
        }
        return DateTime.getDateFromJD(JD + target);
    }

    public static Calendar getNextLastQuarterOld(Calendar ut) {
        double age = getMoonAge(ut);
        double JD = DateTime.getJulianDay(ut);
        double target = 22.14794163975d - age;
        if (target < 0.0d) {
            target += 29.530588853d;
        }
        return DateTime.getDateFromJD(JD + target);
    }

    public static String getMoonStage(Context context, double age) {
        if (age < 1.84566d) {
            return context.getResources().getString(R.string.newm);
        }
        if (age < 5.53699d) {
            return context.getResources().getString(R.string.waxing_crescent);
        }
        if (age < 9.22831d) {
            return context.getResources().getString(R.string.first_quarter);
        }
        if (age < 12.91963d) {
            return context.getResources().getString(R.string.waxing_gibbous);
        }
        if (age < 16.61096d) {
            return context.getResources().getString(R.string.full);
        }
        if (age < 20.30228d) {
            return context.getResources().getString(R.string.waning_gibbous);
        }
        if (age < 23.9931d) {
            return context.getResources().getString(R.string.last_quarter);
        }
        if (age < 27.68493d) {
            return context.getResources().getString(R.string.waning_crescent);
        }
        return context.getResources().getString(R.string.newm);
    }

    public static LibrationDeltas getMoonLibration(Calendar ut) {
        double T = DateTime.getTFromUT(ut);
        LibrationDeltas deltas = new LibrationDeltas();
        EclipticCoordinate moonEclPos = getMoonEclPos(ut);
        double moonAscNode = getMoonAscendingNodeT(T);
        double F = getMoonArgumentOfLatitudeT(T);
        double D = getMoonMeanElongationT(T);
        double M = Sun.getSunMeanAnomalyT(T);
        double Mm = getMoonMeanAnomalyT(T);
        double E = getEarthEccentricAnomaly(T);
        double W = (moonEclPos.longitude - Earth.getNutation(ut).longitude) - moonAscNode;
        double tanX = ((MathExt.sin(W) * MathExt.cos(moonEclPos.latitude)) * MathExt.cos(1.54242d)) - (MathExt.sin(moonEclPos.latitude) * MathExt.sin(1.54242d));
        double tanY = MathExt.cos(W) * MathExt.cos(moonEclPos.latitude);
        double A = MathExt.tanQuadrant(tanX, tanY, MathExt.atan(tanX / tanY));
        double l1 = MathExt.putIn360Deg(A - F);
        double b1 = Math.asin((((-1.0d * MathExt.sin(W)) * MathExt.cos(moonEclPos.latitude)) * MathExt.sin(1.54242d)) - (MathExt.sin(moonEclPos.latitude) * MathExt.cos(1.54242d)));
        double rho = getSumRho(D, M, Mm, F);
        double sigma = getSumSigma(D, M, Mm, F);
        double l11 = (-1.0d * getSumTau(D, E, M, Mm, F, moonAscNode, T)) + (MathExt.cos(A) * rho) + (MathExt.sin(A) * sigma * MathExt.tan(b1));
        double b11 = (MathExt.cos(A) * sigma) - (MathExt.sin(A) * rho);
        deltas.latitude = l1 + l11;
        deltas.longitude = b1 + b11;
        return deltas;
    }

    public static double getMoonPositionAngle(Calendar ut) {
        double moonAscNode = getMoonAscendingNode(ut);
        EclipticCoordinate moonEclPos = getMoonEclPos(ut);
        EquatorialCoordinate moonEquPos = getApparentMoonPos(ut);
        double ecliptic = Earth.getEclipticObliquity(ut);
        double F = getMoonArgumentOfLatitude(ut);
        double D = getMoonMeanElongation(ut);
        double M = Sun.getSunMeanAnomaly(ut);
        double Mm = getMoonMeanAnomaly(ut);
        NutationDeltas nutation = Earth.getNutation(ut);
        double rho = getSumRho(D, M, Mm, F);
        double sigma = getSumSigma(D, M, Mm, F);
        double W = (moonEclPos.longitude - nutation.longitude) - moonAscNode;
        double tanY = ((MathExt.sin(W) * MathExt.cos(moonEclPos.latitude)) * MathExt.cos(1.54242d)) - (MathExt.sin(moonEclPos.latitude) * MathExt.sin(1.54242d));
        double tanX = MathExt.cos(W) * MathExt.cos(moonEclPos.latitude);
        double A = MathExt.tanQuadrant(tanX, tanY, MathExt.atan(tanY / tanX));
        double V = nutation.longitude + moonAscNode + (sigma / MathExt.sin(1.54242d));
        double X = MathExt.sin(1.54242d + rho) * MathExt.sin(V);
        double Y = ((MathExt.sin(1.54242d + rho) * MathExt.cos(V)) * MathExt.cos(ecliptic)) - (MathExt.cos(1.54242d + rho) * MathExt.sin(ecliptic));
        return MathExt.putIn360Deg(Math.asin((Math.sqrt((X * X) + (Y * Y)) * MathExt.cos((moonEquPos.rightAscension * 15.0d) - MathExt.tanQuadrant(X, Y, MathExt.atan(X / Y)))) / MathExt.cos(Math.asin((((-1.0d * MathExt.sin(W)) * MathExt.cos(moonEclPos.latitude)) * MathExt.sin(1.54242d)) - (MathExt.sin(moonEclPos.latitude) * MathExt.cos(1.54242d))) + ((MathExt.cos(A) * sigma) - (MathExt.sin(A) * rho)))));
    }

    public static double getSumRho(double D, double M, double Mm, double F) {
        return (-0.0275d * MathExt.cos(Mm)) + (-0.02245d * MathExt.sin(F)) + (0.00684d * MathExt.cos(Mm - (2.0d * F))) + (-0.00293d * MathExt.cos(2.0d * F)) + (-8.5E-4d * MathExt.cos((2.0d * F) - (2.0d * D))) + (-5.4E-4d * MathExt.cos(Mm - (2.0d * D))) + (-2.0E-4d * MathExt.sin(Mm + F)) + (-2.0E-4d * MathExt.cos((2.0d * F) + Mm)) + (-2.0E-4d * MathExt.cos(Mm - F)) + (1.4E-4d * MathExt.cos(((2.0d * F) + Mm) - (2.0d * D)));
    }

    public static double getSumSigma(double D, double M, double Mm, double F) {
        return (-0.02816d * MathExt.sin(Mm)) + (0.02244d * MathExt.cos(F)) + (-0.00682d * MathExt.sin(Mm - (2.0d * F))) + (-0.00279d * MathExt.sin(2.0d * F)) + (-8.3E-4d * MathExt.sin((2.0d * F) - (2.0d * D))) + (6.9E-4d * MathExt.sin(Mm - (2.0d * D))) + (4.0E-4d * MathExt.cos(Mm + F)) + (-2.5E-4d * MathExt.sin(2.0d * Mm)) + (-2.3E-4d * MathExt.sin((2.0d * F) + Mm)) + (2.0E-4d * MathExt.cos(Mm - F)) + (1.9E-4d * MathExt.sin(Mm - F)) + (1.3E-4d * MathExt.sin(((2.0d * F) + Mm) - (2.0d * D))) + (-1.0E-4d * MathExt.cos(Mm - (3.0d * F)));
    }

    public static double getSumTau(double D, double E, double M, double Mm, double F, double ascNode, double T) {
        return (0.0252d * E * MathExt.sin(M)) + (0.00473d * MathExt.sin((2.0d * Mm) - (2.0d * F))) + (-0.00467d * MathExt.sin(Mm)) + (0.00396d * MathExt.sin(119.75d + (131.849d * T))) + (0.00276d * MathExt.sin((2.0d * Mm) - (2.0d * D))) + (0.00196d * MathExt.sin(ascNode)) + (-0.00183d * MathExt.cos(Mm - F)) + (0.00115d * MathExt.sin(Mm - (2.0d * D))) + (-9.6E-4d * MathExt.sin(Mm - D)) + (4.6E-4d * MathExt.sin((2.0d * F) - (2.0d * D))) + (-3.9E-4d * MathExt.sin(Mm - F)) + (-3.2E-4d * MathExt.sin((Mm - M) - D)) + (2.7E-4d * MathExt.sin(((2.0d * Mm) - M) - (2.0d * D))) + (2.3E-4d * MathExt.sin(72.56d + (20.186d * T))) + (-1.4E-4d * MathExt.sin(2.0d * D)) + (1.4E-4d * MathExt.cos((2.0d * Mm) - (2.0d * F))) + (-1.2E-4d * MathExt.sin(Mm - (2.0d * F))) + (-1.2E-4d * MathExt.sin(2.0d * Mm)) + (1.1E-4d * MathExt.sin(((2.0d * Mm) - (2.0d * M)) - (2.0d * D)));
    }

    public static double getSuml(double D, double M, double M1, double F, double A1, double A2, double L1) {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((6288774.0d * MathExt.sin(M1)) + (1274027.0d * MathExt.sin((2.0d * D) - M1))) + (658314.0d * MathExt.sin(2.0d * D))) + (213618.0d * MathExt.sin(2.0d * M1))) - (185116.0d * MathExt.sin(M))) - (114332.0d * MathExt.sin(2.0d * F))) + (58793.0d * MathExt.sin((2.0d * D) - (2.0d * M1)))) + (57066.0d * MathExt.sin(((2.0d * D) - M) - M1))) + (53322.0d * MathExt.sin((2.0d * D) + M1))) + (45758.0d * MathExt.sin((2.0d * D) - M))) - (40923.0d * MathExt.sin(M - M1))) - (34720.0d * MathExt.sin(D))) - (30383.0d * MathExt.sin(M + M1))) + (15327.0d * MathExt.sin((2.0d * D) + (2.0d * F)))) - (12528.0d * MathExt.sin((2.0d * F) + M1))) + (10980.0d * MathExt.sin(M1 - (2.0d * F)))) + (10675.0d * MathExt.sin((4.0d * D) - M1))) + (10034.0d * MathExt.sin(3.0d * M1))) + (8548.0d * MathExt.sin((4.0d * D) - M1))) - (7888.0d * MathExt.sin(((2.0d * D) + M) - M1))) - (6766.0d * MathExt.sin((2.0d * D) + M))) - (5163.0d * MathExt.sin(D - M1))) + (4987.0d * MathExt.sin(D + M))) + (4036.0d * MathExt.sin(((2.0d * D) - M) + M1))) + (3994.0d * MathExt.sin((2.0d * D) + (2.0d * M1)))) + (3861.0d * MathExt.sin(4.0d * D))) + (3665.0d * MathExt.sin((2.0d * D) - (3.0d * M1)))) - (2689.0d * MathExt.sin(M - (2.0d * M1)))) - (2602.0d * MathExt.sin(((2.0d * D) - M1) + (2.0d * F)))) + (2390.0d * MathExt.sin(((2.0d * D) - M) - (2.0d * M1)))) - (2348.0d * MathExt.sin(D + M1))) + (2238.0d * MathExt.sin((2.0d * D) + (2.0d * M1)))) - (2120.0d * MathExt.sin((2.0d * M1) + M))) - (2069.0d * MathExt.sin(2.0d * M))) + (2048.0d * MathExt.sin(((2.0d * D) - (2.0d * M)) - M1))) - (1773.0d * MathExt.sin(((2.0d * D) + M1) - (2.0d * F)))) - (1595.0d * MathExt.sin((2.0d * D) + (2.0d * F)))) + (1215.0d * MathExt.sin(((4.0d * D) - M) - M1))) - (1110.0d * MathExt.sin((2.0d * M1) + (2.0d * F)))) - (892.0d * MathExt.sin((3.0d * D) - M1))) - (810.0d * MathExt.sin(((2.0d * D) + M) + M1))) + (759.0d * MathExt.sin(((4.0d * D) - M) - (2.0d * M1)))) - (713.0d * MathExt.sin((2.0d * M) - M1))) - (700.0d * MathExt.sin(((2.0d * D) + (2.0d * D)) - M))) + (691.0d * MathExt.sin(((2.0d * D) + M) - (2.0d * M1)))) + (596.0d * MathExt.sin(((2.0d * D) - M) - (2.0d * F)))) + (549.0d * MathExt.sin((4.0d * D) - M1))) + (537.0d * MathExt.sin(4.0d * M1))) + (520.0d * MathExt.sin((4.0d * D) - M))) - (487.0d * MathExt.sin(D - (2.0d * M1)))) - (399.0d * MathExt.sin(((2.0d * D) + M) - (2.0d * M1)))) - (381.0d * MathExt.sin((2.0d * M1) - (2.0d * F)))) + (351.0d * MathExt.sin((D + M) + M1))) - (340.0d * MathExt.sin((3.0d * D) - (2.0d * M1)))) + (330.0d * MathExt.sin((4.0d * D) - (3.0d * M1)))) + (327.0d * MathExt.sin(((2.0d * D) - M) + (2.0d * M1)))) - (323.0d * MathExt.sin((2.0d * M) + M1))) + (299.0d * MathExt.sin((D + M) - M1)) + (294.0d * MathExt.sin((2.0d * D) + (3.0d * M1))) + (3958.0d * MathExt.sin(A1)) + (1962.0d * MathExt.sin(L1 - F)) + (318.0d * MathExt.sin(A2));
    }

    public static double getSumr(double D, double M, double M1, double F) {
        return ((((((((((((((((((((((((((((((((((((((((((((-2.0905355E7d * MathExt.cos(M1)) - (3699111.0d * MathExt.cos((2.0d * D) - M1))) - (2955968.0d * MathExt.cos(2.0d * D))) - (569925.0d * MathExt.cos(2.0d * M1))) + (48888.0d * MathExt.cos(M))) - (3149.0d * MathExt.cos(2.0d * F))) + (246158.0d * MathExt.cos((2.0d * D) - (2.0d * M1)))) - (152138.0d * MathExt.cos(((2.0d * D) - M) - M1))) - (170733.0d * MathExt.cos((2.0d * D) + M1))) - (204586.0d * MathExt.cos((2.0d * D) - M))) - (129620.0d * MathExt.cos(M - M1))) + (108743.0d * MathExt.cos(D))) + (104755.0d * MathExt.cos(M + M1))) + (10321.0d * MathExt.cos((2.0d * D) + (2.0d * F)))) + (79661.0d * MathExt.cos(M1 - (2.0d * F)))) - (34782.0d * MathExt.cos((4.0d * D) - M1))) - (23210.0d * MathExt.cos(3.0d * M1))) - (21636.0d * MathExt.cos((4.0d * D) - M1))) + (24208.0d * MathExt.cos(((2.0d * D) + M) - M1))) + (30824.0d * MathExt.cos((2.0d * D) + M))) - (8379.0d * MathExt.cos(D - M1))) - (16675.0d * MathExt.cos(D + M))) - (12831.0d * MathExt.cos(((2.0d * D) - M) + M1))) - (10445.0d * MathExt.cos((2.0d * D) + (2.0d * M1)))) - (11650.0d * MathExt.cos(4.0d * D))) + (14403.0d * MathExt.cos((2.0d * D) - (3.0d * M1)))) - (7003.0d * MathExt.cos(M - (2.0d * M1)))) + (10056.0d * MathExt.cos(((2.0d * D) - M) - (2.0d * M1)))) + (6322.0d * MathExt.cos(D + M1))) - (9884.0d * MathExt.cos((2.0d * D) + (2.0d * M1)))) + (5751.0d * MathExt.cos((2.0d * M1) + M))) - (4950.0d * MathExt.cos(((2.0d * D) - (2.0d * M)) - M1))) + (4130.0d * MathExt.cos(((2.0d * D) + M1) - (2.0d * F)))) - (3958.0d * MathExt.cos(((4.0d * D) - M) - M1))) + (3258.0d * MathExt.cos((3.0d * D) - M1))) + (2616.0d * MathExt.cos(((2.0d * D) + M) + M1))) - (1897.0d * MathExt.cos(((4.0d * D) - M) - (2.0d * M1)))) - (2117.0d * MathExt.cos((2.0d * M) - M1))) + (2354.0d * MathExt.cos(((2.0d * D) + (2.0d * D)) - M))) - (1423.0d * MathExt.cos((4.0d * D) - M1))) - (1117.0d * MathExt.cos(4.0d * M1))) - (1571.0d * MathExt.cos((4.0d * D) - M))) - (1739.0d * MathExt.cos(D - (2.0d * M1)))) - (4421.0d * MathExt.cos((2.0d * M1) - (2.0d * F)))) + (1165.0d * MathExt.cos((2.0d * M) + M1)) + (8752.0d * MathExt.cos(((2.0d * D) - M1) - (2.0d * F)));
    }

    public static double getSumb(double D, double M, double M1, double F, double A1, double A3, double L1) {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((5128122.0d * MathExt.sin(F)) + (280602.0d * MathExt.sin(M1 + F))) + (277693.0d * MathExt.sin(M1 - F))) + (173237.0d * MathExt.sin((2.0d * D) - F))) + (55413.0d * MathExt.sin(((2.0d * D) - M1) + F))) + (46271.0d * MathExt.sin(((2.0d * D) - M1) - F))) + (32573.0d * MathExt.sin((2.0d * D) - F))) + (17198.0d * MathExt.sin((2.0d * M1) + F))) + (9266.0d * MathExt.sin(((2.0d * D) + M1) - F))) + (8822.0d * MathExt.sin((2.0d * M1) - F))) + (8216.0d * MathExt.sin(((2.0d * D) - M) - F))) + (4324.0d * MathExt.sin(((2.0d * D) - (2.0d * M1)) - F))) + (4200.0d * MathExt.sin(((2.0d * D) + M1) + F))) - (3359.0d * MathExt.sin(((2.0d * D) + M) - F))) + (2463.0d * MathExt.sin((((2.0d * D) - M) - M1) + F))) + (2211.0d * MathExt.sin(((2.0d * D) - M) + F))) + (2065.0d * MathExt.sin((((2.0d * D) - M) - M1) - F))) - (1870.0d * MathExt.sin((M - M1) - F))) + (1828.0d * MathExt.sin(((4.0d * D) - M1) - F))) - (1794.0d * MathExt.sin(M + F))) - (1749.0d * MathExt.sin(2.0d * F))) - (1565.0d * MathExt.sin((M - M1) + F))) - (1491.0d * MathExt.sin(D - F))) - (1475.0d * MathExt.sin((M + M1) + F))) - (1410.0d * MathExt.sin((M + M1) - F))) - (1344.0d * MathExt.sin(M - F))) - (1335.0d * MathExt.sin(D - F))) + (1107.0d * MathExt.sin((3.0d * M1) - F))) + (1021.0d * MathExt.sin((4.0d * D) - F))) + (833.0d * MathExt.sin(((4.0d * D) - M1) + F))) + (777.0d * MathExt.sin(M1 - (3.0d * F)))) + (671.0d * MathExt.sin((-2.0d * M1) + F))) + (607.0d * MathExt.sin((2.0d * D) - (3.0d * F)))) + (596.0d * MathExt.sin(((2.0d * D) + (2.0d * M1)) - F))) + (491.0d * MathExt.sin((((2.0d * D) - M) + M1) - F))) - (451.0d * MathExt.sin(((2.0d * D) - (2.0d * M1)) + F))) + (439.0d * MathExt.sin((3.0d * M1) - F))) + (422.0d * MathExt.sin(((2.0d * D) + (2.0d * M1)) + F))) + (421.0d * MathExt.sin(((2.0d * D) - (3.0d * M1)) - F))) - (366.0d * MathExt.sin((((2.0d * D) + M) - M1) + F))) - (351.0d * MathExt.sin(((2.0d * D) + M) + F))) + (331.0d * MathExt.sin((4.0d * D) + F))) + (315.0d * MathExt.sin((((2.0d * D) - M) + M1) + F))) + (302.0d * MathExt.sin(((2.0d * D) - M) - F))) - (283.0d * MathExt.sin(M1 - (3.0d * F)))) - (229.0d * MathExt.sin((((2.0d * D) + M) + M1) + F))) + (223.0d * MathExt.sin((D + M) + F))) + (223.0d * MathExt.sin((D + M) - F))) - (220.0d * MathExt.sin((M - (2.0d * M1)) - F))) - (220.0d * MathExt.sin((((2.0d * D) + M) - M1) - F))) - (185.0d * MathExt.sin((D + M1) + F))) + (181.0d * MathExt.sin(((2.0d * D) - (2.0d * M1)) - F))) - (177.0d * MathExt.sin(((2.0d * M1) + M) + F))) + (176.0d * MathExt.sin(((4.0d * D) - (2.0d * M1)) - F))) + (166.0d * MathExt.sin((((4.0d * D) - M) - M1) - F))) - (164.0d * MathExt.sin((D + M1) - F))) + (132.0d * MathExt.sin(((4.0d * D) + M1) - F))) - (119.0d * MathExt.sin((D - M1) - F))) + (115.0d * MathExt.sin(((4.0d * D) - M) - F))) + (107.0d * MathExt.sin(((2.0d * D) - (2.0d * M)) + F))) - (2235.0d * MathExt.sin(L1))) + (382.0d * MathExt.sin(A3))) + (175.0d * MathExt.sin(A1 - F))) + (175.0d * MathExt.sin(A1 + F))) + (127.0d * MathExt.sin(L1 - M1))) - (115.0d * MathExt.sin(L1 + M1));
    }
}
