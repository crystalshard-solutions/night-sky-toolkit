package com.crystalshard.tables;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

public class Drawing {
    public static void drawPhase(Canvas canvas, int objectRadius, int centreX, int centreY, double phase, boolean leftDark) {
        int endX;
        int startX;
        Paint paint1 = new Paint();
        paint1.setARGB(170, 10, 10, 10);
        paint1.setStrokeWidth(1.0f);
        for (int yPos = 0; yPos < objectRadius; yPos++) {
            int xPos = (int) Math.round(Math.sqrt((double) ((objectRadius * objectRadius) - (yPos * yPos))));
            int terminatorOffset = (int) Math.round((1.0d - phase) * ((double) xPos) * 2.0d);
            if (leftDark) {
                startX = (xPos * -1) + centreX;
                endX = startX + terminatorOffset;
            } else {
                endX = xPos + centreX;
                startX = endX - terminatorOffset;
            }
            paint1.setARGB(170, 10, 10, 10);
            if (yPos > 0) {
                Canvas canvas2 = canvas;
                canvas2.drawLine((float) startX, (float) (centreY - yPos), (float) (endX + 1), (float) (centreY - yPos), paint1);
            }
            Canvas canvas3 = canvas;
            canvas3.drawLine((float) startX, (float) (centreY + yPos), (float) (endX + 1), (float) (centreY + yPos), paint1);
            int iterations = xPos / 10;
            int i = 1;
            boolean reachedEnd = false;
            while (i < iterations + 1 && !reachedEnd) {
                paint1.setARGB(160 - (i * 10), 10, 10, 10);
                if (leftDark) {
                    if ((endX - centreX) + i >= xPos) {
                        reachedEnd = true;
                    } else {
                        if (yPos > 0) {
                            canvas.drawPoint((float) (endX + i), (float) (centreY - yPos), paint1);
                        }
                        canvas.drawPoint((float) (endX + i), (float) (centreY + yPos), paint1);
                    }
                } else if ((startX - centreX) - i <= xPos * -1) {
                    reachedEnd = true;
                } else {
                    if (yPos > 0) {
                        canvas.drawPoint((float) (startX - i), (float) (centreY - yPos), paint1);
                    }
                    canvas.drawPoint((float) (startX - i), (float) (centreY + yPos), paint1);
                }
                i++;
            }
        }
    }

    public static void rectEllipse(Canvas canvas, double centerX, double centerY, double width, double height, int borderColor, double lineWidth) {
        Paint paint = new Paint();
        paint.setColor(borderColor);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth((float) lineWidth);
        paint.setAntiAlias(true);
        Path path = new Path();
        path.moveTo((float) centerX, (float) (centerY - (height / 2.0d)));
        path.cubicTo((float) ((width / 2.0d) + centerX), (float) (centerY - (height / 2.0d)), (float) ((width / 2.0d) + centerX), (float) ((height / 2.0d) + centerY), (float) centerX, (float) ((height / 2.0d) + centerY));
        path.cubicTo((float) (centerX - (width / 2.0d)), (float) ((height / 2.0d) + centerY), (float) (centerX - (width / 2.0d)), (float) (centerY - (height / 2.0d)), (float) centerX, (float) (centerY - (height / 2.0d)));
        canvas.drawPath(path, paint);
    }

    public static void ellipse(Canvas canvas, double focusX, double focusY, double SMA, double ecc, double angle, int color) {
        double b = SMA * Math.sqrt(1.0d - (ecc * ecc));
        double x1 = focusX - Math.floor((1.0d - ecc) * SMA);
        double y1 = focusY - Math.floor(b);
        double x2 = Math.floor(SMA * ecc) + focusX + Math.floor(SMA);
        double y2 = focusY + Math.floor(b);
        double centerX = focusX + Math.floor(SMA * ecc);
        double centerY = focusY;
        double xOffset = Math.floor((x2 - x1) * 0.2761423749154d);
        double yOffset = Math.floor((y2 - y1) * 0.2761423749154d);
        Point[] ctlPt = {new Point(x1, centerY), new Point(x1, centerY - yOffset), new Point(centerX - xOffset, y1), new Point(centerX, y1), new Point(centerX + xOffset, y1), new Point(x2, centerY - yOffset), new Point(x2, centerY), new Point(x2, centerY + yOffset), new Point(centerX + xOffset, y2), new Point(centerX, y2), new Point(centerX - xOffset, y2), new Point(x1, centerY + yOffset), new Point(x1, centerY)};
        double sinAng = MathExt.sin(angle);
        double cosAng = MathExt.cos(angle);
        Point constTerm = new Point((focusX - (focusX * cosAng)) - (focusY * sinAng), ((focusX * sinAng) + focusY) - (focusY * cosAng));
        Point point = new Point(0.0d, 0.0d);
        for (int i = 12; i >= 0; i--) {
            point.x = (ctlPt[i].x * cosAng) + (ctlPt[i].y * sinAng);
            point.y = (-1.0d * ctlPt[i].x * sinAng) + (ctlPt[i].y * cosAng);
            point.x += constTerm.x;
            point.y += constTerm.y;
            ctlPt[i].x = Math.floor(point.x);
            ctlPt[i].y = Math.floor(point.y);
        }
        Paint paint = new Paint();
        paint.setColor(color);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(2.0f);
        paint.setAntiAlias(true);
        Path path = new Path();
        path.moveTo((float) ctlPt[0].x, (float) ctlPt[0].y);
        path.cubicTo((float) ctlPt[1].x, (float) ctlPt[1].y, (float) ctlPt[2].x, (float) ctlPt[2].y, (float) ctlPt[3].x, (float) ctlPt[3].y);
        path.cubicTo((float) ctlPt[4].x, (float) ctlPt[4].y, (float) ctlPt[5].x, (float) ctlPt[5].y, (float) ctlPt[6].x, (float) ctlPt[6].y);
        path.cubicTo((float) ctlPt[7].x, (float) ctlPt[7].y, (float) ctlPt[8].x, (float) ctlPt[8].y, (float) ctlPt[9].x, (float) ctlPt[9].y);
        path.cubicTo((float) ctlPt[10].x, (float) ctlPt[10].y, (float) ctlPt[11].x, (float) ctlPt[11].y, (float) ctlPt[12].x, (float) ctlPt[12].y);
        canvas.drawPath(path, paint);
    }
}
