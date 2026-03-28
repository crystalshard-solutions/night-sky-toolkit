package com.crystalshard.tables;

public class Astrophotography {
    public static double getNewExposureTime(double originalExposureTime, double originalFRatio, double newFRatio) {
        return originalExposureTime / ((originalFRatio / newFRatio) * (originalFRatio / newFRatio));
    }

    public static double getCCDResolution(double pixelSizeMicrons, double telescopeFocalLength) {
        return 206.0d * (pixelSizeMicrons / telescopeFocalLength);
    }

    public static double getCCDOptimalFRatio(double pixelSizeMicrons, double workingWavelengthMicrons) {
        return 2.0d * (pixelSizeMicrons / workingWavelengthMicrons);
    }

    public static double getMaxUntrackedExposureTime(double focalLength, double objectDeclination) {
        return 1000.0d / (MathExt.cos(objectDeclination) * focalLength);
    }
}