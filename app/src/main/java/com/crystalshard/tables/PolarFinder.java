package com.crystalshard.tables;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.utils.Utility;

import java.util.Calendar;

public class PolarFinder {
    Bitmap coverBitmap;
    boolean isNorthernHemisphere = true;
    PolarFinderConstellationLines polarFinderConstLines;
    PolarFinderConstellationNames polarFinderConstNames;
    PolarFinderStars polarFinderStars;
    float screenScaleFactor = 1.0f;
    int[] starColor = new int[6];

    private double ang(double HA, double decl, double lat, double dir) {
        double T1 = -1.0d * MathExt.cos(decl) * MathExt.sin(HA);
        double T2 = (MathExt.sin(decl) * MathExt.cos(lat)) - ((MathExt.cos(decl) * MathExt.sin(lat)) * MathExt.cos(HA));
        double ang = MathExt.atan(T1 / T2);
        if (T2 < 0.0d) {
            ang += 180.0d;
        }
        double ang2 = ang + dir;
        if (!this.isNorthernHemisphere) {
            ang2 += 180.0d;
        }
        return MathExt.putIn360Deg(ang2);
    }

    private double alt(double HA, double decl, double lat, double dir) {
        return MathExt.asin((MathExt.sin(decl) * MathExt.sin(lat)) + (MathExt.cos(lat) * MathExt.cos(decl) * MathExt.cos(HA)));
    }

    private double convertXaxis(double HA, double decl, double lat, double dir, double width, double mode) {
        return (-1.0d * width * ((90.0d - alt(HA, decl, lat, dir)) / 180.0d) * MathExt.sin(ang(HA, decl, lat, dir)) * 2.0d) + (0.5d * width);
    }

