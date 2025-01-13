package com.crystalshard.tables;

import java.util.Calendar;

public class SunriseSunset {
    public static String getSunrise(Calendar ut, double timezone, double longitude, double latitude) {
        Calendar date = DateTime.getDatePart(ut);
        date.add(10, 12);
        EquatorialCoordinate equCoord2 = Sun.getApparentSunPos(date);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = Sun.getApparentSunPos(date);
        date.add(6, 2);
        EquatorialCoordinate equCoord3 = Sun.getApparentSunPos(date);
        date.add(10, -12);
        return General.calcRising(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3, -0.8333d);
    }

    public static String getNoon(Calendar ut, double timezone, double longitude, double latitude) {
        Calendar date = DateTime.getDatePart(ut);
        date.add(10, 12);
        EquatorialCoordinate equCoord2 = Sun.getApparentSunPos(date);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = Sun.getApparentSunPos(date);
        date.add(6, 2);
        EquatorialCoordinate equCoord3 = Sun.getApparentSunPos(date);
        date.add(10, -12);
        return General.calcTransit(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3);
    }

    public static double getNoonNum(Calendar ut, double timezone, double longitude, double latitude) {
        Calendar date = DateTime.getDatePart(ut);
        date.add(10, 12);
        EquatorialCoordinate equCoord2 = Sun.getApparentSunPos(date);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = Sun.getApparentSunPos(date);
        date.add(6, 2);
        return General.calcTransitNum(date, timezone, longitude, latitude, equCoord1, equCoord2, Sun.getApparentSunPos(date));
    }

    public static String getSunset(Calendar ut, double timezone, double longitude, double latitude) {
        Calendar date = DateTime.getDatePart(ut);
        date.add(10, 12);
        EquatorialCoordinate equCoord2 = Sun.getApparentSunPos(date);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = Sun.getApparentSunPos(date);
        date.add(6, 2);
        EquatorialCoordinate equCoord3 = Sun.getApparentSunPos(date);
        date.add(10, -12);
        return General.calcSetting(date, timezone, longitude, latitude, equCoord1, equCoord2, equCoord3, -0.8333d);
    }

    public static String getCivilTwilightEnd(Calendar ut, double timezone, double longitude, double latitude) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = Sun.getApparentSunPos(date);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = Sun.getApparentSunPos(date);
        date.add(6, 2);
        return General.calcRising(date, timezone, longitude, latitude, equCoord1, equCoord2, Sun.getApparentSunPos(date), -6.0d);
    }

    public static String getNauticalTwilightEnd(Calendar ut, double timezone, double longitude, double latitude) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = Sun.getApparentSunPos(date);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = Sun.getApparentSunPos(date);
        date.add(6, 2);
        return General.calcRising(date, timezone, longitude, latitude, equCoord1, equCoord2, Sun.getApparentSunPos(date), -12.0d);
    }

    public static String getAstronomicalTwilightEnd(Calendar ut, double timezone, double longitude, double latitude) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = Sun.getApparentSunPos(date);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = Sun.getApparentSunPos(date);
        date.add(6, 2);
        return General.calcRising(date, timezone, longitude, latitude, equCoord1, equCoord2, Sun.getApparentSunPos(date), -18.0d);
    }

    public static String getCivilTwilightStart(Calendar ut, double timezone, double longitude, double latitude) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = Sun.getApparentSunPos(date);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = Sun.getApparentSunPos(date);
        date.add(6, 2);
        return General.calcSetting(date, timezone, longitude, latitude, equCoord1, equCoord2, Sun.getApparentSunPos(date), -6.0d);
    }

    public static String getNauticalTwilightStart(Calendar ut, double timezone, double longitude, double latitude) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = Sun.getApparentSunPos(date);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = Sun.getApparentSunPos(date);
        date.add(6, 2);
        return General.calcSetting(date, timezone, longitude, latitude, equCoord1, equCoord2, Sun.getApparentSunPos(date), -12.0d);
    }

    public static String getAstronomicalTwilightStart(Calendar ut, double timezone, double longitude, double latitude) {
        Calendar date = DateTime.getDatePart(ut);
        EquatorialCoordinate equCoord2 = Sun.getApparentSunPos(date);
        date.add(6, -1);
        EquatorialCoordinate equCoord1 = Sun.getApparentSunPos(date);
        date.add(6, 2);
        return General.calcSetting(date, timezone, longitude, latitude, equCoord1, equCoord2, Sun.getApparentSunPos(date), -18.0d);
    }
}
