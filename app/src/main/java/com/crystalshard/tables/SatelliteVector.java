package com.crystalshard.tables;

public class SatelliteVector {
    public double W;
    public double X;
    public double Y;
    public double Z;

    public SatelliteVector() {
    }

    public SatelliteVector(SatelliteVector v) {
        this.X = v.X;
        this.Y = v.Y;
        this.Z = v.Z;
        this.W = v.W;
    }

    public SatelliteVector(double x, double y, double z) {
        this.X = x;
        this.Y = y;
        this.Z = z;
    }

    public SatelliteVector(double x, double y, double z, double w) {
        this.X = x;
        this.Y = y;
        this.Z = z;
        this.W = w;
    }

    public void mul(double factor) {
        this.X *= factor;
        this.Y *= factor;
        this.Z *= factor;
        this.W *= Math.abs(factor);
    }

    public void sub(SatelliteVector vec) {
        this.X -= vec.X;
        this.Y -= vec.Y;
        this.Z -= vec.Z;
        this.W -= vec.W;
    }

    public double magnitude() {
        return Math.sqrt((this.X * this.X) + (this.Y * this.Y) + (this.Z * this.Z));
    }

    public double angle(SatelliteVector vec) {
        return Math.acos(dot(vec) / (magnitude() * vec.magnitude()));
    }

    public double dot(SatelliteVector vec) {
        return (this.X * vec.X) + (this.Y * vec.Y) + (this.Z * vec.Z);
    }

    public double distance(SatelliteVector vec) {
        return Math.sqrt(Math.pow(this.X - vec.X, 2.0d) + Math.pow(this.Y - vec.Y, 2.0d) + Math.pow(this.Z - vec.Z, 2.0d));
    }

    public void rotateX(double radians) {
        double y = this.Y;
        this.Y = (Math.cos(radians) * y) - (Math.sin(radians) * this.Z);
        this.Z = (Math.sin(radians) * y) + (Math.cos(radians) * this.Z);
    }

    public void rotateY(double radians) {
        double x = this.X;
        this.X = (Math.cos(radians) * x) + (Math.sin(radians) * this.Z);
        this.Z = ((-Math.sin(radians)) * x) + (Math.cos(radians) * this.Z);
    }

    public void rotateZ(double radians) {
        double x = this.X;
        this.X = (Math.cos(radians) * x) - (Math.sin(radians) * this.Y);
        this.Y = (Math.sin(radians) * x) + (Math.cos(radians) * this.Y);
    }

    public void translate(double x, double y, double z) {
        this.X += x;
        this.Y += y;
        this.Z += z;
    }
}
