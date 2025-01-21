package com.crystalshard.tables;

import java.util.Calendar;

public class VisualLimitingMagnitude {
    public static double UNDEFINEDMAGNITUDE = -99999.0d;

    private static double getMoonTopographicDistance(Calendar utcDate, double latitude, double lst) {
        double T = DateTime.getTFromUT(utcDate);
        double lambda = ((((((218.32d + (481267.883d * T)) + (6.29d * MathExt.sin(134.9d + (477198.85d * T)))) - (1.27d * MathExt.sin(259.2d - (413335.38d * T)))) + (0.66d * MathExt.sin(235.7d + (890534.23d * T)))) + (0.21d * MathExt.sin(269.9d + (954397.7d * T)))) - (0.19d * MathExt.sin(357.5d + (35999.05d * T)))) - (0.11d * MathExt.sin(186.6d + (966404.05d * T)));
        double beta = (((5.13d * MathExt.sin(93.3d + (483202.03d * T))) + (0.28d * MathExt.sin(228.2d + (960400.87d * T)))) - (0.28d * MathExt.sin(318.3d + (6003.18d * T)))) - (0.17d * MathExt.sin(217.6d - (407332.2d * T)));
        double distance = 1.0d / MathExt.sin((((0.9508d + (0.0518d * MathExt.cos(134.9d + (477198.85d * T)))) + (0.0095d * MathExt.cos(259.2d - (413335.38d * T)))) + (0.0078d * MathExt.cos(235.7d + (890534.23d * T)))) + (0.0028d * MathExt.cos(269.9d + (954397.7d * T))));
        double l = MathExt.cos(beta) * MathExt.cos(lambda);
        double m = ((0.9175d * MathExt.cos(beta)) * MathExt.sin(lambda)) - (0.3978d * MathExt.sin(beta));
        double x = (l * distance) - (MathExt.cos(latitude) * MathExt.cos(lst));
        double y = (m * distance) - (MathExt.cos(latitude) * MathExt.sin(lst));
        double z = ((((0.3978d * MathExt.cos(beta)) * MathExt.sin(lambda)) + (0.9175d * MathExt.sin(beta))) * distance) - MathExt.sin(latitude);
        return Math.sqrt((x * x) + (y * y) + (z * z));
    }

