package com.crystalshard.units;

public class Temperature {
    public static double CelciusToFahrenheit(double val) {
        return ((9.0d * val) / 5.0d) + 32.0d;
    }

    public static double FahrenheitToCelcius(double val) {
        return ((val - 32.0d) * 5.0d) / 9.0d;
    }
}
