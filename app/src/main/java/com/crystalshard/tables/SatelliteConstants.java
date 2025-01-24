package com.crystalshard.tables;

public class SatelliteConstants {
    public static double Ae = 1.0d;
    public static double Au = 1.4959787E8d;
    public static double J2 = 0.0010826158d;
    public static double J3 = -2.53881E-6d;
    public static double J4 = -1.65597E-6d;
    public static double Ck2 = (J2 / 2.0d);
    public static double Ck4 = ((-3.0d * J4) / 8.0d);
    public static double DaySidereal = 86164.09d;
    public static double DaySolar = 86400.0d;
    public static double DegreesPerRad = 57.29577951308232d;
    public static double EPOCH_JAN0_12H_1900 = 2415020.0d;
    public static double EPOCH_JAN1_00H_1900 = 2415020.5d;
    public static double EPOCH_JAN1_12H_1900 = 2415021.0d;
    public static double EPOCH_JAN1_12H_2000 = 2451545.0d;
    public static double EarthDiam = 12800.0d;
    public static double F = 0.003352779454167505d;
    public static double Ge = 398600.8d;
    public static double GeoSyncAlt = 42241.892d;
    public static double Gm = 398601.2d;
    public static double Xkmper = 6378.135d;
    public static double S = (Ae + (78.0d / Xkmper));
    public static double MinPerDay = 1440.0d;
    public static double OmegaE = 1.00273790934d;
    public static double Qo = (Ae + (120.0d / Xkmper));
    public static double Qoms2t = Math.pow(Qo - S, 4.0d);
    public static double RadsPerDegree = 0.017453292519943295d;
    public static double SecPerDay = 86400.0d;
    public static double Sr = 696000.0d;
    public static double Xj3 = J3;
    public static double Xke = Math.sqrt((3600.0d * Ge) / ((Xkmper * Xkmper) * Xkmper));


    public static double Fmod2p(double arg) {
        double modu = arg % MathExt.TwoPi;
        if (modu < 0.0d) {
            return modu + MathExt.TwoPi;
        }
        return modu;
    }

    public static double acTan(double sinx, double cosx) {
        if (cosx == 0.0d) {
            if (sinx > 0.0d) {
                return 1.5707963267948966d;
            }
            return 4.71238898038469d;
        } else if (cosx > 0.0d) {
            return Math.atan(sinx / cosx);
        } else {
            return 3.141592653589793d + Math.atan(sinx / cosx);
        }
    }

    public static double toGmst(double jd) {
        double UT = (0.5d + jd) % 1.0d;
        double TU = ((jd - EPOCH_JAN1_12H_2000) - UT) / 36525.0d;
        double GMST = (((SecPerDay * OmegaE) * UT) + (24110.54841d + ((8640184.812866d + ((0.093104d - (6.2E-6d * TU)) * TU)) * TU))) % SecPerDay;
        if (GMST < 0.0d) {
            GMST += SecPerDay;
        }
        return MathExt.TwoPi * (GMST / SecPerDay);
    }

    public static double toLmst(double jd, double lon) {
        return (toGmst(jd) + lon) % MathExt.TwoPi;
    }
}
