package com.crystalshard.tables;

import android.content.Context;

import com.crystalshard.nightskytoolkit.R;

import java.util.ArrayList;
import java.util.List;

public class Eclipses {
    private static double calcK(double year) {
        return (year - 2000.0d) * 12.3685d;
    }

    private static double calcP(double E, double sunM, double moonM, double F1) {
        return (((((0.0d + ((0.207d * E) * MathExt.sin(sunM))) + ((0.0024d * E) * MathExt.sin(2.0d * sunM))) - (0.0392d * MathExt.sin(moonM))) + (0.0116d * MathExt.sin(2.0d * moonM))) - ((0.0073d * E) * MathExt.sin(moonM + sunM))) + (0.0067d * E * MathExt.sin(moonM - sunM)) + (0.0118d * MathExt.sin(2.0d * F1));
    }

    private static double calcQ(double E, double sunM, double moonM) {
        return ((((5.2207d - ((0.0048d * E) * MathExt.cos(sunM))) + ((0.002d * E) * MathExt.cos(2.0d * sunM))) - (0.3299d * MathExt.cos(moonM))) - ((0.006d * E) * MathExt.cos(moonM + sunM))) + (0.0041d * E * MathExt.cos(moonM - sunM));
    }

    private static double calcW(double F1) {
        return Math.abs(MathExt.cos(F1));
    }

    private static double calcGamma(double E, double sunM, double moonM, double F1) {
        return ((MathExt.cos(F1) * calcP(E, sunM, moonM, F1)) + (MathExt.sin(F1) * calcQ(E, sunM, moonM))) * (1.0d - (0.0048d * calcW(F1)));
    }

    private static double calcMu(double E, double sunM, double moonM) {
        return (((0.0059d + ((0.0046d * E) * MathExt.cos(sunM))) - (0.0182d * MathExt.cos(moonM))) + (4.0E-4d * MathExt.cos(2.0d * moonM))) - (5.0E-4d * MathExt.cos(moonM + sunM));
    }

    private static double calcTimeCorrection(double E, double sunM, double moonM, double F1, double A1, double ascNode, String type) {
        double t;
        if (type.equals("lunar")) {
            t = (0.0d - (0.4065d * MathExt.sin(moonM))) + (0.1727d * E * MathExt.sin(sunM));
        } else {
            t = (0.0d - (0.4075d * MathExt.sin(moonM))) + (0.1721d * E * MathExt.sin(sunM));
        }
        return (((((((((((((t + (0.0161d * MathExt.sin(2.0d * moonM))) - (0.0097d * MathExt.sin(2.0d * F1))) + ((0.0073d * E) * MathExt.sin(moonM - sunM))) - ((0.005d * E) * MathExt.sin(moonM + sunM))) - (0.0023d * MathExt.sin(moonM - (2.0d * F1)))) + ((0.0021d * E) * MathExt.sin(2.0d * sunM))) + (0.0012d * MathExt.sin((2.0d * F1) + moonM))) + ((6.0E-4d * E) * MathExt.sin((2.0d * moonM) + sunM))) - (4.0E-4d * MathExt.sin(3.0d * moonM))) - ((3.0E-4d * E) * MathExt.sin((2.0d * F1) + sunM))) + (3.0E-4d * MathExt.sin(A1))) - ((2.0E-4d * E) * MathExt.sin(sunM - (2.0d * F1)))) - ((2.0E-4d * E) * MathExt.sin((2.0d * moonM) - sunM))) - (2.0E-4d * MathExt.sin(ascNode));
    }