    private double convertYaxis(double HA, double decl, double lat, double dir, double height, double mode) {
        double d = -1.0d * height;
        return (d * ((90.0d - alt(HA, decl, lat, dir)) / 180.0d) * MathExt.cos(ang(HA, decl, lat, dir)) * 2.0d) + (height / 2.0d);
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
        if (this.isNorthernHemisphere) {
            canvas.drawText("N", ((float) (width / 2.0d)) + ((float) xOffset), (float) (yOffset + 30.0d), paint);
            canvas.drawText("S", ((float) (width / 2.0d)) + ((float) xOffset), ((float) (height - 5.0d)) + ((float) yOffset), paint);
            canvas.drawText("E", (float) (xOffset + 3.0d), ((float) (height / 2.0d)) + ((float) yOffset), paint);
            canvas.drawText("W", ((float) (width - 30.0d)) + ((float) xOffset), ((float) (height / 2.0d)) + ((float) yOffset), paint);
            return;
        }
        canvas.drawText("S", ((float) (width / 2.0d)) + ((float) xOffset), (float) (yOffset + 30.0d), paint);
        canvas.drawText("N", ((float) (width / 2.0d)) + ((float) xOffset), ((float) (height - 5.0d)) + ((float) yOffset), paint);
        canvas.drawText("W", (float) (xOffset + 3.0d), ((float) (height / 2.0d)) + ((float) yOffset), paint);
        canvas.drawText("E", ((float) (width - 30.0d)) + ((float) xOffset), ((float) (height / 2.0d)) + ((float) yOffset), paint);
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

    public PolarFinder(Context context) {
        this.polarFinderStars = new PolarFinderStars(context);
        this.polarFinderConstLines = new PolarFinderConstellationLines(context);
        this.polarFinderConstNames = new PolarFinderConstellationNames(context);
        this.coverBitmap = BitmapFactory.decodeResource(context.getResources(), R.drawable.planispherecover);
    }

    public void drawPolarFinder(Context context, Canvas canvas, double latitude, double longitude, double width, double height, int xOffset, int yOffset, Calendar date, double timezone, int horizonColor, int textColor, int constColor, boolean isNightMode) {
        double latitude2;
        ConstellationLineData[] constellationLines;
        StarData[] stars;
        String[] constNames;
        EquatorialCoordinate[] constPoints;
        if (width > height) {
            this.screenScaleFactor = ((float) width) / Utility.SCALEREFERENCELONG;
        } else {
            this.screenScaleFactor = ((float) width) / Utility.SCALEREFERENCESHORT;
        }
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
        if (latitude >= 0.0d) {
            this.isNorthernHemisphere = true;
            latitude2 = 89.5d;
        } else {
            this.isNorthernHemisphere = false;
            latitude2 = -89.5d;
        }
        Paint paint = new Paint();
        paint.setStrokeWidth(3.0f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        if (isNightMode) {
            paint.setColor(Color.rgb(60, 0, 0));
        } else {
            paint.setColor(Color.rgb(60, 60, 60));
        }
        canvas.drawCircle((float) ((width / 2.0d) + ((double) xOffset)), (float) ((width / 2.0d) + ((double) yOffset)), (float) 50, paint);
        canvas.drawLine((float) (((width / 2.0d) + ((double) xOffset)) - ((double) 50)), (float) ((width / 2.0d) + ((double) yOffset)), (float) ((width / 2.0d) + ((double) xOffset) + ((double) 50)), (float) ((width / 2.0d) + ((double) yOffset)), paint);
        canvas.drawLine((float) ((width / 2.0d) + ((double) xOffset)), (float) (((width / 2.0d) + ((double) yOffset)) - ((double) 50)), (float) ((width / 2.0d) + ((double) xOffset)), (float) ((width / 2.0d) + ((double) yOffset) + ((double) 50)), paint);
        Paint paint2 = new Paint();
        paint2.setStrokeWidth(1.0f);
        paint2.setAntiAlias(true);
        paint2.setColor(constColor);
        double halfWidth = width / 2.0d;
        double halfHeight = height / 2.0d;
        if (this.isNorthernHemisphere) {
            constellationLines = this.polarFinderConstLines.northConstellationLines;
        } else {
            constellationLines = this.polarFinderConstLines.southConstellationLines;
        }
        for (int i = 0; i < constellationLines.length; i++) {
            double HA1 = Coordinate.convertRightAscensionToHourAngle(constellationLines[i].ra1, date, longitude) * 15.0d;
            double HA2 = Coordinate.convertRightAscensionToHourAngle(constellationLines[i].ra2, date, longitude) * 15.0d;
            double x1 = convertXaxis(HA1, constellationLines[i].declination1, latitude2, (double) 0, width, (double) 0) + ((double) xOffset);
            double y1 = convertYaxis(HA1, constellationLines[i].declination1, latitude2, (double) 0, width, (double) 0) + ((double) yOffset);
            double x2 = convertXaxis(HA2, constellationLines[i].declination2, latitude2, (double) 0, width, (double) 0) + ((double) xOffset);
            double y2 = convertYaxis(HA2, constellationLines[i].declination2, latitude2, (double) 0, width, (double) 0) + ((double) yOffset);
            if (x1 - ((double) xOffset) >= 0.0d - halfWidth && x1 - ((double) xOffset) < width + halfWidth && x2 - ((double) xOffset) >= 0.0d - halfWidth && x2 - ((double) xOffset) < width + halfWidth && ((double) yOffset) + y1 >= 0.0d - halfHeight && ((double) yOffset) + y1 < height + halfHeight && ((double) yOffset) + y2 >= 0.0d - halfHeight && ((double) yOffset) + y2 < height + halfHeight) {
                canvas.drawLine((float) x1, (float) y1, (float) x2, (float) y2, paint2);
            }
        }
        paint2.setStrokeWidth(1.0f);
        paint2.setColor(textColor);
        paint2.setTextSize(16.0f * this.screenScaleFactor);
        if (this.isNorthernHemisphere) {
            stars = this.polarFinderStars.northStars;
        } else {
            stars = this.polarFinderStars.southStars;
        }
        for (int i2 = 0; i2 < stars.length; i2++) {
            double HA = Coordinate.convertRightAscensionToHourAngle(stars[i2].ra, date, longitude) * 15.0d;
            double x = convertXaxis(HA, stars[i2].declination, latitude2, (double) 0, width, (double) 0) + ((double) xOffset);
            double y = convertYaxis(HA, stars[i2].declination, latitude2, (double) 0, width, (double) 0) + ((double) yOffset);
            int brightness = 0;
            if (stars[i2].magnitude < 1.5d) {
                brightness = 5;
            } else if (stars[i2].magnitude >= 1.5d && stars[i2].magnitude < 3.0d) {
                brightness = 4;
            } else if (stars[i2].magnitude >= 3.0d && stars[i2].magnitude < 3.5d) {
                brightness = 3;
            } else if (stars[i2].magnitude >= 3.5d && stars[i2].magnitude < 4.0d) {
                brightness = 2;
            } else if (stars[i2].magnitude >= 4.0d && stars[i2].magnitude < 4.5d) {
                brightness = 1;
            } else if (stars[i2].magnitude >= 4.5d) {
                brightness = 0;
            }
            if (x - ((double) xOffset) > 0.0d && x - ((double) xOffset) < width && y - ((double) yOffset) > 0.0d && y - ((double) yOffset) < height) {
                if (stars[i2].commonName.length() > 0) {
                    canvas.drawText(stars[i2].commonName, (float) (3.0d + x), (float) (5.0d + y), paint2);
                }
                drawStar(canvas, x, y, brightness);
            }
        }
        if (this.isNorthernHemisphere) {
            constNames = this.polarFinderConstNames.northNames;
            constPoints = this.polarFinderConstNames.northNamePoints;
        } else {
            constNames = this.polarFinderConstNames.southNames;
            constPoints = this.polarFinderConstNames.southNamePoints;
        }
        for (int i3 = 0; i3 < constNames.length; i3++) {
            double HA3 = Coordinate.convertRightAscensionToHourAngle(constPoints[i3].rightAscension, date, longitude) * 15.0d;
            double x3 = convertXaxis(HA3, constPoints[i3].declination, latitude2, (double) 0, width, (double) 0) + ((double) xOffset);
            double y3 = convertYaxis(HA3, constPoints[i3].declination, latitude2, (double) 0, width, (double) 0) + ((double) yOffset);
            if (x3 - ((double) xOffset) > 0.0d && x3 - ((double) xOffset) < width && y3 - ((double) yOffset) > 0.0d && y3 - ((double) yOffset) < height) {
                Canvas canvas2 = canvas;
                canvas2.drawText(constNames[i3], (float) x3, (float) y3, paint2);
            }
        }
        paint2.setColor(textColor);
        showHorizon(canvas, width, height, xOffset, yOffset, horizonColor);
        showDirection(canvas, width, height, xOffset, yOffset, textColor);
    }
}