    public static VisualLimitingMagnitudeData getVisualLimitingMagnitude(double longitude, double latitude, double elevation, double timezone, Calendar utcDate, double snellenRatio, double temperature, double humidity, int observerAge, int observerExperience, double targetAltitude, double targetAzimuth) {
        double bglare;
        double bmoon;
        double Fe;
        double Fci;
        double Fcb;
        double sigFe;
        double sigFci;
        double sigFcb;
        double cva;
        double c1;
        double c2;
        VisualLimitingMagnitudeData data = new VisualLimitingMagnitudeData();
        Calendar lst = DateTime.getApparentLSTFromUT(utcDate, longitude);
        data.sunPos = Sun.getApparentSunPos(utcDate);
        data.moonPos = Moon.getApparentMoonPos(utcDate);
        data.sunHorPos = Coordinate.convertEquToHor(utcDate, longitude, latitude, data.sunPos);
        data.moonHorPos = Coordinate.convertEquToHor(utcDate, longitude, latitude, data.moonPos);
        data.moonPhase = Moon.getMoonPhase(utcDate);
        double[] dArr = {0.0d, 0.0d, 0.0d, 0.0d, 0.0d};
        double[] dArr2 = {0.0d, 0.0d, 0.0d, 0.0d, 0.0d};
        double[] sigk = {0.0d, 0.0d, 0.0d, 0.0d, 0.0d};
        double[] dArr3 = {0.0d, 0.0d, 0.0d, 0.0d, 0.0d};
        double[] wa = {0.365d, 0.44d, 0.55d, 0.7d, 0.9d};
        double[] dArr4 = {-10.93d, -10.45d, -11.05d, -11.9d, -12.7d};
        double[] oz = {0.0d, 0.0d, 0.031d, 0.008d, 0.0d};
        double[] wt = {0.074d, 0.045d, 0.031d, 0.02d, 0.015d};
        double[] bo = {80.0d, 70.0d, 200.0d, 100.0d, 300.0d};
        double[] dArr5 = {1.36d, 0.91d, 0.0d, -0.76d, -1.17d};
        double[] dArr6 = {-25.96d, -26.09d, -26.74d, -27.26d, -27.55d};
        if (targetAltitude > 90.0d) {
            targetAltitude = 90.0d;
        }
        if (targetAzimuth < 0.0d) {
            targetAzimuth = 0.0d;
        }
        double qphase = MathExt.acos((2.0d * data.moonPhase) - 1.0d);
        double qzenmn = MathExt.subtend(0.0d, 90.0d, data.moonHorPos.azimuth / 15.0d, data.moonHorPos.altitude);
        double qrhomn = MathExt.subtend(targetAzimuth / 15.0d, targetAltitude, data.moonHorPos.azimuth / 15.0d, data.moonHorPos.altitude);
        double qzensn = MathExt.subtend(0.0d, 90.0d, data.sunHorPos.azimuth / 15.0d, data.sunHorPos.altitude);
        double qrhosn = MathExt.subtend(targetAzimuth / 15.0d, targetAltitude, data.sunHorPos.azimuth / 15.0d, data.sunHorPos.altitude);
        data.sunElongation = qrhosn;
        data.moonElongation = qrhomn;
        double qrhoms = MathExt.subtend(data.moonPos.rightAscension, data.moonPos.declination, data.sunPos.rightAscension, data.sunPos.declination);
        double zz = 90.0d - targetAltitude;
        double xg = 1.0d / (MathExt.cos(zz) + (0.0286d * Math.exp(-10.5d * MathExt.cos(zz))));
        double xa = 1.0d / (MathExt.cos(zz) + (0.0123d * Math.exp(-24.5d * MathExt.cos(zz))));
        double xo = 1.0d / Math.sqrt(1.0d - Math.pow(MathExt.sin(zz) / 1.0031357792411415d, 2.0d));
        for (int i = 0; i < 5; i++) {
            double kr = 0.1066d * Math.exp((-1.0d * elevation) / 8200.0d) * Math.pow(wa[i] / 0.55d, -4.0d);
            double ka = 0.12d * Math.pow(wa[i] / 0.55d, -1.3d) * Math.exp((-1.0d * elevation) / 1500.0d) * Math.pow(1.0d - (0.32d / Math.log(humidity / 100.0d)), 1.3333333333333333d) * (1.0d + (0.33d * MathExt.sin(data.sunPos.rightAscension * 15.0d)));
            double ko = (oz[i] * (3.0d + (0.4d * ((MathExt.degToRad(latitude) * MathExt.cos(data.sunPos.rightAscension * 15.0d)) - MathExt.cos(3.0d * latitude))))) / 3.0d;
            double kw = wt[i] * 0.94d * (humidity / 100.0d) * Math.exp(temperature / 15.0d) * Math.exp((-1.0d * elevation) / 8200.0d);
            sigk[i] = Math.sqrt(Math.pow(0.01d + (0.4d * kr), 2.0d) + Math.pow(0.01d + (0.4d * ka), 2.0d) + Math.pow(0.01d + (0.4d * ko), 2.0d) + Math.pow(0.01d + (0.4d * kw), 2.0d));
            data.extinctionCoeffient[i] = kr + ka + ko + kw;
            data.extinctionMagnitude[i] = (kr * xg) + (ka * xa) + (ko * xo) + (kw * xg);
        }
        double airmassTarget = 1.0d / (MathExt.cos(zz) + (0.025d * Math.exp(-11.0d * MathExt.cos(zz))));
        double airmassMoon = 1.0d / (MathExt.cos(qzenmn) + (0.025d * Math.exp(-11.0d * MathExt.cos(qzenmn))));
        double airmassSun = 1.0d / (MathExt.cos(qzensn) + (0.025d * Math.exp(-11.0d * MathExt.cos(qzensn))));
        if (qzenmn > 90.0d) {
            airmassMoon = 40.0d;
        }
        if (qzensn > 90.0d) {
            airmassSun = 40.0d;
        }
        double ffmn = (Math.pow(10.0d, 5.36d) * (1.06d + Math.pow(MathExt.cos(qrhomn), 2.0d))) + Math.pow(10.0d, 6.15d - (qrhomn / 40.0d)) + (6.2E7d * Math.pow(qrhomn, -2.0d));
        double ffsun = (Math.pow(10.0d, 5.36d) * (1.06d + Math.pow(MathExt.cos(qrhosn), 2.0d))) + Math.pow(10.0d, 6.15d - (qrhosn / 40.0d)) + (6.2E7d * Math.pow(qrhosn, -2.0d));
        double ffsunm = (Math.pow(10.0d, 5.36d) * (1.06d + Math.pow(MathExt.cos(qrhoms), 2.0d))) + Math.pow(10.0d, 6.15d - (qrhoms / 40.0d)) + (6.2E7d * Math.pow(qrhoms, -2.0d));
        double ismoon = (Math.pow(10.0d, -0.4d * (16.57d + ((-12.73d + (0.026d * Math.abs(qphase))) + (4.0E-9d * Math.pow(qphase, 4.0d))))) / Math.pow(getMoonTopographicDistance(utcDate, latitude, DateTime.convertTimeToDec(lst)) / 60.27d, 2.0d)) * Math.max(1.0d, 1.35d - (0.05d * Math.abs(qphase)));
        double imoon = ismoon * Math.pow(10.0d, -0.4d * data.extinctionCoeffient[2] * airmassMoon);
        if (data.moonHorPos.altitude > 0.0d) {
            data.moonMagnitude = ((-2.5d * Math.log(imoon)) / Math.log(10.0d)) - 16.57d;
        } else {
            data.moonMagnitude = UNDEFINEDMAGNITUDE;
        }
        if (qrhomn > 5.0d || qphase <= 1.0d) {
            bglare = 0.0d;
            bmoon = ffmn * imoon * (1.0d - Math.pow(10.0d, (-0.4d * data.extinctionCoeffient[2]) * airmassTarget));
        } else {
            bglare = (6.25E7d * ismoon * Math.pow(qrhomn, -2.0d) * (Math.pow(10.0d, (-0.4d * data.extinctionCoeffient[2]) * airmassMoon) - Math.pow(10.0d, -0.8d * (data.extinctionCoeffient[2] * airmassMoon)))) + (4.63E7d * imoon * Math.pow(qrhomn, -2.0d));
            bmoon = (5.67E10d * imoon) / qphase;
        }
        double bnight = bo[2] * (0.4d + (0.6d * airmassTarget)) * Math.pow(10.0d, -0.4d * data.extinctionCoeffient[2] * airmassTarget) * (1.0d + (0.3d * MathExt.cos((((double) utcDate.getTime().getYear()) - 1992.0d) / 11.0d)));
        double bnightm = bo[2] * (0.4d + (0.6d * airmassMoon)) * Math.pow(10.0d, -0.4d * data.extinctionCoeffient[2] * airmassMoon) * (1.0d + (0.3d * MathExt.cos((((double) utcDate.getTime().getYear()) - 1992.0d) / 11.0d)));
        double btwilt = Math.max(1.0d, Math.pow(10.0d, (qrhosn / 90.0d) - 1.1d)) * Math.pow(10.0d, 8.45d + (0.4d * data.sunHorPos.altitude)) * (1.0d - Math.pow(10.0d, (-0.4d * data.extinctionCoeffient[2]) * airmassTarget));
        double btwiltm = Math.max(1.0d, Math.pow(10.0d, (qrhoms / 90.0d) - 1.1d)) * Math.pow(10.0d, 8.45d + (0.4d * data.sunHorPos.altitude)) * (1.0d - Math.pow(10.0d, (-0.4d * data.extinctionCoeffient[2]) * airmassMoon));
        double bday = 11700.0d * ffsun * Math.pow(10.0d, -0.4d * data.extinctionCoeffient[2] * airmassSun) * (1.0d - Math.pow(10.0d, (-0.4d * data.extinctionCoeffient[2]) * airmassTarget));
        double bdaym = 11700.0d * ffsunm * Math.pow(10.0d, -0.4d * data.extinctionCoeffient[2] * airmassSun) * (1.0d - Math.pow(10.0d, (-0.4d * data.extinctionCoeffient[2]) * airmassMoon));
        if (data.sunHorPos.altitude > 0.0d) {
            data.sunMagnitude = ((-2.5d * Math.log(11700.0d * Math.pow(10.0d, (-0.4d * data.extinctionCoeffient[2]) * airmassSun))) / Math.log(10.0d)) - 16.57d;
        } else {
            data.sunMagnitude = UNDEFINEDMAGNITUDE;
        }
        double beff = bmoon + bglare + bnight + Math.min(btwilt, bday);
        double beffm = bnightm + Math.min(btwiltm, bdaym);
        double day = 0.0d;
        if (beff >= 1479.0d) {
            day = 1.0d;
        }
        if (beffm >= 1479.0d) {
        }
        if (day == 1.0d) {
            Fe = Math.pow(10.0d, 0.4d * data.extinctionCoeffient[2] * airmassTarget);
            Fci = 1.0d;
            Fcb = 1.0d;
            sigFe = sigk[2] * airmassTarget * 0.92d * Fe;
            sigFci = 0.0d;
            sigFcb = 0.0d;
        } else {
            Fe = Math.pow(10.0d, 0.48d * data.extinctionCoeffient[2] * airmassTarget);
            Fci = Math.pow(10.0d, -0.30000000000000004d);
            Fcb = Math.pow(10.0d, -0.26d);
            sigFe = sigk[2] * airmassTarget * 1.105d * Fe;
            sigFci = 0.23d * Fci;
            sigFcb = 0.046000000000000006d * Fcb;
        }
        double Fp = Math.pow((7.0d * Math.exp(-0.5d * Math.pow(0.25d, 2.0d))) / (7.0d * Math.exp(-0.5d * Math.pow(((double) observerAge) / 100.0d, 2.0d))), 2.0d);
        double sigFp = ((5.0d * ((double) observerAge)) / 5000.0d) * Fp;
        if (day == 1.0d) {
            cva = (42.0d * Math.pow(10.0d, 8.28d * Math.pow(beff, -0.29d))) / snellenRatio;
        } else {
            cva = Math.min(900.0d, 380.0d * Math.pow(10.0d, 0.3d * Math.pow(beff, -0.29d))) / snellenRatio;
        }
        double zeta = 1800.0d * Math.sqrt(data.moonPhase);
        if (cva > zeta) {
            double max = Math.max(2.4d * Math.pow(beff, -0.1d), 20.0d * Math.pow(beff, -0.4d)) * Math.pow(cva / zeta, 2.0d);
        } else if (beff > 1000000.0d) {
            double pow = 0.0028d + (2.4d * Math.pow(beff, -0.1d) * Math.pow(cva / zeta, 2.0d));
        } else {
            double pow2 = Math.pow(10.0d, (-1.0d * ((0.048d * Math.log(beff)) / Math.log(10.0d))) + (((0.9d - ((0.15d * Math.log(beff)) / Math.log(10.0d))) * Math.log(6000.0d / zeta)) / Math.log(10.0d)));
        }
        double Fr = (1.0d + (0.03d * Math.pow(Math.sqrt(2.888d * (2.25d * airmassTarget)) / cva, 2.0d))) / Math.pow(snellenRatio, 2.0d);
        double sigFr = (0.2d / snellenRatio) * Fr;
        data.totalSkyBrightness = beff;
        data.totalSkyMagnitudePerArcsec = 27.78151d - (Math.log(data.totalSkyBrightness / 0.263d) / 0.921034d);
        double bcgs = 3.64E-9d * Math.pow(10.0d, -0.4d * data.totalSkyMagnitudePerArcsec);
        double pow3 = bcgs / Math.pow(10.0d, (double) Math.round(Math.log(bcgs) / Math.log(10.0d)));
        data.lunarSkyBrightness = bmoon;
        if (data.moonHorPos.altitude >= 0.0d) {
            data.lunarSkyMagnitudePerArcsec = 27.78151d - (Math.log(data.lunarSkyBrightness / 0.263d) / 0.921034d);
        } else {
            data.lunarSkyMagnitudePerArcsec = UNDEFINEDMAGNITUDE;
            data.lunarSkyBrightness = UNDEFINEDMAGNITUDE;
        }
        double bright = beff / (Fp * Fcb);
        if (day == 1.0d) {
            c1 = Math.pow(10.0d, -8.35d);
            c2 = Math.pow(10.0d, -5.9d);
        } else {
            c1 = Math.pow(10.0d, -9.8d);
            c2 = Math.pow(10.0d, -1.9d);
        }
        double zlimfc = c1 * Math.pow(1.0d + Math.sqrt(c2 * bright), 2.0d);
        double zlimfcs = zlimfc * Fp * Fr * Fci * Fe;
        data.limitingMagnitude = (0.16d * (((double) observerExperience) - 6.0d)) + (-16.57d - ((2.5d * Math.log(zlimfcs)) / Math.log(10.0d)));
        data.magnitudeError = Math.sqrt(Math.pow((2.5d * (zlimfcs * Math.sqrt((((Math.pow(((((bright * Math.sqrt((Math.pow(0.2d, 2.0d) + Math.pow(sigFp / Fp, 2.0d)) + Math.pow(sigFcb / Fcb, 2.0d))) * c1) * c2) * (1.0d + (1.0d / Math.sqrt(c2 * bright)))) / zlimfc, 2.0d) + Math.pow(sigFe / Fe, 2.0d)) + Math.pow(sigFp / Fp, 2.0d)) + Math.pow(sigFr / Fr, 2.0d)) + Math.pow(sigFci / Fci, 2.0d)))) / (Math.log(10.0d) * zlimfcs), 2.0d) + Math.pow(0.16d, 2.0d));
        return data;
    }
}