    public static List<EclipseData> getLunarEclipses(Context context, int year) {
        String eclipseType;
        double totalPhaseSemiduration;
        double partialPhaseSemiduration;
        ArrayList arrayList = new ArrayList();
        double startK = Math.ceil(calcK((double) year) - 0.5d) + 0.5d;
        double endK = Math.floor(calcK(((double) year) + 0.99d) + 0.5d) - 0.5d;
        for (double k = startK; k <= endK; k += 1.0d) {
            double T = k / 1236.85d;
            double sunM = MathExt.putIn360Deg(((2.5534d + (29.10535669d * k)) - ((2.18E-5d * T) * T)) - (((1.1E-7d * T) * T) * T));
            double moonM = MathExt.putIn360Deg((((201.5643d + (385.81693528d * k)) + ((0.0107438d * T) * T)) + (((1.239E-5d * T) * T) * T)) - ((((5.8E-8d * T) * T) * T) * T));
            double F = MathExt.putIn360Deg((((160.7108d + (390.67050274d * k)) - ((0.0016341d * T) * T)) - (((2.27E-6d * T) * T) * T)) + (1.1E-8d * T * T * T * T));
            double ascNode = MathExt.putIn360Deg((124.7746d - (1.5637558d * k)) + (0.0020691d * T * T) + (2.15E-6d * T * T * T));
            double E = (1.0d - (0.002516d * T)) - ((7.4E-6d * T) * T);
            double JDE = (((2451550.09765d + (29.530588853d * k)) + ((1.337E-4d * T) * T)) - (((1.5E-7d * T) * T) * T)) + (7.3E-10d * T * T * T * T);
            if (Math.abs(MathExt.sin(F)) <= 0.36d) {
                boolean ascendingNode = true;
                if (F > 100.0d && F < 260.0d) {
                    ascendingNode = false;
                }
                double F1 = MathExt.putIn360Deg(F - (0.02665d * MathExt.sin(ascNode)));
                double A1 = MathExt.putIn360Deg((299.77d + (0.107408d * k)) - ((0.009173d * T) * T));
                double mu = calcMu(E, sunM, moonM);
                double gamma = calcGamma(E, sunM, moonM, F1);
                double penumbralMagnitude = ((1.5573d + mu) - Math.abs(gamma)) / 0.545d;
                double umbralMagnitude = ((1.0128d - mu) - Math.abs(gamma)) / 0.545d;
                if (penumbralMagnitude >= 0.0d) {
                    double JDE2 = JDE + calcTimeCorrection(E, sunM, moonM, F1, A1, ascNode, "lunar");
                    double PP = 1.0128d - mu;
                    double TP = 0.4678d - mu;
                    double NP = 0.5458d + (0.04d * MathExt.cos(moonM));
                    double HP = 1.5573d + mu;
                    if (umbralMagnitude < 0.0d) {
                        eclipseType = context.getResources().getString(R.string.penumbral);
                        totalPhaseSemiduration = 0.0d;
                        partialPhaseSemiduration = 0.0d;
                    } else {
                        eclipseType = context.getResources().getString(R.string.umbral);
                        totalPhaseSemiduration = ((60.0d / NP) * Math.sqrt((TP * TP) - (gamma * gamma))) / 1440.0d;
                        partialPhaseSemiduration = ((60.0d / NP) * Math.sqrt((PP * PP) - (gamma * gamma))) / 1440.0d;
                    }
                    if (totalPhaseSemiduration > 0.0d) {
                        eclipseType = context.getResources().getString(R.string.total);
                    }
                    double partialPenumbralPhaseSemiduration = ((60.0d / NP) * Math.sqrt((HP * HP) - (gamma * gamma))) / 1440.0d;
                    EclipseData eclipse = new EclipseData();
                    eclipse.ascendingNode = ascendingNode;
                    eclipse.type = eclipseType;
                    eclipse.firstContactPenumbra = DateTime.getDateFromJD(JDE2 - partialPenumbralPhaseSemiduration);
                    eclipse.firstContactUmbra = DateTime.getDateFromJD(JDE2 - partialPhaseSemiduration);
                    eclipse.startTotalPhase = DateTime.getDateFromJD(JDE2 - totalPhaseSemiduration);
                    eclipse.maximumEclipse = DateTime.getDateFromJD(JDE2);
                    eclipse.endTotalPhase = DateTime.getDateFromJD(JDE2 + totalPhaseSemiduration);
                    eclipse.lastContactUmbra = DateTime.getDateFromJD(JDE2 + partialPhaseSemiduration);
                    eclipse.lastContactPenumbra = DateTime.getDateFromJD(JDE2 + partialPenumbralPhaseSemiduration);
                    eclipse.penumbralMagnitude = penumbralMagnitude;
                    eclipse.umbralMagnitude = umbralMagnitude;
                    arrayList.add(eclipse);
                }
            }
        }
        return arrayList;
    }

