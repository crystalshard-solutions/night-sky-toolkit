package com.crystalshard.tables;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.utils.Utility;
import java.util.Calendar;

public class Planisphere {
    PlanisphereConstellationLines constellationLines;
    Bitmap coverBitmap;
    Bitmap moonBitmap;
    Bitmap moonBitmapNight;
    int moonBitmapRadius = 8;
    int[] planetBitmapRadius = new int[8];
    Bitmap[] planetBitmaps = new Bitmap[8];
    Bitmap[] planetBitmapsNight = new Bitmap[8];
    PlanetConstants planetConstants = new PlanetConstants();
    PlanisphereStars planisphereStars;
    float screenScaleFactor = 1.0f;
    int[] starColor = new int[6];
    Bitmap sunBitmap;
    Bitmap sunBitmapNight;
    int sunBitmapRadius = 10;

    private double ang(double HA, double decl, double lat, double dir) {
        double T1 = -1.0d * MathExt.cos(decl) * MathExt.sin(HA);
        double T2 = (MathExt.sin(decl) * MathExt.cos(lat)) - ((MathExt.cos(decl) * MathExt.sin(lat)) * MathExt.cos(HA));
        double ang = MathExt.atan(T1 / T2);
        if (T2 < 0.0d) {
            ang += 180.0d;
        }
        return MathExt.putIn360Deg(ang + dir);
    }

    private double alt(double HA, double decl, double lat, double dir) {
        return MathExt.asin((MathExt.sin(decl) * MathExt.sin(lat)) + (MathExt.cos(lat) * MathExt.cos(decl) * MathExt.cos(HA)));
    }

    private double convertXaxis(double HA, double decl, double lat, double dir, double width, double mode) {
        double ang = ((90.0d - alt(HA, decl, lat, dir)) / 180.0d) * MathExt.sin(ang(HA, decl, lat, dir));
        if (mode != 0.0d) {
            ang *= 2.0d;
        }
        return (-1.0d * width * ang) + (0.5d * width);
    }

    private double convertYaxis(double HA, double decl, double lat, double dir, double height, double mode) {
        double offset;
        double alt = ((90.0d - alt(HA, decl, lat, dir)) / 180.0d) * MathExt.cos(ang(HA, decl, lat, dir));
        if (mode == 0.0d) {
            offset = height / 2.0d;
        } else if (mode == 1.0d) {
            alt *= 2.0d;
            offset = height / 2.0d;
        } else {
            alt *= 2.0d;
            offset = 0.0d;
        }
        return (-1.0d * height * alt) + offset;
    }

    private void showHorizon(Canvas canvas, double width, double height, int xOffset, int yOffset, int color) {
        if (((int) Math.round(width)) == ((int) Math.round(height))) {
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(color);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(2.0f);
            canvas.drawCircle((float) ((width / 2.0d) + ((double) xOffset)), (float) ((width / 2.0d) + ((double) yOffset)), (float) (width / 2.0d), paint);
            return;
        }
        Drawing.rectEllipse(canvas, (width / 2.0d) + ((double) xOffset), (height / 2.0d) + ((double) yOffset), 1.33d * width, height, color, 2.0d);
    }

    private void showDirection(Canvas canvas, double width, double height, int xOffset, int yOffset, int color) {
        Paint paint = new Paint();
        paint.setColor(color);
        paint.setTextSize(18.0f * this.screenScaleFactor);
        paint.setAntiAlias(true);
        canvas.drawText("N", ((float) (width / 2.0d)) + ((float) xOffset), (float) (yOffset + 30.0d), paint);
        canvas.drawText("S", ((float) (width / 2.0d)) + ((float) xOffset), ((float) (height - 5.0d)) + ((float) yOffset), paint);
        canvas.drawText("E", (float) (xOffset + 3.0d), ((float) (height / 2.0d)) + ((float) yOffset), paint);
        canvas.drawText("W", ((float) (width - 30.0d)) + ((float) xOffset), ((float) (height / 2.0d)) + ((float) yOffset), paint);
        canvas.drawText("Z", ((float) (width / 2.0d)) + ((float) xOffset), ((float) (height / 2.0d)) + ((float) yOffset), paint);
    }

