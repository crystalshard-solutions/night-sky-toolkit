package com.crystalshard.tables;

import com.crystalshard.units.Length;

public class Telescope {
    public static double getFRatio(double focalLen, double aperture) {
        return focalLen / aperture;
    }

    public static double getFocalLen(double fRatio, double aperture) {
        return fRatio * aperture;
    }

    public static double getAperture(double fRatio, double focalLen) {
        return focalLen / fRatio;
    }

    public static double getResolvingPower(double aperture) {
        return 120.0d / aperture;
    }

    public static double getWavelengthAiry(double airyDiam, double apertureAiry) {
        return Length.MetersToNM((MathExt.degToRad(airyDiam / 3600.0d) * Length.MMToMeters(apertureAiry)) / 1.22d);
    }

    public static double getApertureAiry(double airyDiam, double wavelengthAiry) {
        return Length.MetersToMM((Length.NMToMeters(wavelengthAiry) * 1.22d) / MathExt.degToRad(airyDiam / 3600.0d));
    }

    public static double getAiryDiam(double apertureAiry, double wavelengthAiry) {
        return MathExt.radToDeg(((Length.NMToMeters(wavelengthAiry) * 1.22d) / Length.MMToMeters(apertureAiry)) * 3600.0d);
    }

    public static double getTransitTime(double fieldOfView) {
        return 240.0d * fieldOfView;
    }

    public static double getTeleFocalLenMag(double EPFocalLen, double mag) {
        return EPFocalLen * mag;
    }

    public static double getEPFocalLenMag(double teleFocalLen, double mag) {
        return teleFocalLen / mag;
    }

    public static double getMagnification(double teleFocalLen, double EPFocalLen) {
        return teleFocalLen / EPFocalLen;
    }

    public static double getExitPupil(double aperture, double magnification) {
        return aperture / magnification;
    }

    public static double getFieldOfView(double apparentFieldOfView, double magnification) {
        return apparentFieldOfView / magnification;
    }

    public static double getLimitingMagnitude(double aperture) {
        return 2.0d + (5.0d * MathExt.log10(aperture));
    }
}
