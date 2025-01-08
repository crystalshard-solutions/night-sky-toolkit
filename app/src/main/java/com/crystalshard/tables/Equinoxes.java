package com.crystalshard.tables;

import java.util.Calendar;

public class Equinoxes {
    private static double getApproxDate(double year, EquinoxType type) {
        if (year < 1000.0d) {
            double year2 = year / 1000.0d;
            if (type == EquinoxType.MarchEquinox) {
                return (((1721139.29189d + (365242.1374d * year2)) + ((0.06134d * year2) * year2)) + (((0.00111d * year2) * year2) * year2)) - ((((7.1E-4d * year2) * year2) * year2) * year2);
            }
            if (type == EquinoxType.JuneSolstice) {
                return ((1721233.25401d + (365241.72562d * year2)) - ((0.05323d * year2) * year2)) + (0.00907d * year2 * year2 * year2) + (2.5E-4d * year2 * year2 * year2 * year2);
            }
            if (type == EquinoxType.SeptemberEquinox) {
                return (((1721325.70455d + (365242.49558d * year2)) - ((0.11677d * year2) * year2)) - (((0.00297d * year2) * year2) * year2)) + (7.4E-4d * year2 * year2 * year2 * year2);
            }
            if (type == EquinoxType.DecemberSolstice) {
                return (((1721414.39987d + (365242.88257d * year2)) - ((0.00769d * year2) * year2)) - (((0.00933d * year2) * year2) * year2)) - ((((6.0E-5d * year2) * year2) * year2) * year2);
            }
            return 0.0d;
        }
        double year3 = (year - 2000.0d) / 1000.0d;
        if (type == EquinoxType.MarchEquinox) {
            return (((2451623.80984d + (365242.37404d * year3)) + ((0.05169d * year3) * year3)) - (((0.00411d * year3) * year3) * year3)) - ((((5.7E-4d * year3) * year3) * year3) * year3);
        }
        if (type == EquinoxType.JuneSolstice) {
            return (((2451716.56767d + (365241.62603d * year3)) + ((0.00325d * year3) * year3)) + (((0.00888d * year3) * year3) * year3)) - ((((3.0E-4d * year3) * year3) * year3) * year3);
        }
        if (type == EquinoxType.SeptemberEquinox) {
            return ((2451810.21715d + (365242.01767d * year3)) - ((0.11575d * year3) * year3)) + (0.00337d * year3 * year3 * year3) + (7.8E-4d * year3 * year3 * year3 * year3);
        }
        if (type == EquinoxType.DecemberSolstice) {
            return (((2451900.05952d + (365242.74049d * year3)) - ((0.06223d * year3) * year3)) - (((0.00823d * year3) * year3) * year3)) + (3.2E-4d * year3 * year3 * year3 * year3);
        }
        return 0.0d;
    }

    private static double getSumS(double T) {
        return 0.0d + (485.0d * MathExt.cos(324.96d + (1934.136d * T))) + (203.0d * MathExt.cos(337.23d + (32964.467d * T))) + (199.0d * MathExt.cos(342.08d + (20.186d * T))) + (182.0d * MathExt.cos(27.85d + (445267.112d * T))) + (156.0d * MathExt.cos(73.14d + (45036.886d * T))) + (136.0d * MathExt.cos(171.52d + (22518.443d * T))) + (77.0d * MathExt.cos(222.54d + (65928.934d * T))) + (74.0d * MathExt.cos(296.72d + (3034.906d * T))) + (70.0d * MathExt.cos(243.58d + (9037.513d * T))) + (58.0d * MathExt.cos(119.81d + (33718.147d * T))) + (52.0d * MathExt.cos(297.17d + (150.678d * T))) + (50.0d * MathExt.cos(21.02d + (2281.226d * T))) + (45.0d * MathExt.cos(247.54d + (29929.562d * T))) + (44.0d * MathExt.cos(325.15d + (3155.956d * T))) + (29.0d * MathExt.cos(60.93d + (4443.417d * T))) + (18.0d * MathExt.cos(155.12d + (67555.328d * T))) + (17.0d * MathExt.cos(288.79d + (4562.452d * T))) + (16.0d * MathExt.cos(198.04d + (62894.029d * T))) + (14.0d * MathExt.cos(199.76d + (31436.921d * T))) + (MathExt.cos(95.39d + (14577.848d * T)) * 12.0d) + (MathExt.cos(287.11d + (31931.756d * T)) * 12.0d) + (MathExt.cos(320.81d + (34777.259d * T)) * 12.0d) + (9.0d * MathExt.cos(227.73d + (1222.114d * T))) + (8.0d * MathExt.cos(15.45d + (16859.074d * T)));
    }

    public static Calendar getEquinox(int year, EquinoxType type) {
        double JDE = getApproxDate((double) year, type);
        double T = (JDE - 2451545.0d) / 36525.0d;
        double W = MathExt.putIn360Deg((96.0d * T) - 2.47d);
        return DateTime.getDateFromJD(JDE + ((1.0E-5d * getSumS(T)) / ((1.0d + (0.0334d * MathExt.cos(W))) + (7.0E-4d * MathExt.cos(2.0d * W)))));
    }
}