    public void drawStar(Canvas canvas, double x, double y, int brightness) {
        Paint paint = new Paint();
        if (brightness == 5) {
            paint.setColor(this.starColor[0]);
            canvas.drawPoint((float) x, (float) y, paint);
            canvas.drawPoint((float) x, (float) (1.0d + y), paint);
            canvas.drawPoint((float) x, (float) (y - 1.0d), paint);
            canvas.drawPoint((float) (1.0d + x), (float) y, paint);
            canvas.drawPoint((float) (x - 1.0d), (float) y, paint);
            paint.setColor(this.starColor[2]);
            canvas.drawPoint((float) (x - 1.0d), (float) (1.0d + y), paint);
            canvas.drawPoint((float) (1.0d + x), (float) (y - 1.0d), paint);
            canvas.drawPoint((float) (1.0d + x), (float) (1.0d + y), paint);
            canvas.drawPoint((float) (x - 1.0d), (float) (1.0d + y), paint);
            paint.setColor(this.starColor[3]);
            canvas.drawPoint((float) x, (float) (2.0d + y), paint);
            canvas.drawPoint((float) x, (float) (y - 2.0d), paint);
            canvas.drawPoint((float) (x - 2.0d), (float) y, paint);
            canvas.drawPoint((float) (2.0d + x), (float) y, paint);
            paint.setColor(this.starColor[4]);
            canvas.drawPoint((float) (1.0d + x), (float) (2.0d + y), paint);
            canvas.drawPoint((float) (x - 1.0d), (float) (2.0d + y), paint);
            canvas.drawPoint((float) (1.0d + x), (float) (y - 2.0d), paint);
            canvas.drawPoint((float) (x - 1.0d), (float) (y - 2.0d), paint);
            canvas.drawPoint((float) (2.0d + x), (float) (1.0d + y), paint);
            canvas.drawPoint((float) (2.0d + x), (float) (y - 1.0d), paint);
            canvas.drawPoint((float) (x - 2.0d), (float) (1.0d + y), paint);
            canvas.drawPoint((float) (x - 2.0d), (float) (y - 1.0d), paint);
        } else if (brightness == 4) {
            paint.setColor(this.starColor[0]);
            canvas.drawPoint((float) x, (float) y, paint);
            canvas.drawPoint((float) x, (float) (1.0d + y), paint);
            canvas.drawPoint((float) x, (float) (y - 1.0d), paint);
            canvas.drawPoint((float) (1.0d + x), (float) y, paint);
            canvas.drawPoint((float) (x - 1.0d), (float) y, paint);
            paint.setColor(this.starColor[3]);
            canvas.drawPoint((float) (x - 1.0d), (float) (1.0d + y), paint);
            canvas.drawPoint((float) (1.0d + x), (float) (y - 1.0d), paint);
            canvas.drawPoint((float) (1.0d + x), (float) (1.0d + y), paint);
            canvas.drawPoint((float) (x - 1.0d), (float) (1.0d + y), paint);
            paint.setColor(this.starColor[4]);
            canvas.drawPoint((float) x, (float) (2.0d + y), paint);
            canvas.drawPoint((float) x, (float) (y - 2.0d), paint);
            canvas.drawPoint((float) (x - 2.0d), (float) y, paint);
            canvas.drawPoint((float) (2.0d + x), (float) y, paint);
            paint.setColor(this.starColor[5]);
            canvas.drawPoint((float) (1.0d + x), (float) (2.0d + y), paint);
            canvas.drawPoint((float) (x - 1.0d), (float) (2.0d + y), paint);
            canvas.drawPoint((float) (1.0d + x), (float) (y - 2.0d), paint);
            canvas.drawPoint((float) (x - 1.0d), (float) (y - 2.0d), paint);
            canvas.drawPoint((float) (2.0d + x), (float) (1.0d + y), paint);
            canvas.drawPoint((float) (2.0d + x), (float) (y - 1.0d), paint);
            canvas.drawPoint((float) (x - 2.0d), (float) (1.0d + y), paint);
            canvas.drawPoint((float) (x - 2.0d), (float) (y - 1.0d), paint);
        } else if (brightness == 3) {
            paint.setColor(this.starColor[0]);
            canvas.drawPoint((float) x, (float) y, paint);
            paint.setColor(this.starColor[3]);
            canvas.drawPoint((float) x, (float) (1.0d + y), paint);
            canvas.drawPoint((float) x, (float) (y - 1.0d), paint);
            canvas.drawPoint((float) (1.0d + x), (float) y, paint);
            canvas.drawPoint((float) (x - 1.0d), (float) y, paint);
            paint.setColor(this.starColor[4]);
            canvas.drawPoint((float) (x - 1.0d), (float) (1.0d + y), paint);
            canvas.drawPoint((float) (1.0d + x), (float) (y - 1.0d), paint);
            canvas.drawPoint((float) (1.0d + x), (float) (1.0d + y), paint);
            canvas.drawPoint((float) (x - 1.0d), (float) (1.0d + y), paint);
        } else if (brightness == 2) {
            paint.setColor(this.starColor[1]);
            canvas.drawPoint((float) x, (float) y, paint);
            paint.setColor(this.starColor[4]);
            canvas.drawPoint((float) x, (float) (1.0d + y), paint);
            canvas.drawPoint((float) x, (float) (y - 1.0d), paint);
            canvas.drawPoint((float) (1.0d + x), (float) y, paint);
            canvas.drawPoint((float) (x - 1.0d), (float) y, paint);
            paint.setColor(this.starColor[5]);
            canvas.drawPoint((float) (x - 1.0d), (float) (1.0d + y), paint);
            canvas.drawPoint((float) (1.0d + x), (float) (y - 1.0d), paint);
            canvas.drawPoint((float) (1.0d + x), (float) (1.0d + y), paint);
            canvas.drawPoint((float) (x - 1.0d), (float) (1.0d + y), paint);
        } else if (brightness == 1) {
            paint.setColor(this.starColor[1]);
            canvas.drawPoint((float) x, (float) y, paint);
            paint.setColor(this.starColor[3]);
            canvas.drawPoint((float) x, (float) (1.0d + y), paint);
            canvas.drawPoint((float) x, (float) (y - 1.0d), paint);
            canvas.drawPoint((float) (1.0d + x), (float) y, paint);
            canvas.drawPoint((float) (x - 1.0d), (float) y, paint);
        } else if (brightness == 0) {
            paint.setColor(this.starColor[3]);
            canvas.drawPoint((float) x, (float) y, paint);
            paint.setColor(this.starColor[5]);
            canvas.drawPoint((float) x, (float) (1.0d + y), paint);
            canvas.drawPoint((float) x, (float) (y - 1.0d), paint);
            canvas.drawPoint((float) (1.0d + x), (float) y, paint);
            canvas.drawPoint((float) (x - 1.0d), (float) y, paint);
        }
    }

