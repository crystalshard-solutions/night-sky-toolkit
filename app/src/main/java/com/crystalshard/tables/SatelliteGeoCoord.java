package com.crystalshard.tables;

public class SatelliteGeoCoord {
    public double altitude;
    public double latitudeDeg;
    public double latitudeRad;
    public double longitudeDeg;
    public double longitudeRad;

    public SatelliteGeoCoord(SatelliteGeoCoord geo) {
        this.latitudeRad = geo.latitudeRad;
        this.longitudeRad = geo.longitudeRad;
        this.latitudeDeg = geo.latitudeDeg;
        this.longitudeDeg = geo.longitudeDeg;
        this.altitude = geo.altitude;
    }

    public SatelliteGeoCoord(double radLat, double radLon, double kmAlt) {
        this.latitudeRad = radLat;
        this.longitudeRad = radLon;
        this.latitudeDeg = MathExt.radToDeg(this.latitudeRad);
        this.longitudeDeg = MathExt.radToDeg(this.longitudeRad);
        this.altitude = kmAlt;
    }

    public SatelliteGeoCoord(SatelliteECI eci, double jd) {
        setGeoCoord(eci.position, (SatelliteConstants.acTan(eci.position.Y, eci.position.X) - SatelliteConstants.toGmst(jd)) % MathExt.TwoPi);
    }

    private void setGeoCoord(SatelliteVector pos, double theta) {
        double phi;
        double c2;
        double theta2 = theta % MathExt.TwoPi;
        if (theta2 < 0.0d) {
            theta2 += MathExt.TwoPi;
        }
        double r = Math.sqrt((pos.X * pos.X) + (pos.Y * pos.Y));
        double e2 = SatelliteConstants.F * (2.0d - SatelliteConstants.F);
        double lat = SatelliteConstants.acTan(pos.Z, r);
        do {
            phi = lat;
            c2 = 1.0d / Math.sqrt(1.0d - (MathExt.sqr(Math.sin(phi)) * e2));
            lat = SatelliteConstants.acTan(pos.Z + (SatelliteConstants.Xkmper * c2 * e2 * Math.sin(phi)), r);
        } while (Math.abs(lat - phi) > 1.0E-7d);
        this.latitudeRad = lat;
        this.longitudeRad = theta2;
        this.latitudeDeg = MathExt.radToDeg(this.latitudeRad);
        this.longitudeDeg = MathExt.radToDeg(this.longitudeRad);
        this.altitude = (r / Math.cos(lat)) - (SatelliteConstants.Xkmper * c2);
    }
}
