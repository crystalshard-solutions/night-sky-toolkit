package com.crystalshard.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

import com.crystalshard.tables.SatelliteGeoCoord;

import java.util.ArrayList;
import java.util.List;

public class DrawSatelliteOrbitView extends AppCompatImageView {

    private double centerDegH;
    private double centerDegW;
    private double pixelDegH;
    private double pixelDegW;
    private Paint trackPaint;
    private Paint satellitePaint;
    private Paint borderPaint;

    // A View agora apenas guarda DADOS, não lógica de física
    private final List<SatelliteGeoCoord> trackPoints = new ArrayList<>();
    private SatelliteGeoCoord currentPosition = null;

    public boolean drawSatellite = false;

    public DrawSatelliteOrbitView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        trackPaint = new Paint();
        trackPaint.setColor(Color.argb(200, 255, 0, 0));
        trackPaint.setAntiAlias(true);
        trackPaint.setStrokeWidth(3.0f);
        trackPaint.setStyle(Paint.Style.FILL);

        satellitePaint = new Paint();
        satellitePaint.setColor(Color.RED);
        satellitePaint.setAntiAlias(true);
        satellitePaint.setStyle(Paint.Style.FILL);

        borderPaint = new Paint();
        borderPaint.setColor(Color.WHITE);
        borderPaint.setAntiAlias(true);
        borderPaint.setStyle(Paint.Style.STROKE);
        borderPaint.setStrokeWidth(2.0f);
    }

    /**
     * Recebe a lista de pontos do rastro já calculada pelo Fragmento.
     */
    public void setTrackPoints(List<SatelliteGeoCoord> points) {
        synchronized (trackPoints) {
            trackPoints.clear();
            if (points != null) {
                trackPoints.addAll(points);
            }
        }
        postInvalidate(); // Pede para redesenhar na thread de UI
    }

    /**
     * Recebe a posição atual do satélite para desenhar o ponto vermelho.
     */
    public void setCurrentSatellitePosition(SatelliteGeoCoord pos) {
        this.currentPosition = pos;
        this.drawSatellite = true;
        postInvalidate();
    }

    private double pixelX(double deg) {
        double offset = deg < this.centerDegW ? this.centerDegW - deg : (360.0d - deg) + this.centerDegW;
        return offset / this.pixelDegW;
    }

    private double pixelY(double deg) {
        return (this.centerDegH - deg) / this.pixelDegH;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas); // Desenha o mapa de fundo

        if (!drawSatellite) return;

        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (width == 0 || height == 0) return;

        this.pixelDegW = 360.0d / width;
        this.pixelDegH = 180.0d / height;
        this.centerDegW = ((width / 2.0d) * this.pixelDegW) - 9.5d;
        this.centerDegH = (height / 2.0d) * this.pixelDegH;

        // 1. DESENHA O RASTRO (Muito rápido, apenas linhas)
        synchronized (trackPoints) {
            if (trackPoints.size() > 1) {
                SatelliteGeoCoord prev = trackPoints.get(0);
                for (int i = 1; i < trackPoints.size(); i++) {
                    SatelliteGeoCoord curr = trackPoints.get(i);

                    double x1 = pixelX(prev.longitudeDeg);
                    double y1 = pixelY(prev.latitudeDeg);
                    double x2 = pixelX(curr.longitudeDeg);
                    double y2 = pixelY(curr.latitudeDeg);

                    // Evita linha cruzando o mapa horizontalmente
                    if (Math.abs(x2 - x1) < width / 2.0d) {
                        canvas.drawLine((float) x1, (float) y1, (float) x2, (float) y2, trackPaint);
                    }
                    prev = curr;
                }
            }
        }

        // 2. DESENHA O PONTO ATUAL
        if (currentPosition != null) {
            float satX = (float) pixelX(currentPosition.longitudeDeg);
            float satY = (float) pixelY(currentPosition.latitudeDeg);
            canvas.drawCircle(satX, satY, 8.0f, borderPaint);
            canvas.drawCircle(satX, satY, 6.0f, satellitePaint);
        }
    }
}