    public static List<EclipseData> getSolarEclipses(Context context, int year) {
        String eclipseType;
        String totality;
        ArrayList arrayList = new ArrayList();
        double startK = Math.ceil(calcK((double) year));
        double endK = Math.floor(calcK(((double) year) + 0.99d));
        for (double k = startK; k <= endK; k += 1.0d) {
            double T = k / 1236.85d;
            double sunM = MathExt.putIn360Deg(((2.5534d + (29.10535669d * k)) - ((2.18E-5d * T) * T)) - (((1.1E-7d * T) * T) * T));
            double moonM = MathExt.putIn360Deg((((201.5643d + (385.81693528d * k)) + ((0.0107438d * T) * T)) + (((1.239E-5d * T) * T) * T)) - ((((5.8E-8d * T) * T) * T) * T));
            double F = MathExt.putIn360Deg((((160.7108d + (390.67050274d * k)) - ((0.0016341d * T) * T)) - (((2.27E-6d * T) * T) * T)) + (1.1E-8d * T * T * T * T));
            double ascNode = MathExt.putIn360Deg((124.7746d - (1.5637558d * k)) + (0.0020691d * T * T) + (2.15E-6d * T * T * T));
            double E = (1.0d - (0.002516d * T)) - ((7.4E-6d * T) * T);
            double JDE = (((2451550.09765d + (29.530588853d * k)) + ((1.337E-4d * T) * T)) - (((1.5E-7d * T) * T) * T)) + (7.3E-10d * T * T * T * T);
            if (Math.abs(MathExt.sin(F)) <= 0.36d) {
                boolean ascendingNode = true;
                if (F > 100.0d && F < 260.0d) {
                    ascendingNode = false;
                }
                double F1 = F - (0.02665d * MathExt.sin(ascNode));
                double mu = calcMu(E, sunM, moonM);
                double gamma = calcGamma(E, sunM, moonM, F1);
                double JDE2 = JDE + calcTimeCorrection(E, sunM, moonM, F1, (299.77d + (0.107408d * k)) - ((0.009173d * T) * T), ascNode, "solar");
                double absGamma = Math.abs(gamma);
                if (absGamma <= 1.5433d + mu) {
                    if (absGamma < 0.9972d) {
                        eclipseType = context.getResources().getString(R.string.central);
                    } else {
                        eclipseType = context.getResources().getString(R.string.not_central);
                    }
                    if (absGamma >= 0.9972d + Math.abs(mu) || absGamma <= 0.9972d) {
                        if (absGamma >= 0.9972d) {
                            totality = context.getResources().getString(R.string.partial);
                        } else if (mu < 0.0d) {
                            totality = context.getResources().getString(R.string.total);
                        } else if (mu > 0.0047d) {
                            totality = context.getResources().getString(R.string.annular);
                        } else if (mu < 0.00464d * Math.sqrt(1.0d - (gamma * gamma))) {
                            totality = context.getResources().getString(R.string.annular_total);
                        } else {
                            totality = context.getResources().getString(R.string.annular);
                        }
                    } else if (mu < 0.0d) {
                        totality = context.getResources().getString(R.string.total);
                    } else if (mu > 0.0047d) {
                        totality = context.getResources().getString(R.string.annular);
                    } else if (mu < 0.00464d * Math.sqrt(1.0d - (gamma * gamma))) {
                        totality = context.getResources().getString(R.string.annular_total);
                    } else {
                        totality = context.getResources().getString(R.string.annular);
                    }
                    EclipseData eclipse = new EclipseData();
                    eclipse.ascendingNode = ascendingNode;
                    eclipse.type = eclipseType;
                    eclipse.maximumEclipse = DateTime.getDateFromJD(JDE2);
                    eclipse.totality = totality;
                    arrayList.add(eclipse);
                }
            }
        }
        return arrayList;
    }
}
