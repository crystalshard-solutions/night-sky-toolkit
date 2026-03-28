package com.crystalshard.tables;

import java.util.Calendar;

public class Precession {
    public static EquatorialCoordinate getPrecession(Calendar date1, Calendar date2, double ra, double decl) {
        EquatorialCoordinate pos = new EquatorialCoordinate();
        double ra2 = ra * 15.0d;
        double JD1 = DateTime.getJulianDay(date1);
        double JD2 = DateTime.getJulianDay(date2);
        double T = (JD1 - 2451545.0d) / 36525.0d;
        double t = (JD2 - JD1) / 36525.0d;
        double z = (((2306.2181d + (1.39656d * T)) - ((1.39E-4d * T) * T)) * t) + ((1.09468d + (6.6E-5d * T)) * t * t) + (0.018203d * t * t * t);
        double zeta = (((((2306.2181d + (1.39656d * T)) - ((1.39E-4d * T) * T)) * t) + (((0.30188d - (3.44E-4d * T)) * t) * t)) + (((0.017998d * t) * t) * t)) / 3600.0d;
        double theta = (((((2004.3109d - (0.8533d * T)) - ((2.17E-4d * T) * T)) * t) - (((0.42665d + (2.17E-4d * T)) * t) * t)) - (((0.041833d * t) * t) * t)) / 3600.0d;
        double A = MathExt.cos(decl) * MathExt.sin(ra2 + zeta);
        double B = ((MathExt.cos(theta) * MathExt.cos(decl)) * MathExt.cos(ra2 + zeta)) - (MathExt.sin(theta) * MathExt.sin(decl));
        double az = MathExt.atan(A / B);
        pos.rightAscension = (MathExt.tanQuadrant(B, A, az) + (z / 3600.0d)) / 15.0d;
        if (Math.abs(decl) < 87.0d) {
            double C = (MathExt.sin(theta) * MathExt.cos(decl) * MathExt.cos(ra2 + zeta)) + (MathExt.cos(theta) * MathExt.sin(decl));
            pos.declination = MathExt.asin(C);
        } else {
            pos.declination = MathExt.acos(Math.sqrt((A * A) + (B * B)));
        }
        return pos;
    }
}