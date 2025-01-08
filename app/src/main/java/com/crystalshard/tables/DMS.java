package com.crystalshard.tables;

import java.text.DecimalFormat;

public class DMS {
    public int deg = 0;
    public int min = 0;
    public double sec = 0.0d;
    public int sign = 1;

    public DMS() {
    }

    public DMS(int deg2, int min2, double sec2) {
        setDMS(deg2, min2, sec2);
    }

    public DMS(double val) {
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

    public void setDeg(int deg2) {
        setSign(deg2);
        this.deg = Math.abs(deg2);
    }

    public void setMin(int min2) {
        if (this.deg == 0) {
            setSign(min2);
        }
        this.min = Math.abs(min2);
        while (this.min >= 60) {
            this.min -= 60;
            this.deg++;
        }
    }

    public void setSec(double sec2) {
        if (this.deg == 0 && this.min == 0) {
            setSign(sec2);
        }
        this.sec = Math.abs(sec2);
        while (this.sec >= 60.0d) {
            this.sec -= 60.0d;
            this.min++;
        }
        while (this.min >= 60) {
            this.min -= 60;
            this.deg++;
        }
    }

    public void setDMS(int deg2, int min2, double sec2) {
        setSign(deg2);
        this.deg = Math.abs(deg2);
        this.min = Math.abs(min2);
        this.sec = Math.abs(sec2);
        while (this.sec >= 60.0d) {
            this.sec -= 60.0d;
            this.min++;
        }
        while (this.min >= 60) {
            this.min -= 60;
            this.deg++;
        }
    }

    public void setDec(double dec) {
        setSign(dec);
        this.deg = (int) Math.floor(Math.abs(dec));
        double remainder = (Math.abs(dec) - ((double) this.deg)) * 60.0d;
        this.min = (int) Math.floor(remainder);
        this.sec = (remainder - ((double) this.min)) * 60.0d;
        while (this.sec >= 60.0d) {
            this.sec -= 60.0d;
            this.min++;
        }
        while (this.min >= 60) {
            this.min -= 60;
            this.deg++;
        }
    }

    public int getDeg() {
        return this.deg * this.sign;
    }

    public int getMin() {
        if (this.deg == 0) {
            return this.min * this.sign;
        }
        return this.min;
    }

    public double getSec() {
        if (this.deg == 0 && this.min == 0) {
            return this.sec * ((double) this.sign);
        }
        return this.sec;
    }

    public double getDecFormat() {
        return (((double) this.deg) + (((double) this.min) / 60.0d) + (this.sec / 3600.0d)) * ((double) this.sign);
    }

    public String getString(int decimals) {
        String str = Util.zeroPadString(this.deg, 3) + "° " + Util.zeroPadString(this.min, 2) + "' " + new DecimalFormat("00.##").format(this.sec) + "\"";
        if (!isPositive()) {
            return "-" + str;
        }
        return str;
    }
}
