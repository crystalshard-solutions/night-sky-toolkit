package com.crystalshard.tables;

import android.annotation.SuppressLint;
import java.text.SimpleDateFormat;
import java.util.Calendar;

@SuppressLint({"SimpleDateFormat"})
public class General {
    public static double calcM0(double lst0, double longitude, EquatorialCoordinate equCoord1, EquatorialCoordinate equCoord2, EquatorialCoordinate equCoord3, double adjustment) {
        double m0 = MathExt.putIn1(((equCoord2.getRightAscensionDeg() - longitude) - lst0) / 360.0d);
        for (int i = 0; i < 3; i++) {
            double lst = MathExt.putIn360Deg(lst0 + (360.985647d * (m0 + adjustment)));
            m0 = MathExt.putIn1(m0 + (MathExt.putInPlusMinus180Deg((lst + longitude) - MathExt.extrapolate360Deg(m0, equCoord1.getRightAscensionDeg(), equCoord2.getRightAscensionDeg(), equCoord3.getRightAscensionDeg())) / 360.0d));
        }
        return (m0 + adjustment) * 24.0d;
    }

    public static double calcM1(double lst0, double longitude, double latitude, EquatorialCoordinate equCoord1, EquatorialCoordinate equCoord2, EquatorialCoordinate equCoord3, double H0, double standardAltitude, double adjustment) {
        double m1 = MathExt.putIn1(MathExt.putIn1(((equCoord2.getRightAscensionDeg() - longitude) - lst0) / 360.0d) - (H0 / 360.0d));
        for (int i = 0; i < 3; i++) {
            double lst = MathExt.putIn360Deg(lst0 + (360.985647d * m1));
            double ra = MathExt.extrapolate360Deg(m1, equCoord1.getRightAscensionDeg(), equCoord2.getRightAscensionDeg(), equCoord3.getRightAscensionDeg());
            double decl = MathExt.extrapolate(m1, equCoord1.declination, equCoord2.declination, equCoord3.declination);
            double localHourAngle = MathExt.putInPlusMinus180Deg((lst + longitude) - ra);
            m1 = MathExt.putIn1(m1 + ((MathExt.asin((MathExt.sin(latitude) * MathExt.sin(decl)) + ((MathExt.cos(decl) * MathExt.cos(latitude)) * MathExt.cos(localHourAngle))) - standardAltitude) / (((360.0d * MathExt.cos(decl)) * MathExt.cos(latitude)) * MathExt.sin(localHourAngle))));
        }
        return (m1 + adjustment) * 24.0d;
    }

    public static double calcM2(double lst0, double longitude, double latitude, EquatorialCoordinate equCoord1, EquatorialCoordinate equCoord2, EquatorialCoordinate equCoord3, double H0, double standardAltitude, double adjustment) {
        double m2 = MathExt.putIn1(MathExt.putIn1(((equCoord2.getRightAscensionDeg() - longitude) - lst0) / 360.0d) + (H0 / 360.0d));
        for (int i = 0; i < 3; i++) {
            double lst = MathExt.putIn360Deg(lst0 + (360.985647d * m2));
            double ra = MathExt.extrapolate360Deg(m2, equCoord1.getRightAscensionDeg(), equCoord2.getRightAscensionDeg(), equCoord3.getRightAscensionDeg());
            double decl = MathExt.extrapolate(m2, equCoord1.declination, equCoord2.declination, equCoord3.declination);
            double localHourAngle = MathExt.putInPlusMinus180Deg((lst + longitude) - ra);
            m2 = MathExt.putIn1(m2 + ((MathExt.asin((MathExt.sin(latitude) * MathExt.sin(decl)) + ((MathExt.cos(decl) * MathExt.cos(latitude)) * MathExt.cos(localHourAngle))) - standardAltitude) / (((360.0d * MathExt.cos(decl)) * MathExt.cos(latitude)) * MathExt.sin(localHourAngle))));
        }
        return (m2 + adjustment) * 24.0d;
    }

    public static String calcTransit(Calendar ut, double timezone, double longitude, double latitude, EquatorialCoordinate equCoord1, EquatorialCoordinate equCoord2, EquatorialCoordinate equCoord3) {
        double lst0 = DateTime.convertTimeToDec(DateTime.getApparentGSTFromUT(ut)) * 15.0d;
        if ((MathExt.sin(latitude) * MathExt.sin(equCoord2.declination)) / (MathExt.cos(latitude) * MathExt.cos(equCoord2.declination)) < -1.0d) {
            return "---";
        }
        double m0 = calcM0(lst0, longitude, equCoord1, equCoord2, equCoord3, 0.0d) + timezone;
        if (m0 > 24.0d) {
            m0 = calcM0(lst0, longitude, equCoord1, equCoord2, equCoord3, -1.0d) + timezone;
        } else if (m0 < 0.0d) {
            m0 = calcM0(lst0, longitude, equCoord1, equCoord2, equCoord3, 1.0d) + timezone;
        }
        return new SimpleDateFormat("HH:mm").format(DateTime.convertDecToTime(m0).getTime());
    }

