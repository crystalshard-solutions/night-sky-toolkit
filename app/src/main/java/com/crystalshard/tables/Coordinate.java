package com.crystalshard.tables;

import android.content.Context;

import com.crystalshard.nightskytoolkit.R;

import java.util.Calendar;

public class Coordinate {
    public static double convertDMSToDec(int deg, int min, double sec) {
        return new DMS(deg, min, sec).getDecFormat();
    }

    public static DMS convertDecToDMS(double val) {
        return new DMS(val);
    }

    public static double convertHMSToDec(int hour, int min, double sec) {
        return new HMS(hour, min, sec).getDecFormat();
    }

    public static HMS convertDecToHMS(double val) {
        return new HMS(val);
    }

    public static DMS convHMSToDMS(HMS hms) {
        return new DMS(hms.getDecFormat() * 15.0d);
    }

    public static HMS convertDMSToHMS(DMS dms) {
        return new HMS(dms.getDecFormat() / 15.0d);
    }

    public static double getBearing(HorizonCoordinate coordinate1, HorizonCoordinate coordinate2) {
        double y = MathExt.sin(coordinate2.azimuth - coordinate1.azimuth) * MathExt.cos(coordinate2.altitude);
        double x = (MathExt.cos(coordinate1.altitude) * MathExt.sin(coordinate2.altitude)) - ((MathExt.sin(coordinate1.altitude) * MathExt.cos(coordinate2.altitude)) * MathExt.cos(coordinate2.azimuth - coordinate1.azimuth));
        return MathExt.putIn360Deg(MathExt.tanQuadrant(x, y, MathExt.atan(y / x)));
    }

    public static EclipticCoordinate convertEquToEcl(double oblique, EquatorialCoordinate equCoord) {
        EclipticCoordinate eclCoord = new EclipticCoordinate();
        eclCoord.latitude = MathExt.asin((MathExt.sin(equCoord.declination) * MathExt.cos(oblique)) - ((MathExt.cos(equCoord.declination) * MathExt.sin(oblique)) * MathExt.sin(equCoord.rightAscension * 15.0d)));
        double Y = (MathExt.sin(equCoord.rightAscension * 15.0d) * MathExt.cos(oblique)) + (MathExt.tan(equCoord.declination) * MathExt.sin(oblique));
        double X = MathExt.cos(equCoord.rightAscension * 15.0d);
        eclCoord.longitude = MathExt.atan(Y / X);
        eclCoord.longitude = MathExt.tanQuadrant(X, Y, eclCoord.longitude);
        return eclCoord;
    }

    public static EquatorialCoordinate convertEclToEqu(double obliquity, EclipticCoordinate eclCoord) {
        EquatorialCoordinate equCoord = new EquatorialCoordinate();
        equCoord.declination = MathExt.asin((MathExt.sin(eclCoord.latitude) * MathExt.cos(obliquity)) + (MathExt.cos(eclCoord.latitude) * MathExt.sin(obliquity) * MathExt.sin(eclCoord.longitude)));
        double Y = (MathExt.sin(eclCoord.longitude) * MathExt.cos(obliquity)) - (MathExt.tan(eclCoord.latitude) * MathExt.sin(obliquity));
        double X = MathExt.cos(eclCoord.longitude);
        equCoord.rightAscension = MathExt.atan(Y / X);
        equCoord.rightAscension = MathExt.tanQuadrant(X, Y, equCoord.rightAscension);
        equCoord.rightAscension /= 15.0d;
        return equCoord;
    }

    public static HorizonCoordinate convertEquToHor(Calendar date, double longitude, double latitude, EquatorialCoordinate equCoord) {
        EquatorialHourAngleCoordinate equHACoord = new EquatorialHourAngleCoordinate();
        equHACoord.declination = equCoord.declination;
        equHACoord.hourAngle = convertRightAscensionToHourAngle(equCoord.rightAscension, date, longitude) * 15.0d;
        HorizonCoordinate horCoord = new HorizonCoordinate();
        double sinAlt = (MathExt.sin(latitude) * MathExt.sin(equHACoord.declination)) + (MathExt.cos(equHACoord.declination) * MathExt.cos(latitude) * MathExt.cos(equHACoord.hourAngle));
        horCoord.altitude = MathExt.asin(sinAlt);
        double Y = MathExt.cos(equHACoord.declination) * MathExt.cos(latitude) * MathExt.sin(equHACoord.hourAngle) * -1.0d;
        double X = MathExt.sin(equHACoord.declination) - (MathExt.sin(latitude) * sinAlt);
        horCoord.azimuth = MathExt.atan(Y / X);
        horCoord.azimuth = MathExt.tanQuadrant(X, Y, horCoord.azimuth);
        horCoord.azimuth = MathExt.putIn360Deg(horCoord.azimuth);
        return horCoord;
    }

    public static EquatorialCoordinate convertHorToEqu(Calendar date, double longitude, double latitude, HorizonCoordinate horCoord) {
        EquatorialHourAngleCoordinate equHACoord = new EquatorialHourAngleCoordinate();
        double sinDecl = (MathExt.sin(horCoord.altitude) * MathExt.sin(latitude)) - ((MathExt.cos(latitude) * MathExt.cos(horCoord.altitude)) * MathExt.cos(horCoord.azimuth - 180.0d));
        equHACoord.declination = MathExt.asin(sinDecl);
        double Y = MathExt.cos(horCoord.altitude) * MathExt.cos(latitude) * MathExt.sin(horCoord.azimuth) * -1.0d;
        double X = MathExt.sin(horCoord.altitude) - (MathExt.sin(latitude) * sinDecl);
        equHACoord.hourAngle = MathExt.atan(Y / X);
        equHACoord.hourAngle = MathExt.tanQuadrant(X, Y, equHACoord.hourAngle);
        equHACoord.hourAngle = MathExt.putIn360Deg(equHACoord.hourAngle);
        EquatorialCoordinate equCoord = new EquatorialCoordinate();
        equCoord.declination = equHACoord.declination;
        equCoord.rightAscension = convertHourAngleToRightAscension(equHACoord.hourAngle / -15.0d, date, longitude);
        return equCoord;
    }