    public Planisphere(Context context) {
        this.planisphereStars = new PlanisphereStars(context);
        this.constellationLines = new PlanisphereConstellationLines(context);
        this.coverBitmap = BitmapFactory.decodeResource(context.getResources(), R.drawable.planispherecover);
//        this.sunBitmapNight = BitmapFactory.decodeResource(context.getResources(), R.drawable.sunsmall_night);
//        this.moonBitmapNight = BitmapFactory.decodeResource(context.getResources(), R.drawable.moonsmall_night);
//        this.planetBitmapsNight[0] = BitmapFactory.decodeResource(context.getResources(), R.drawable.mercurysmall_night);
//        this.planetBitmapsNight[1] = BitmapFactory.decodeResource(context.getResources(), R.drawable.venussmall_night);
//        this.planetBitmapsNight[2] = BitmapFactory.decodeResource(context.getResources(), R.drawable.earthsmall_night);
//        this.planetBitmapsNight[3] = BitmapFactory.decodeResource(context.getResources(), R.drawable.marssmall_night);
//        this.planetBitmapsNight[4] = BitmapFactory.decodeResource(context.getResources(), R.drawable.jupitersmall_night);
//        this.planetBitmapsNight[5] = BitmapFactory.decodeResource(context.getResources(), R.drawable.saturnsmall_night);
//        this.planetBitmapsNight[6] = BitmapFactory.decodeResource(context.getResources(), R.drawable.uranussmall_night);
//        this.planetBitmapsNight[7] = BitmapFactory.decodeResource(context.getResources(), R.drawable.neptunesmall_night);
        this.sunBitmap = BitmapFactory.decodeResource(context.getResources(), R.drawable.sunsmall);
        this.moonBitmap = BitmapFactory.decodeResource(context.getResources(), R.drawable.moonsmall);
        this.planetBitmaps[0] = BitmapFactory.decodeResource(context.getResources(), R.drawable.mercurysmall);
        this.planetBitmaps[1] = BitmapFactory.decodeResource(context.getResources(), R.drawable.venussmall);
        this.planetBitmaps[2] = BitmapFactory.decodeResource(context.getResources(), R.drawable.earthsmall);
        this.planetBitmaps[3] = BitmapFactory.decodeResource(context.getResources(), R.drawable.marssmall);
        this.planetBitmaps[4] = BitmapFactory.decodeResource(context.getResources(), R.drawable.jupitersmall);
        this.planetBitmaps[5] = BitmapFactory.decodeResource(context.getResources(), R.drawable.saturnsmall);
        this.planetBitmaps[6] = BitmapFactory.decodeResource(context.getResources(), R.drawable.uranussmall);
        this.planetBitmaps[7] = BitmapFactory.decodeResource(context.getResources(), R.drawable.neptunesmall);
        this.planetBitmapRadius[0] = 6;
        this.planetBitmapRadius[1] = 6;
        this.planetBitmapRadius[2] = 6;
        this.planetBitmapRadius[3] = 6;
        this.planetBitmapRadius[4] = 8;
        this.planetBitmapRadius[5] = 11;
        this.planetBitmapRadius[6] = 6;
        this.planetBitmapRadius[7] = 6;
    }

