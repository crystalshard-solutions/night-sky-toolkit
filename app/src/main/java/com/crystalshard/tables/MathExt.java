package com.crystalshard.tables;

public class MathExt {
    public static double TwoPi = 6.283185307179586d;

    public static double extrapolate(double n, double x1, double x2, double x3) {
        return x2 + ((n / 2.0d) * ((x2 - x1) + (x3 - x2))) + (((x1 + x3) - (2.0d * x2)) * n);
    }

    public static double normalize(double num) {
        double num2 = num - Math.floor(num);
        if (num2 < 0.0d) {
            return num2 + 1.0d;
        }
        return num2;
    }

    public static double extrapolate360Deg(double n, double x1, double x2, double x3) {
        if (Math.abs(x2 - x3) < 90.0d) {
            if (Math.abs(x1 - x2) > 90.0d) {
                if (x2 - x3 > 0.0d) {
                    x1 += 360.0d;
                } else {
                    x1 -= 360.0d;
                }
            }
        } else if (Math.abs(x1 - x2) < 90.0d && Math.abs(x2 - x3) > 90.0d) {
            if (x1 - x2 > 0.0d) {
                x3 += 360.0d;
            } else {
                x3 -= 360.0d;
            }
        }
        return x2 + ((n / 2.0d) * ((x2 - x1) + (x3 - x2))) + (((x1 + x3) - (2.0d * x2)) * n);
    }

    public static double log10(double val) {
        return Math.log(val) / Math.log(10.0d);
    }

    public static double degToRad(double deg) {
        return deg / 57.29577951308d;
    }

    public static double radToDeg(double rad) {
        return 57.29577951308d * rad;
    }

    public static double putIn360Deg(double deg) {
        while (deg >= 360.0d) {
            deg -= 360.0d;
        }
        while (deg < 0.0d) {
            deg += 360.0d;
        }
        return deg;
    }

    public static double putIn2PIRad(double rad) {
        return degToRad(putIn360Deg(radToDeg(rad)));
    }

    public static double putIn180Deg(double deg) {
        while (deg > 180.0d) {
            deg -= 180.0d;
        }
        while (deg < 0.0d) {
            deg += 180.0d;
        }
        return deg;
    }

    public static double putInPlusMinus180Deg(double deg) {
        while (deg > 180.0d) {
            deg -= 360.0d;
        }
        while (deg < -180.0d) {
            deg += 360.0d;
        }
        return deg;
    }

    public static double putIn1(double num) {
        while (num < 0.0d) {
            num += 1.0d;
        }
        while (num > 1.0d) {
            num -= 1.0d;
        }
        return num;
    }

    public static double putIn24Hour(double hour) {
        while (hour >= 24.0d) {
            hour -= 24.0d;
        }
        while (hour < 0.0d) {
            hour += 24.0d;
        }
        return hour;
    }

    public static double tanQuadrant(double x, double y, double tanVal) {
        if (x < 0.0d) {
            tanVal += 180.0d;
        }
        if (tanVal > 360.0d) {
            return tanVal - 360.0d;
        }
        return tanVal;
    }

    public static double cos(double deg) {
        return Math.cos(degToRad(deg));
    }

    public static double sin(double deg) {
        return Math.sin(degToRad(deg));
    }

    public static double tan(double deg) {
        return Math.tan(degToRad(deg));
    }

    public static double cosec(double deg) {
        return 1.0d / Math.sin(degToRad(deg));
    }

    public static double sec(double deg) {
        return 1.0d / Math.cos(degToRad(deg));
    }

    public static double cot(double deg) {
        return 1.0d / Math.tan(degToRad(deg));
    }

    public static double acos(double num) {
        return radToDeg(Math.acos(num));
    }

    public static double asin(double num) {
        return radToDeg(Math.asin(num));
    }

    public static double atan(double num) {
        return radToDeg(Math.atan(num));
    }

    public static double cosh(double deg) {
        return Math.cosh(degToRad(deg));
    }

    public static double sinh(double deg) {
        return Math.sinh(degToRad(deg));
    }

    public static double tanh(double deg) {
        return Math.tanh(degToRad(deg));
    }

    public static double cosech(double deg) {
        return 1.0d / Math.sinh(degToRad(deg));
    }

    public static double sech(double deg) {
        return 1.0d / Math.cosh(degToRad(deg));
    }

    public static double coth(double deg) {
        return 1.0d / Math.tanh(degToRad(deg));
    }

    public static double round(double num, int decimals) {
        return (double) (Math.round(((double) decimals) * num) / ((long) decimals));
    }

    public static double sqr(double x) {
        return x * x;
    }

    public static double roundToSignificantFigures(double num, int n) {
        double d;
        if (num == 0.0d) {
            return 0.0d;
        }
        if (num < 0.0d) {
            d = -num;
        } else {
            d = num;
        }
        double magnitude = Math.pow(10.0d, (double) (n - ((int) Math.ceil(Math.log10(d)))));
        return ((double) Math.round(num * magnitude)) / magnitude;
    }

    public static double subtend(double ra1, double dec1, double ra2, double dec2) {
        double ra12 = ra1 * 15.0d;
        double ra22 = ra2 * 15.0d;
        double x1 = cos(ra12) * cos(dec1);
        double y1 = sin(ra12) * cos(dec1);
        double z1 = sin(dec1);
        double theta = Math.acos((x1 * cos(ra22) * cos(dec2)) + (y1 * sin(ra22) * cos(dec2)) + (z1 * sin(dec2)));
        if (theta < 1.0E-5d && Math.abs(dec1) < 89.999d && Math.abs(dec2) < 89.999d) {
            double x12 = degToRad((ra22 - ra12) * cos((dec1 + dec2) / 2.0d));
            double x2 = degToRad(dec2 - dec1);
            theta = Math.sqrt((x12 * x12) + (x2 * x2));
        }
        return radToDeg(theta);
    }
}