    public static void convertHorToEqu(Calendar date, double longitude, double latitude, HorizonCoordinate horCoord, EquatorialCoordinate equCoord) {
        if (equCoord == null) {
            equCoord = new EquatorialCoordinate();
        }
        double sinDecl = (MathExt.sin(horCoord.altitude) * MathExt.sin(latitude)) - ((MathExt.cos(latitude) * MathExt.cos(horCoord.altitude)) * MathExt.cos(horCoord.azimuth - 180.0d));
        equCoord.declination = MathExt.asin(sinDecl);
        double Y = MathExt.cos(horCoord.altitude) * MathExt.cos(latitude) * MathExt.sin(horCoord.azimuth) * -1.0d;
        double X = MathExt.sin(horCoord.altitude) - (MathExt.sin(latitude) * sinDecl);
        equCoord.rightAscension = convertHourAngleToRightAscension(MathExt.putIn360Deg(MathExt.tanQuadrant(X, Y, MathExt.atan(Y / X))) / -15.0d, date, longitude);
    }

    public static GalacticCoordinate convertEquToGal(EquatorialCoordinate equCoord) {
        GalacticCoordinate galCoord = new GalacticCoordinate();
        double RADiff = 192.25d - (equCoord.rightAscension * 15.0d);
        galCoord.B = MathExt.asin((MathExt.cos(equCoord.declination) * MathExt.cos(27.4d) * MathExt.cos(RADiff)) + (MathExt.sin(equCoord.declination) * MathExt.sin(27.4d)));
        double Y = MathExt.sin(RADiff);
        double X = (MathExt.cos(RADiff) * MathExt.sin(27.4d)) - (MathExt.tan(equCoord.declination) * MathExt.cos(27.4d));
        galCoord.L = MathExt.atan(Y / X);
        galCoord.L = MathExt.tanQuadrant(X, Y, galCoord.L);
        galCoord.L = 303.0d - galCoord.L;
        galCoord.L = MathExt.putIn360Deg(galCoord.L);
        return galCoord;
    }

    public static EquatorialCoordinate convertGalToEqu(GalacticCoordinate galCoord) {
        EquatorialCoordinate equCoord = new EquatorialCoordinate();
        double LDiff = galCoord.L - 123.0d;
        equCoord.declination = MathExt.asin((MathExt.cos(galCoord.B) * MathExt.cos(27.4d) * MathExt.cos(LDiff)) + (MathExt.sin(galCoord.B) * MathExt.sin(27.4d)));
        double Y = MathExt.sin(LDiff);
        double X = (MathExt.cos(LDiff) * MathExt.sin(27.4d)) - (MathExt.tan(galCoord.B) * MathExt.cos(27.4d));
        equCoord.rightAscension = MathExt.atan(Y / X);
        equCoord.rightAscension = MathExt.tanQuadrant(X, Y, equCoord.rightAscension);
        equCoord.rightAscension += 12.25d;
        equCoord.rightAscension = MathExt.putIn360Deg(equCoord.rightAscension);
        equCoord.rightAscension /= 15.0d;
        return equCoord;
    }

    public static double convertRightAscensionToHourAngle(double RA, Calendar ut, double longitude) {
        return MathExt.putIn24Hour(DateTime.convertTimeToDec(DateTime.getMeanLSTFromUT(ut, longitude)) - RA);
    }

    public static double convertHourAngleToRightAscension(double HA, Calendar ut, double longitude) {
        return MathExt.putIn24Hour(DateTime.convertTimeToDec(DateTime.getMeanLSTFromUT(ut, longitude)) + HA);
    }

    public static String getCurrentConstellation(Context context, double oblique, EquatorialCoordinate equRACoord) {
        EclipticCoordinate eclCoord = convertEquToEcl(oblique, equRACoord);
        if (eclCoord.longitude < 33.18d) {
            return context.getResources().getString(R.string.pisces_name);
        }
        if (eclCoord.longitude < 51.16d) {
            return context.getResources().getString(R.string.aries_name);
        }
        if (eclCoord.longitude < 93.44d) {
            return context.getResources().getString(R.string.taurus_name);
        }
        if (eclCoord.longitude < 119.48d) {
            return context.getResources().getString(R.string.gemini_name);
        }
        if (eclCoord.longitude < 135.3d) {
            return context.getResources().getString(R.string.cancer_name);
        }
        if (eclCoord.longitude < 173.34d) {
            return context.getResources().getString(R.string.leo_name);
        }
        if (eclCoord.longitude < 224.17d) {
            return context.getResources().getString(R.string.virgo_name);
        }
        if (eclCoord.longitude < 242.57d) {
            return context.getResources().getString(R.string.libra_name);
        }
        if (eclCoord.longitude < 271.26d) {
            return context.getResources().getString(R.string.scorpius_name);
        }
        if (eclCoord.longitude < 302.49d) {
            return context.getResources().getString(R.string.sagittarius_name);
        }
        if (eclCoord.longitude < 311.72d) {
            return context.getResources().getString(R.string.capricornus_name);
        }
        if (eclCoord.longitude < 348.58d) {
            return context.getResources().getString(R.string.aquarius_name);
        }
        return context.getResources().getString(R.string.pisces_name);
    }
}
