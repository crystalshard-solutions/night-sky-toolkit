package com.crystalshard.tables;

public class SatelliteECI {
    public SatelliteVector position;
    public SatelliteVector velocity;

    public SatelliteECI() {
        this.position = new SatelliteVector();
        this.velocity = new SatelliteVector();
    }

    public SatelliteECI(SatelliteVector pos, SatelliteVector vel) {
        this.position = pos;
        this.velocity = vel;
    }

    public SatelliteECI(SatelliteVector pos) {
        this.position = pos;
        this.velocity = new SatelliteVector();
    }

    public SatelliteECI(SatelliteGeoCoord geo, double jd) {
        double lat = geo.latitudeRad;
        double lon = geo.longitudeRad;
        double alt = geo.altitude;
        double theta = SatelliteConstants.toLmst(jd, lon);
        double c2 = 1.0d / Math.sqrt(1.0d + ((SatelliteConstants.F * (SatelliteConstants.F - 2.0d)) * MathExt.sqr(Math.sin(lat))));
        double s = MathExt.sqr(1.0d - SatelliteConstants.F) * c2;
        double achcp = ((SatelliteConstants.Xkmper * c2) + alt) * Math.cos(lat);
        this.position = new SatelliteVector();
        this.position.X = Math.cos(theta) * achcp;
        this.position.Y = Math.sin(theta) * achcp;
        this.position.Z = ((SatelliteConstants.Xkmper * s) + alt) * Math.sin(lat);
        this.position.W = Math.sqrt(MathExt.sqr(this.position.X) + MathExt.sqr(this.position.Y) + MathExt.sqr(this.position.Z));
        this.velocity = new SatelliteVector();
        double mfactor = MathExt.TwoPi * (SatelliteConstants.OmegaE / SatelliteConstants.SecPerDay);
        this.velocity.X = (-mfactor) * this.position.Y;
        this.velocity.Y = this.position.X * mfactor;
        this.velocity.Z = 0.0d;
        this.velocity.W = Math.sqrt(MathExt.sqr(this.velocity.X) + MathExt.sqr(this.velocity.Y));
    }

    public void scalePosVector(double factor) {
        this.position.mul(factor);
    }

    public void scaleVelVector(double factor) {
        this.velocity.mul(factor);
    }

    public String toString() {
        return "km:(" + this.position.X + "," + this.position.Y + "," + this.position.Z + ") km/s:(" + this.velocity.X + "," + this.velocity.Y + "," + this.velocity.Z + ")";
    }
}