    public void drawPlanisphere(Context context, Canvas canvas, double latitude, double longitude, double width, double height, int xOffset, int yOffset, Calendar date, double timezone, int horizonColor, int textColor, int constColor, boolean isNightMode) {
        if (width > height) {
            this.screenScaleFactor = ((float) width) / Utility.SCALEREFERENCELONG;
        } else {
            this.screenScaleFactor = ((float) width) / Utility.SCALEREFERENCESHORT;
        }
        this.planetBitmapRadius[0] = (int) Math.floor((double) (6.0f * this.screenScaleFactor));
        this.planetBitmapRadius[1] = (int) Math.floor((double) (6.0f * this.screenScaleFactor));
        this.planetBitmapRadius[2] = (int) Math.floor((double) (6.0f * this.screenScaleFactor));
        this.planetBitmapRadius[3] = (int) Math.floor((double) (6.0f * this.screenScaleFactor));
        this.planetBitmapRadius[4] = (int) Math.floor((double) (8.0f * this.screenScaleFactor));
        this.planetBitmapRadius[5] = (int) Math.floor((double) (11.0f * this.screenScaleFactor));
        this.planetBitmapRadius[6] = (int) Math.floor((double) (6.0f * this.screenScaleFactor));
        this.planetBitmapRadius[7] = (int) Math.floor((double) (6.0f * this.screenScaleFactor));
        this.sunBitmapRadius = (int) Math.floor((double) (10.0f * this.screenScaleFactor));
        this.moonBitmapRadius = (int) Math.floor((double) (8.0f * this.screenScaleFactor));
        if (isNightMode) {
            this.starColor[0] = Color.rgb(255, 0, 0);
            this.starColor[1] = Color.rgb(210, 0, 0);
            this.starColor[2] = Color.rgb(180, 0, 0);
            this.starColor[3] = Color.rgb(150, 0, 0);
            this.starColor[4] = Color.rgb(120, 0, 0);
            this.starColor[5] = Color.rgb(100, 0, 0);
        } else {
            this.starColor[0] = Color.rgb(255, 255, 255);
            this.starColor[1] = Color.rgb(210, 210, 210);
            this.starColor[2] = Color.rgb(180, 180, 180);
            this.starColor[3] = Color.rgb(150, 150, 150);
            this.starColor[4] = Color.rgb(120, 120, 120);
            this.starColor[5] = Color.rgb(100, 100, 100);
        }
        Paint paint = new Paint();
        paint.setStrokeWidth(1.0f);
        paint.setAntiAlias(true);
        paint.setColor(constColor);
        double halfWidth = width / 2.0d;
        double halfHeight = height / 2.0d;
        for (int i = 0; i < this.constellationLines.constellationLines.length; i++) {
            double HA1 = Coordinate.convertRightAscensionToHourAngle(this.constellationLines.constellationLines[i].ra1, date, longitude) * 15.0d;
            double HA2 = Coordinate.convertRightAscensionToHourAngle(this.constellationLines.constellationLines[i].ra2, date, longitude) * 15.0d;
            double x1 = convertXaxis(HA1, this.constellationLines.constellationLines[i].declination1, latitude, (double) 0, width, (double) 0) + ((double) xOffset);
            double y1 = convertYaxis(HA1, this.constellationLines.constellationLines[i].declination1, latitude, (double) 0, width, (double) 0) + ((double) yOffset);
            double x2 = convertXaxis(HA2, this.constellationLines.constellationLines[i].declination2, latitude, (double) 0, width, (double) 0) + ((double) xOffset);
            double y2 = convertYaxis(HA2, this.constellationLines.constellationLines[i].declination2, latitude, (double) 0, width, (double) 0) + ((double) yOffset);
            if (x1 - ((double) xOffset) >= 0.0d - halfWidth && x1 - ((double) xOffset) < width + halfWidth && x2 - ((double) xOffset) >= 0.0d - halfWidth && x2 - ((double) xOffset) < width + halfWidth && ((double) yOffset) + y1 >= 0.0d - halfHeight && ((double) yOffset) + y1 < height + halfHeight && ((double) yOffset) + y2 >= 0.0d - halfHeight && ((double) yOffset) + y2 < height + halfHeight) {
                canvas.drawLine((float) x1, (float) y1, (float) x2, (float) y2, paint);
            }
        }
        paint.setStrokeWidth(1.0f);
        paint.setColor(textColor);
        paint.setTextSize(18.0f * this.screenScaleFactor);
        for (int i2 = 0; i2 < this.planisphereStars.stars.length; i2++) {
            double HA = Coordinate.convertRightAscensionToHourAngle(this.planisphereStars.stars[i2].ra, date, longitude) * 15.0d;
            double x = convertXaxis(HA, this.planisphereStars.stars[i2].declination, latitude, (double) 0, width, (double) 0) + ((double) xOffset);
            double y = convertYaxis(HA, this.planisphereStars.stars[i2].declination, latitude, (double) 0, width, (double) 0) + ((double) yOffset);
            int brightness = 0;
            if (this.planisphereStars.stars[i2].magnitude < 1.5d) {
                brightness = 5;
            } else if (this.planisphereStars.stars[i2].magnitude >= 1.5d && this.planisphereStars.stars[i2].magnitude < 3.0d) {
                brightness = 4;
            } else if (this.planisphereStars.stars[i2].magnitude >= 3.0d && this.planisphereStars.stars[i2].magnitude < 3.5d) {
                brightness = 3;
            } else if (this.planisphereStars.stars[i2].magnitude >= 3.5d && this.planisphereStars.stars[i2].magnitude < 4.0d) {
                brightness = 2;
            } else if (this.planisphereStars.stars[i2].magnitude >= 4.0d && this.planisphereStars.stars[i2].magnitude < 4.5d) {
                brightness = 1;
            } else if (this.planisphereStars.stars[i2].magnitude >= 4.5d) {
                brightness = 0;
            }
            if (x - ((double) xOffset) > 0.0d && x - ((double) xOffset) < width && y - ((double) yOffset) > 0.0d && y - ((double) yOffset) < height) {
                if (this.planisphereStars.stars[i2].commonName.length() > 0) {
                    canvas.drawText(this.planisphereStars.stars[i2].commonName, (float) (3.0d + x), (float) (5.0d + y), paint);
                }
                drawStar(canvas, x, y, brightness);
            }
        }
        paint.setColor(textColor);
        for (int i3 = 0; i3 < 8; i3++) {
            if (i3 != 2) {
                EquatorialCoordinate planetPos = Planets.getApparentEquPos(date, PlanetEnum.values()[i3]);
                double HA3 = Coordinate.convertRightAscensionToHourAngle(planetPos.rightAscension, date, longitude) * 15.0d;
                double x3 = convertXaxis(HA3, planetPos.declination, latitude, (double) 0, width, (double) 0) + ((double) xOffset);
                double y3 = convertYaxis(HA3, planetPos.declination, latitude, (double) 0, width, (double) 0) + ((double) yOffset);
                if (isNightMode) {
                    canvas.drawBitmap(this.planetBitmapsNight[i3], (Rect) null, new Rect((int) (x3 - ((double) this.planetBitmapRadius[i3])), (int) (y3 - ((double) this.planetBitmapRadius[i3])), (int) (((double) this.planetBitmapRadius[i3]) + x3), (int) (((double) this.planetBitmapRadius[i3]) + y3)), paint);
                } else {
                    canvas.drawBitmap(this.planetBitmaps[i3], (Rect) null, new Rect((int) (x3 - ((double) this.planetBitmapRadius[i3])), (int) (y3 - ((double) this.planetBitmapRadius[i3])), (int) (((double) this.planetBitmapRadius[i3]) + x3), (int) (((double) this.planetBitmapRadius[i3]) + y3)), paint);
                }
                canvas.drawText(context.getResources().getString(this.planetConstants.planets[i3].name), ((float) x3) + 8.0f, ((float) y3) + 8.0f, paint);
            }
        }
        EquatorialCoordinate moonPos = Moon.getApparentMoonPos(date);
        double HA4 = Coordinate.convertRightAscensionToHourAngle(moonPos.rightAscension, date, longitude) * 15.0d;
        double x4 = convertXaxis(HA4, moonPos.declination, latitude, (double) 0, width, (double) 0) + ((double) xOffset);
        double y4 = convertYaxis(HA4, moonPos.declination, latitude, (double) 0, width, (double) 0) + ((double) yOffset);
        if (isNightMode) {
            canvas.drawBitmap(this.moonBitmapNight, (Rect) null, new Rect((int) (x4 - ((double) this.moonBitmapRadius)), (int) (y4 - ((double) this.moonBitmapRadius)), (int) (((double) this.moonBitmapRadius) + x4), (int) (((double) this.moonBitmapRadius) + y4)), paint);
        } else {
            canvas.drawBitmap(this.moonBitmap, (Rect) null, new Rect((int) (x4 - ((double) this.moonBitmapRadius)), (int) (y4 - ((double) this.moonBitmapRadius)), (int) (((double) this.moonBitmapRadius) + x4), (int) (((double) this.moonBitmapRadius) + y4)), paint);
        }
        canvas.drawText("Moon", ((float) x4) + 8.0f, ((float) y4) + 8.0f, paint);
        EquatorialCoordinate sunPos = Sun.getApparentSunPos(date);
        double HA5 = Coordinate.convertRightAscensionToHourAngle(sunPos.rightAscension, date, longitude) * 15.0d;
        double x5 = convertXaxis(HA5, sunPos.declination, latitude, (double) 0, width, (double) 0) + ((double) xOffset);
        double y5 = convertYaxis(HA5, sunPos.declination, latitude, (double) 0, width, (double) 0) + ((double) yOffset);
        if (isNightMode) {
            canvas.drawBitmap(this.sunBitmapNight, (Rect) null, new Rect((int) (x5 - ((double) this.sunBitmapRadius)), (int) (y5 - ((double) this.sunBitmapRadius)), (int) (((double) this.sunBitmapRadius) + x5), (int) (((double) this.sunBitmapRadius) + y5)), paint);
        } else {
            canvas.drawBitmap(this.sunBitmap, (Rect) null, new Rect((int) (x5 - ((double) this.sunBitmapRadius)), (int) (y5 - ((double) this.sunBitmapRadius)), (int) (((double) this.sunBitmapRadius) + x5), (int) (((double) this.sunBitmapRadius) + y5)), paint);
        }
        canvas.drawText("Sun", ((float) x5) + 8.0f, ((float) y5) + 8.0f, paint);
        canvas.drawBitmap(this.coverBitmap, (Rect) null, new Rect(xOffset, yOffset, (int) (((double) xOffset) + width), (int) (((double) yOffset) + height)), paint);
        showHorizon(canvas, width, height, xOffset, yOffset, horizonColor);
        showDirection(canvas, width, height, xOffset, yOffset, textColor);
    }
}
