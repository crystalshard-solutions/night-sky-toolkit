package com.crystalshard.tables;

public class Util {
    public static String zeroPadString(double num, int zeros) {
        if (num < 10.0d && zeros == 3) {
            return "00" + String.valueOf(num);
        }
        if ((num >= 100.0d || zeros != 3) && num >= 10.0d) {
            return String.valueOf(num);
        }
        return '0' + String.valueOf(num);
    }

    public static String zeroPadString(int num, int zeros) {
        if (num < 10 && zeros == 3) {
            return "00" + String.valueOf(num);
        }
        if ((num >= 100 || zeros != 3) && num >= 10) {
            return String.valueOf(num);
        }
        return '0' + String.valueOf(num);
    }
}