    public static double calcTransitNum(Calendar ut, double timezone, double longitude, double latitude, EquatorialCoordinate equCoord1, EquatorialCoordinate equCoord2, EquatorialCoordinate equCoord3) {
        double lst0 = DateTime.convertTimeToDec(DateTime.getApparentGSTFromUT(ut)) * 15.0d;
        double m0 = calcM0(lst0, longitude, equCoord1, equCoord2, equCoord3, 0.0d) + timezone;
        if (m0 > 24.0d) {
            return calcM0(lst0, longitude, equCoord1, equCoord2, equCoord3, -1.0d) + timezone;
        }
        if (m0 < 0.0d) {
            return calcM0(lst0, longitude, equCoord1, equCoord2, equCoord3, 1.0d) + timezone;
        }
        return m0;
    }

    public static String calcRising(Calendar ut, double timezone, double longitude, double latitude, EquatorialCoordinate equCoord1, EquatorialCoordinate equCoord2, EquatorialCoordinate equCoord3, double standardAltitude) {
        double lst0 = DateTime.convertTimeToDec(DateTime.getApparentGSTFromUT(ut)) * 15.0d;
        double a = (MathExt.sin(standardAltitude) - (MathExt.sin(latitude) * MathExt.sin(equCoord2.declination))) / (MathExt.cos(latitude) * MathExt.cos(equCoord2.declination));
        if (a > 1.0d || a < -1.0d) {
            return "---";
        }
        double H0 = MathExt.putIn180Deg(MathExt.acos(a));
        double m1 = calcM1(lst0, longitude, latitude, equCoord1, equCoord2, equCoord3, H0, standardAltitude, 0.0d) + timezone;
        if (m1 > 24.0d) {
            m1 = calcM1(lst0, longitude, latitude, equCoord1, equCoord2, equCoord3, H0, standardAltitude, -1.0d) + timezone;
        } else if (m1 < 0.0d) {
            m1 = calcM1(lst0, longitude, latitude, equCoord1, equCoord2, equCoord3, H0, standardAltitude, 1.0d) + timezone;
        }
        Calendar time = DateTime.convertDecToTime(m1);
        return new SimpleDateFormat("HH:mm").format(time.getTime());
    }

    public static String calcSetting(Calendar ut, double timezone, double longitude, double latitude, EquatorialCoordinate equCoord1, EquatorialCoordinate equCoord2, EquatorialCoordinate equCoord3, double standardAltitude) {
        double lst0 = DateTime.convertTimeToDec(DateTime.getApparentGSTFromUT(ut)) * 15.0d;
        double a = (MathExt.sin(standardAltitude) - (MathExt.sin(latitude) * MathExt.sin(equCoord2.declination))) / (MathExt.cos(latitude) * MathExt.cos(equCoord2.declination));
        if (a > 1.0d || a < -1.0d) {
            return "---";
        }
        double H0 = MathExt.putIn180Deg(MathExt.acos(a));
        double m2 = calcM2(lst0, longitude, latitude, equCoord1, equCoord2, equCoord3, H0, standardAltitude, 0.0d) + timezone;
        if (m2 > 24.0d) {
            m2 = calcM2(lst0, longitude, latitude, equCoord1, equCoord2, equCoord3, H0, standardAltitude, -1.0d) + timezone;
        } else if (m2 < 0.0d) {
            m2 = calcM2(lst0, longitude, latitude, equCoord1, equCoord2, equCoord3, H0, standardAltitude, 1.0d) + timezone;
        }
        Calendar time = DateTime.convertDecToTime(m2);
        return new SimpleDateFormat("HH:mm").format(time.getTime());
    }

    public static double getApparentHeightRefraction(double trueHeight) {
        return (1.02d / MathExt.tan((10.3d / (5.11d + trueHeight)) + trueHeight)) / 60.0d;
    }

    public static double getTrueHeightRefraction(double trueHeight) {
        return (1.0d / MathExt.tan((7.31d / (4.4d + trueHeight)) + trueHeight)) / 60.0d;
    }

    public static double getAngularSeparation(double ra1, double decl1, double ra2, double decl2) {
        return MathExt.acos((MathExt.sin(decl1) * MathExt.sin(decl2)) + (MathExt.cos(decl1) * MathExt.cos(decl2) * MathExt.cos((ra1 - ra2) * 15.0d)));
    }

    public static double getRedshift(double originalWavelength, double observedWavelength) {
        return (observedWavelength - originalWavelength) / originalWavelength;
    }

    public static double getRedshiftDistance(double redshift) {
        return (Constant.SPEED_OF_LIGHT * redshift) / Constant.HUBBLE_CONSTANT;
    }

    public static double getHubbleDistanceFromVelocity(double velocity) {
        return velocity / Constant.HUBBLE_CONSTANT;
    }

    public static double getRedshiftVelocity(double redshift) {
        return Constant.SPEED_OF_LIGHT * redshift;
    }

    public static double getSpecialRelativisticRedshiftVelocity(double redshift) {
        return ((((1.0d + redshift) * (1.0d + redshift)) - 1.0d) / (((1.0d + redshift) * (1.0d + redshift)) + 1.0d)) * Constant.SPEED_OF_LIGHT;
    }

    public static double getHubbleVelocity(double distance) {
        return Constant.HUBBLE_CONSTANT * distance;
    }

    public static double getHubbleDistance(double redshift) {
        return (Constant.SPEED_OF_LIGHT / Constant.HUBBLE_CONSTANT) * Math.log(1.0d + redshift);
    }
}
