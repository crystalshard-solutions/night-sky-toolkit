package com.crystalshard.tables;

import java.util.Calendar;

public class SatelliteOrbit {
    public double apogeeKM;
    public double ascendingNode;
    public double axisSemiMajorAE;
    public double axisSemiMajorKM = (SatelliteConstants.Xkmper * (this.axisSemiMajorAE - SatelliteConstants.Ae));
    public double axisSemiMinorAE;
    public double bStar;
    public double eccentricity;
    public double epochJD;
    public double inclination;
    public double meanAnomaly;
    public double meanMotionRadPerMin;
    public double meanMotionTLE;
    NoradBase noradModel;
    public double perigeeArg;
    public double perigeeKM;
    public double period;

    public SatelliteOrbit(double inclination2, double eccentricity2, double meanMotion, double bStar2, double perigeeArg2, double ascendingNode2, double meanAnomaly2, double epochJD2) {
        this.inclination = inclination2;
        this.eccentricity = eccentricity2;
        this.meanMotionTLE = meanMotion;
        this.meanAnomaly = meanAnomaly2;
        this.perigeeArg = perigeeArg2;
        this.ascendingNode = ascendingNode2;
        this.bStar = bStar2;
        this.epochJD = epochJD2;
        double rpmin = (this.meanMotionTLE * MathExt.TwoPi) / SatelliteConstants.MinPerDay;
        double a1 = Math.pow(SatelliteConstants.Xke / rpmin, 0.6666666666666666d);
        double e = this.eccentricity;
        double temp = ((1.5d * SatelliteConstants.Ck2) * ((3.0d * MathExt.sqr(Math.cos(this.inclination))) - 1.0d)) / Math.pow(1.0d - (e * e), 1.5d);
        double delta1 = temp / (a1 * a1);
        double a0 = a1 * (1.0d - ((0.3333333333333333d + ((1.0d + (1.654320987654321d * delta1)) * delta1)) * delta1));
        double delta0 = temp / (a0 * a0);
        this.meanMotionRadPerMin = rpmin / (1.0d + delta0);
        this.axisSemiMajorAE = a0 / (1.0d - delta0);
        this.axisSemiMinorAE = this.axisSemiMajorAE * Math.sqrt(1.0d - (e * e));
        this.perigeeKM = SatelliteConstants.Xkmper * ((this.axisSemiMajorAE * (1.0d - e)) - SatelliteConstants.Ae);
        this.apogeeKM = SatelliteConstants.Xkmper * ((this.axisSemiMajorAE * (1.0d + e)) - SatelliteConstants.Ae);
        if (this.meanMotionRadPerMin == 0.0d) {
            this.period = 0.0d;
        } else {
            this.period = (MathExt.TwoPi / this.meanMotionRadPerMin) * 60.0d;
        }
        if (this.period >= 15300.0d) {
            this.noradModel = new NoradSDP4(MathExt.degToRad(this.inclination), this.eccentricity, this.axisSemiMajorAE, this.meanMotionRadPerMin, this.bStar, MathExt.degToRad(this.perigeeArg), MathExt.degToRad(this.ascendingNode), MathExt.degToRad(this.meanAnomaly), this.epochJD);
        } else {
            this.noradModel = new NoradSGP4(MathExt.degToRad(this.inclination), this.eccentricity, this.axisSemiMajorAE, this.meanMotionRadPerMin, this.bStar, MathExt.degToRad(this.perigeeArg), MathExt.degToRad(this.ascendingNode), MathExt.degToRad(this.meanAnomaly), this.epochJD);
        }
    }

    public SatelliteECITime getPositionA(double minutesPastEpoch) throws Exception {
        SatelliteECITime eci = this.noradModel.getPosition(minutesPastEpoch);
        double radiusAe = SatelliteConstants.Xkmper / SatelliteConstants.Ae;
        eci.scalePosVector(radiusAe);
        eci.scaleVelVector((SatelliteConstants.MinPerDay / 86400.0d) * radiusAe);
        return eci;
    }

    public SatelliteECITime getPosition(Calendar utc) throws Exception {
        return getPositionA((DateTime.getJulianDay(utc) - this.epochJD) * 3600.0d);
    }

    public SatelliteECITime getPosition(double jd) throws Exception {
        return getPositionA((jd - this.epochJD) * 3600.0d);
    }

    public SatelliteECITime getSitePosition(double jd, double longitude, double latitude) {
        return new SatelliteECITime(new SatelliteGeoCoord(MathExt.degToRad(latitude), MathExt.degToRad(longitude), 0.0d), jd);
    }

    public SatelliteTopoCoord getLookAngle(SatelliteECITime eci, double longitude, double latitude) {
        SatelliteECITime eciSite = getSitePosition(eci.julianDate, longitude, latitude);
        SatelliteVector vecRgRate = new SatelliteVector(eci.velocity.X - eciSite.velocity.X, eci.velocity.Y - eciSite.velocity.Y, eci.velocity.Z - eciSite.velocity.Z);
        double x = eci.position.X - eciSite.position.X;
        double y = eci.position.Y - eciSite.position.Y;
        double z = eci.position.Z - eciSite.position.Z;
        SatelliteVector vecRange = new SatelliteVector(x, y, z, Math.sqrt(MathExt.sqr(x) + MathExt.sqr(y) + MathExt.sqr(z)));
        double theta = SatelliteConstants.toLmst(eci.julianDate, MathExt.degToRad(longitude));
        double sin_lat = Math.sin(MathExt.degToRad(latitude));
        double cos_lat = Math.cos(MathExt.degToRad(latitude));
        double sin_theta = Math.sin(theta);
        double cos_theta = Math.cos(theta);
        double top_s = (((sin_lat * cos_theta) * vecRange.X) + ((sin_lat * sin_theta) * vecRange.Y)) - (vecRange.Z * cos_lat);
        double top_e = ((-sin_theta) * vecRange.X) + (vecRange.Y * cos_theta);
        double top_z = (cos_lat * cos_theta * vecRange.X) + (cos_lat * sin_theta * vecRange.Y) + (vecRange.Z * sin_lat);
        double az = Math.atan((-top_e) / top_s);
        if (top_s > 0.0d) {
            az += 3.141592653589793d;
        }
        if (az < 0.0d) {
            az += 6.283185307179586d;
        }
        return new SatelliteTopoCoord(az, Math.asin(top_z / vecRange.W), vecRange.W, (((vecRange.X * vecRgRate.X) + (vecRange.Y * vecRgRate.Y)) + (vecRange.Z * vecRgRate.Z)) / vecRange.W);
    }
}
