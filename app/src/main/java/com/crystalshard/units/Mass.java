package com.crystalshard.units;

public class Mass {
    public static double KGToPounds(double val) {
        return 2.20462d * val;
    }

    public static double PoundsToKG(double val) {
        return val / 2.20462d;
    }
}
