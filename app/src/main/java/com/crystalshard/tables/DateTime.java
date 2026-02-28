package com.crystalshard.tables;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class DateTime {
    public static double getTimezone(Calendar cal) {
        return getTimezone(cal.getTimeZone(), cal.getTime());
    }

    public static double getTimezone(String tzId, Date time) {
        return getTimezone(TimeZone.getTimeZone(tzId), time);
    }

    public static double getTimezone(TimeZone timezone, Date time) {
        int offset = timezone.getRawOffset();
        if (timezone.inDaylightTime(time)) {
            offset += timezone.getDSTSavings();
        }
        return ((((double) offset) / 1000.0d) / 60.0d) / 60.0d;
    }

    public static double getDecimalYear(Calendar cal) {
        return ((double) cal.get(1)) + (((double) cal.get(6)) / 365.0d) + ((((double) cal.get(11)) / 365.0d) / 24.0d) + (((((double) cal.get(12)) / 365.0d) / 24.0d) / 60.0d) + (((((double) cal.get(13)) / 365.0d) / 24.0d) / 2600.0d);
    }

    public static Calendar getUTCTime(Calendar cal) {
        TimeZone timezone = cal.getTimeZone();
        Calendar utcCal = (Calendar) cal.clone();
        int offset = timezone.getRawOffset();
        if (timezone.inDaylightTime(cal.getTime())) {
            offset += timezone.getDSTSavings();
        }
        utcCal.add(11, -(((offset / 1000) / 60) / 60));
        utcCal.add(12, -(((offset / 1000) / 60) % 60));
        return utcCal;
    }

    public static Calendar getCurrentTimefromUTC(Calendar cal) {
        TimeZone timezone = cal.getTimeZone();
        Calendar utcCal = (Calendar) cal.clone();
        int offset = timezone.getRawOffset();
        if (timezone.inDaylightTime(cal.getTime())) {
            offset += timezone.getDSTSavings();
        }
        utcCal.add(11, (((offset / 1000) / 60) / 60));
        utcCal.add(12, (((offset / 1000) / 60) % 60));
        return utcCal;
    }

    public static Calendar getUTCTimeFromString(Calendar cal, String time, double timezone) {
        Calendar newCal = (Calendar) cal.clone();
        if (!time.contains(":")) {
            return null;
        }
        try {
            String[] timeParts = time.split(":");
            newCal.set(11, Integer.parseInt(timeParts[0]));
            newCal.set(12, Integer.parseInt(timeParts[1]));
            newCal.set(13, 0);
            return getUTCFromZoneTime(newCal, timezone);
        } catch (Exception e) {
            return null;
        }
    }

    public static Calendar getZoneTime(Calendar ut, double timezone) {
        Calendar cal = (Calendar) ut.clone();
        int mult = 1;
        if (timezone < 0.0d) {
            mult = -1;
        }
        int offsetHrs = (int) (Math.floor(Math.abs(timezone)) * ((double) mult));
        cal.add(11, offsetHrs);
        cal.add(12, (int) Math.floor((Math.abs(timezone) - ((double) Math.abs(offsetHrs))) * 60.0d * ((double) mult)));
        return cal;
    }

    public static Calendar getUTCFromZoneTime(Calendar zt, double timezone) {
        Calendar cal = (Calendar) zt.clone();
        int mult = 1;
        if (timezone > 0.0d) {
            mult = -1;
        }
        int offsetHrs = (int) (Math.floor(Math.abs(timezone)) * ((double) mult));
        cal.add(11, offsetHrs);
        cal.add(12, (int) Math.floor((Math.abs(timezone) - ((double) Math.abs(offsetHrs))) * 60.0d * ((double) mult)));
        return cal;
    }

    public static double getJulianDay(Calendar ut) {
        int greg;
        int year = ut.get(1);
        int month = ut.get(2) + 1;
        double dayFrac = ((double) ut.get(5)) + (((((double) ut.get(11)) + (((double) ut.get(12)) / 60.0d)) + (((double) ut.get(13)) / 3600.0d)) / 24.0d);
        if (year < 1582) {
            greg = 0;
        } else {
            greg = 1;
        }
        if (month == 1 || month == 2) {
            year--;
            month += 12;
        }
        double a = Math.floor((double) (year / 100));
        return (((Math.floor(365.25d * (((double) year) + 4716.0d)) + dayFrac) + (((2.0d - a) + Math.floor(a / 4.0d)) * ((double) greg))) + Math.floor(30.61d * ((double) (month + 1)))) - 1524.5d;
    }

    public static double getJ2000FromUT(Calendar ut) {
        return getJulianDay(ut) - 2451545.0d;
    }

    public static Calendar getDateFromJD(double JD) {
        double month;
        int year;
        double JD2 = JD + 0.5d;
        double Z = Math.floor(JD2);
        double F = JD2 - Z;
        double A = 0.0d;
        if (Z > 2299160.0d) {
            double alpha = Math.floor((Z - 1867216.25d) / 36524.25d);
            A = ((1.0d + Z) + alpha) - Math.floor(alpha / 4.0d);
        } else {
            double B = Z;
        }
        double B2 = A + 1524.0d;
        double C = Math.floor((B2 - 122.1d) / 365.25d);
        double D = Math.floor(365.25d * C);
        double E = Math.floor((B2 - D) / 30.6001d);
        double fracDay = ((B2 - D) + F) - Math.floor(30.6001d * E);
        int day = (int) Math.floor(fracDay);
        double fracDay2 = (fracDay - ((double) day)) * 24.0d;
        int hour = (int) Math.floor(fracDay2);
        double fracDay3 = (fracDay2 - ((double) hour)) * 60.0d;
        int minute = (int) Math.floor(fracDay3);
        int second = (int) Math.floor((fracDay3 - ((double) minute)) * 60.0d);
        if (E < 14.0d) {
            month = E - 1.0d;
        } else {
            month = E - 13.0d;
        }
        if (month > 2.0d) {
            year = (int) Math.floor(C - 4716.0d);
        } else {
            year = (int) Math.floor(C - 4715.0d);
        }
        Calendar cal = new GregorianCalendar();
        cal.set(year, (int) Math.floor(month - 1.0d), day, hour, minute, second);
        return cal;
    }

    /**
     * Converts a Julian Day number to a Calendar object in UTC.
     * Added for compatibility with Satellites feature.
     */
    public static Calendar getCalendarFromJulianDay(double julianDate) {
        // (JD - 2440587.5) * 86400000 = ms from Unix Epoch (1970-01-01 UTC)
        long millis = (long) ((julianDate - 2440587.5) * 86400000.0);
        Calendar cal = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        cal.setTimeInMillis(millis);
        return cal;
    }

    public static double getJulianDayFromModifiedJulianDay(double mjd) {
        return 2400000.5d + mjd;
    }

    public static double getModifiedJulianDay(Calendar ut) {
        return getJulianDay(ut) - 2400000.5d;
    }

    public static Calendar getLMTFromUT(Calendar ut, double longitude) {
        double longTime = longitude * 4.0d;
        Calendar lmt = (Calendar) ut.clone();
        int minutes = (int) Math.floor(longTime);
        lmt.add(12, minutes);
        lmt.add(13, (int) Math.floor((longTime - ((double) minutes)) * 60.0d));
        return lmt;
    }

    public static Calendar getMeanGSTFromUT(Calendar ut) {
        double JD = getJulianDay(ut);
        double t = (JD - 2451545.0d) / 36525.0d;
        return convertDecToTime(ut, MathExt.putIn24Hour(MathExt.putIn360Deg(((280.46061837d + (360.98564736629d * (JD - 2451545.0d))) + ((3.87933E-4d * t) * t)) - (((t * t) * t) / 3.871E7d)) / 15.0d));
    }

    public static Calendar getMeanLSTFromUT(Calendar ut, double longitude) {
        double JD = getJulianDay(ut);
        double t = (JD - 2451545.0d) / 36525.0d;
        return convertDecToTime(ut, MathExt.putIn24Hour((MathExt.putIn360Deg(((280.46061837d + (360.98564736629d * (JD - 2451545.0d))) + ((3.87933E-4d * t) * t)) - (((t * t) * t) / 3.871E7d)) / 15.0d) + ((4.0d * longitude) / 60.0d)));
    }

    public static Calendar getApparentGSTFromUT(Calendar ut) {
        double JD = getJulianDay(ut);
        double t = (JD - 2451545.0d) / 36525.0d;
        double GSTDec = MathExt.putIn24Hour(MathExt.putIn360Deg(((280.46061837d + (360.98564736629d * (JD - 2451545.0d))) + ((3.87933E-4d * t) * t)) - (((t * t) * t) / 3.871E7d)) / 15.0d);
        NutationDeltas nutationDeltas = Earth.getNutationT(t);
        return convertDecToTime((Calendar) ut.clone(), GSTDec + ((nutationDeltas.longitude / 15.0d) * MathExt.cos(Earth.getEclipticObliquityT(t) + nutationDeltas.obliquity)));
    }

    public static Calendar getApparentGSTFromZT(Calendar zt, double timezone) {
        double JD = getJulianDay(zt) + (timezone / 24.0d);
        double t = (JD - 2451545.0d) / 36525.0d;
        double GSTDec = MathExt.putIn24Hour(MathExt.putIn360Deg(((280.46061837d + (360.98564736629d * (JD - 2451545.0d))) + ((3.87933E-4d * t) * t)) - (((t * t) * t) / 3.871E7d)) / 15.0d);
        NutationDeltas nutationDeltas = Earth.getNutationT(t);
        return convertDecToTime((Calendar) zt.clone(), GSTDec + ((nutationDeltas.longitude / 15.0d) * MathExt.cos(Earth.getEclipticObliquityT(t) + nutationDeltas.obliquity)));
    }

    public static Calendar getApparentLSTFromUT(Calendar ut, double longitude) {
        Calendar lst = (Calendar) ut.clone();
        double LSTDec = convertTimeToDec(getApparentGSTFromUT(ut)) + ((4.0d * longitude) / 60.0d);
        while (LSTDec > 24.0d) {
            LSTDec -= 24.0d;
        }
        while (LSTDec < 0.0d) {
            LSTDec += 24.0d;
        }
        return convertDecToTime(lst, LSTDec);
    }

    public static Calendar getApparentLocalTime(Calendar ut, double longitude) {
        Calendar lt = getLMTFromUT(ut, longitude);
        double eot = getEquationOfTime(lt);
        int minutes = (int) Math.floor(eot);
        lt.add(12, minutes);
        lt.add(13, (int) Math.floor((eot - ((double) minutes)) * 60.0d));
        return lt;
    }

    public static String getFormattedEquationOfTime(Calendar ut) {
        double eot = getEquationOfTime(ut);
        String time = "";
        if (eot < 0.0d) {
            time = time + "-";
        }
        double eot2 = Math.abs(eot);
        int minutes = (int) Math.floor(eot2);
        return time + Util.zeroPadString(minutes, 2) + ":" + Util.zeroPadString((int) Math.floor(60.0d * (eot2 - ((double) minutes))), 2);
    }

    public static double getEquationOfTime(Calendar ut) {
        double sunMEL = MathExt.putIn360Deg(Sun.getSolarMEL(ut));
        EquatorialCoordinate sunPos = Sun.getApparentSunPos(ut);
        NutationDeltas nutationDeltas = Earth.getNutation(ut);
        return 4.0d * (((sunMEL - 0.0057183d) - sunPos.getRightAscensionDeg()) + (nutationDeltas.longitude * MathExt.cos(Earth.getEclipticObliquity(ut) + nutationDeltas.obliquity)));
    }

    public static double getTFromUT(Calendar ut) {
        return (getJulianDay(ut) - 2451545.0d) / 36525.0d;
    }

    public static double convertTimeToDec(Calendar cal) {
        return ((double) cal.get(11)) + (((double) cal.get(12)) / 60.0d) + (((double) cal.get(13)) / 3600.0d) + ((((double) cal.get(14)) / 3600.0d) / 1000.0d);
    }

    public static Calendar convertDecToTime(double time) {
        return convertDecToTime(new GregorianCalendar(), time);
    }

    public static Calendar convertDecToTime(Calendar cal, double time) {
        int sign = 1;
        if (time < 0.0d) {
            sign = -1;
        }
        double time2 = Math.abs(time);
        int hour = (int) Math.floor(time2);
        double remainder = (time2 - ((double) hour)) * 60.0d;
        int min = (int) Math.floor(remainder);
        double remainder2 = (remainder - ((double) min)) * 60.0d;
        int sec = (int) Math.floor(remainder2);
        int ms = (int) Math.floor((remainder2 - ((double) sec)) * 1000.0d);
        while (sec >= 60) {
            sec -= 60;
            min++;
        }
        while (min >= 60) {
            min -= 60;
            hour++;
        }
        Calendar calTime = (Calendar) cal.clone();
        calTime.set(11, hour * sign);
        calTime.set(12, min * sign);
        calTime.set(13, sec * sign);
        calTime.set(14, ms * sign);
        return calTime;
    }

    public static Calendar getDatePart(Calendar cal) {
        Calendar date = (Calendar) cal.clone();
        date.set(11, 0);
        date.set(12, 0);
        date.set(13, 0);
        date.set(14, 0);
        return date;
    }

    public static double getDynamicTimeDelta(Calendar cal) {
        return 7.581018518518518E-4d;
    }
}