package com.crystalshard.tables;

import java.text.DecimalFormat;

public class HMS {
    public int hour = 0;
    public int min = 0;
    public double sec = 0.0d;
    public int sign = 1;

    public HMS() {
    }

    public HMS(int hour2, int min2, double sec2) {
        setHMS(hour2, min2, sec2);
    }

    public HMS(double val) {
        setDec(val);
    }

    public void setSign(int num) {
        if (num < 0) {
            this.sign = -1;
        } else {
            this.sign = 1;
        }
    }

    public void setSign(double num) {
        if (num < 0.0d) {
            this.sign = -1;
        } else {
            this.sign = 1;
        }
    }

    public boolean isPositive() {
        if (this.sign == 1) {
            return true;
        }
        return false;
    }

    public void setHour(int hour2) {
        setSign(hour2);
        this.hour = Math.abs(hour2);
    }

    public void setMin(int min2) {
        if (this.hour == 0) {
            setSign(min2);
        }
        this.min = Math.abs(min2);
        while (this.min >= 60) {
            this.min -= 60;
            this.hour++;
        }
    }

    public void setSec(double sec2) {
        if (this.hour == 0 && this.min == 0) {
            setSign(sec2);
        }
        this.sec = Math.abs(sec2);
        while (this.sec >= 60.0d) {
            this.sec -= 60.0d;
            this.min++;
        }
        while (this.min >= 60) {
            this.min -= 60;
            this.hour++;
        }
    }

    public void setHMS(int hour2, int min2, double sec2) {
        setSign(hour2);
        this.hour = Math.abs(hour2);
        this.min = Math.abs(min2);
        this.sec = Math.abs(sec2);
        while (this.sec >= 60.0d) {
            this.sec -= 60.0d;
            this.min++;
        }
        while (this.min >= 60) {
            this.min -= 60;
            this.hour++;
        }
    }

    public void setDec(double dec) {
        setSign(dec);
        this.hour = (int) Math.floor(Math.abs(dec));
        double remainder = (Math.abs(dec) - ((double) this.hour)) * 60.0d;
        this.min = (int) Math.floor(remainder);
        this.sec = (remainder - ((double) this.min)) * 60.0d;
        while (this.sec >= 60.0d) {
            this.sec -= 60.0d;
            this.min++;
        }
        while (this.min >= 60) {
            this.min -= 60;
            this.hour++;
        }
    }

    public int getHour() {
        return this.hour * this.sign;
    }

    public int getMin() {
        if (this.hour == 0) {
            return this.min * this.sign;
        }
        return this.min;
    }

    public double getSec() {
        if (this.hour == 0 && this.min == 0) {
            return this.sec * ((double) this.sign);
        }
        return this.sec;
    }

    public double getDecFormat() {
        return (((double) this.hour) + (((double) this.min) / 60.0d) + (this.sec / 3600.0d)) * ((double) this.sign);
    }

    public String getString(int decimals) {
        String str = Util.zeroPadString(this.hour, 2) + "h " + Util.zeroPadString(this.min, 2) + "m " + new DecimalFormat("00.##").format(this.sec) + "s";
        if (!isPositive()) {
            return "-" + str;
        }
        return str;
    }
}
