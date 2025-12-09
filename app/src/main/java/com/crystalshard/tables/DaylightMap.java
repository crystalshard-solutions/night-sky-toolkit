package com.crystalshard.tables;

import static android.content.Context.MODE_PRIVATE;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class DaylightMap {
    private static double centerDegW = 0.0d;
    private static double centerDegH = 0.0d;
    private static double pixelDegW = 0.0d;
    private static double pixelDegH = 0.0d;
    static DateFormat longTimeFormat = new SimpleDateFormat("dd MMM yyyy HH:mm:ss");

    private static double pixelX(double deg) {
        double offset = deg < centerDegW ? centerDegW - deg : (360.0d - deg) + centerDegW;
        return offset / pixelDegW;
    }

    private static double pixelY(double deg) {
        return (centerDegH - deg) / pixelDegH;
    }

    private static double pixelLambda(double x) {
        double deg = x * pixelDegW;
        return deg < centerDegW ? centerDegW - deg : (360.0d - deg) + centerDegW;
    }

    private static double pixelPhi(double y) {
        return centerDegH - (pixelDegH * y);
    }

    public static void drawDayNightMapOld(Canvas canvas, Calendar utcDate, int width, int height, Bitmap sunBitmap, Bitmap moonBitmap, Bitmap locationBitmap, double latitude, double longitude) {
        pixelDegW = 360.0d / width;
        pixelDegH = 180.0d / height;
        centerDegW = ((width / 2.0d) * pixelDegW) - 2.0d; // -2 to try adjust to the map...
        centerDegH = (height / 2.0d) * pixelDegH;
        EquatorialCoordinate sunPos = Sun.getApparentSunPos(utcDate);
        double sunGHA = Coordinate.convertRightAscensionToHourAngle(sunPos.rightAscension, utcDate, 0.0d) * 15.0d;
        EquatorialCoordinate moonPos = Moon.getApparentMoonPos(utcDate);
        double moonGHA = Coordinate.convertRightAscensionToHourAngle(moonPos.rightAscension, utcDate, 0.0d) * 15.0d;
        boolean northSun = sunPos.declination >= 0.0d;

        Paint civilTwiPaint = new Paint();
        civilTwiPaint.setColor(Color.argb(60, 0, 0, 0));
        civilTwiPaint.setStyle(Paint.Style.FILL);
        for (int x = 0; x < width; x++) {
            if (northSun) {
                for (int y = 0; y < height; y++) {
                    double lambda = pixelLambda(x);
                    double phi = pixelPhi(y) + -0.5;
                    double centralAngle = (MathExt.sin(phi) * MathExt.sin(sunPos.declination)) + (MathExt.cos(phi) * MathExt.cos(sunPos.declination) * MathExt.cos(sunGHA - lambda));
                    if (MathExt.acos(centralAngle) >= 90.0d) {
                        int rectHeight = height - y;
                        canvas.drawRect(x, y, x + 1, y + rectHeight, civilTwiPaint);
                        break;
                    }
                }
            } else {
                for (int y2 = height - 1; y2 >= 0; y2--) {
                    double lambda2 = pixelLambda(x);
                    double phi2 = pixelPhi(y2) + 0.5;
                    double centralAngle2 = (MathExt.sin(phi2) * MathExt.sin(sunPos.declination)) + (MathExt.cos(phi2) * MathExt.cos(sunPos.declination) * MathExt.cos(sunGHA - lambda2));
                    if (MathExt.acos(centralAngle2) >= 90.0d) {
                        int rectHeight2 = y2 + 1;
                        canvas.drawRect(x, 0, x + 1, rectHeight2, civilTwiPaint);
                        break;
                    }
                }
            }
        }

        Paint nautTwiPaint = new Paint();
        nautTwiPaint.setColor(Color.argb(70, 0, 0, 0));
        nautTwiPaint.setStyle(Paint.Style.FILL);
        for (int x = 0; x < width; x++) {
            if (northSun) {
                for (int y = 0; y < height; y++) {
                    double lambda = pixelLambda(x);
                    double phi = pixelPhi(y) + -0.5;
                    double centralAngle = (MathExt.sin(phi) * MathExt.sin(sunPos.declination)) + (MathExt.cos(phi) * MathExt.cos(sunPos.declination) * MathExt.cos(sunGHA - lambda));
                    if (MathExt.acos(centralAngle) >= 96.0d) {
                        int rectHeight = height - y;
                        canvas.drawRect(x, y, x + 1, y + rectHeight, nautTwiPaint);
                        break;
                    }
                }
            } else {
                for (int y2 = height - 1; y2 >= 0; y2--) {
                    double lambda2 = pixelLambda(x);
                    double phi2 = pixelPhi(y2) + 0.5;
                    double centralAngle2 = (MathExt.sin(phi2) * MathExt.sin(sunPos.declination)) + (MathExt.cos(phi2) * MathExt.cos(sunPos.declination) * MathExt.cos(sunGHA - lambda2));
                    if (MathExt.acos(centralAngle2) >= 96.0d) {
                        int rectHeight2 = y2 + 1;
                        canvas.drawRect(x, 0, x + 1, rectHeight2, nautTwiPaint);
                        break;
                    }
                }
            }
        }

        Paint astroTwiPaint = new Paint();
        astroTwiPaint.setColor(Color.argb(80, 0, 0, 0));
        astroTwiPaint.setStyle(Paint.Style.FILL);
        for (int x = 0; x < width; x++) {
            if (northSun) {
                for (int y = 0; y < height; y++) {
                    double lambda = pixelLambda(x);
                    double phi = pixelPhi(y) + -0.5;
                    double centralAngle = (MathExt.sin(phi) * MathExt.sin(sunPos.declination)) + (MathExt.cos(phi) * MathExt.cos(sunPos.declination) * MathExt.cos(sunGHA - lambda));
                    if (MathExt.acos(centralAngle) >= 102.0d) {
                        int rectHeight = height - y;
                        canvas.drawRect(x, y, x + 1, y + rectHeight, astroTwiPaint);
                        break;
                    }
                }
            } else {
                for (int y2 = height - 1; y2 >= 0; y2--) {
                    double lambda2 = pixelLambda(x);
                    double phi2 = pixelPhi(y2) + 0.5;
                    double centralAngle2 = (MathExt.sin(phi2) * MathExt.sin(sunPos.declination)) + (MathExt.cos(phi2) * MathExt.cos(sunPos.declination) * MathExt.cos(sunGHA - lambda2));
                    if (MathExt.acos(centralAngle2) >= 102.0d) {
                        int rectHeight2 = y2 + 1;
                        canvas.drawRect(x, 0, x + 1, rectHeight2, astroTwiPaint);
                        break;
                    }
                }
            }
        }

        Paint nightPaint = new Paint();
        nightPaint.setColor(Color.argb(90, 0, 0, 0));
        nightPaint.setStyle(Paint.Style.FILL);
        for (int x = 0; x < width; x++) {
            if (northSun) {
                for (int y = 0; y < height; y++) {
                    double lambda = pixelLambda(x);
                    double phi = pixelPhi(y) + -0.5;
                    double centralAngle = (MathExt.sin(phi) * MathExt.sin(sunPos.declination)) + (MathExt.cos(phi) * MathExt.cos(sunPos.declination) * MathExt.cos(sunGHA - lambda));
                    if (MathExt.acos(centralAngle) >= 108.0d) {
                        int rectHeight = height - y;
                        canvas.drawRect(x, y, x + 1, y + rectHeight, nightPaint);
                        break;
                    }
                }
            } else {
                for (int y2 = height - 1; y2 >= 0; y2--) {
                    double lambda2 = pixelLambda(x);
                    double phi2 = pixelPhi(y2) + 0.5;
                    double centralAngle2 = (MathExt.sin(phi2) * MathExt.sin(sunPos.declination)) + (MathExt.cos(phi2) * MathExt.cos(sunPos.declination) * MathExt.cos(sunGHA - lambda2));
                    if (MathExt.acos(centralAngle2) >= 108.0d) {
                        int rectHeight2 = y2 + 1;
                        canvas.drawRect(x, 0, x + 1, rectHeight2, nightPaint);
                        break;
                    }
                }
            }
        }

        Paint objPaint = new Paint();
        canvas.drawBitmap(sunBitmap, null, new Rect(((int) pixelX(sunGHA)) - 13, ((int) pixelY(sunPos.declination)) - 13, ((int) pixelX(sunGHA)) + 13, ((int) pixelY(sunPos.declination)) + 13), objPaint);
        canvas.drawBitmap(moonBitmap, null, new Rect(((int) pixelX(moonGHA)) - 13, ((int) pixelY(moonPos.declination)) - 13, ((int) pixelX(moonGHA)) + 13, ((int) pixelY(moonPos.declination)) + 13), objPaint);
//        objPaint.setColor(-9868951);
//        objPaint.setTextSize(40.0f);
//        canvas.drawText(longTimeFormat.format(utcDate.getTime()) + " (UTC)", 20.0f, 40.0f, objPaint);

        HorizonCoordinate horCoord = new HorizonCoordinate();
        horCoord.altitude = 90f;
        horCoord.azimuth = 0f;
        EquatorialCoordinate rade = Coordinate.convertHorToEqu(utcDate, longitude, latitude, horCoord);
        double myHA = Coordinate.convertRightAscensionToHourAngle(rade.rightAscension, utcDate, 0.0d) * 15.0d;
        Paint locationPaint = new Paint();
        canvas.drawBitmap(locationBitmap, null, new Rect(((int) pixelX(myHA)) - 13, ((int) pixelY(rade.declination)) - 13, ((int) pixelX(myHA)) + 13, ((int) pixelY(rade.declination)) + 13), locationPaint);

        final float TROPIC_LATITUDE = 23.4366f;

        // Altura do pixel em graus (graus por pixel)
        double pixelDegH = 180.0d / height;

        // Latitude de Câncer (Norte)
        float tropicCancerLat = TROPIC_LATITUDE;
        // Y = (height / 2) - (Latitude / (Graus/Pixel))
        float tropicCancerY = (float) (height / 2.0f - (tropicCancerLat / pixelDegH));

        // Latitude de Capricórnio (Sul)
        float tropicCapricornLat = -TROPIC_LATITUDE; // Latitude Sul é negativa
        float tropicCapricornY = (float) (height / 2.0f - (tropicCapricornLat / pixelDegH));


        // 2. Configuração e Desenho das Linhas

        // Se você já tem a sua 'paint' configurada, use-a.
        // Configuração para as linhas dos trópicos: cor e espessura diferentes
        Paint paint = new Paint();
        paint.setStrokeWidth(2.0f); // Linha um pouco mais grossa para destaque
        paint.setColor(0xFFFF7F50); // Cor coral, por exemplo (ARGB Hex)

        // Trópico de Câncer (Norte)
        canvas.drawLine(0.0f, tropicCancerY, (float) width, tropicCancerY, paint);

        // Trópico de Capricórnio (Sul)
        canvas.drawLine(0.0f, tropicCapricornY, (float) width, tropicCapricornY, paint);

        // Opcional: Desenhar o Equador (Lat 0.0) para referência
        float equatorY = height / 2.0f;
        paint.setColor(0xFF00FF00); // Verde
        paint.setStrokeWidth(1.0f);
        canvas.drawLine(0.0f, equatorY, (float) width, equatorY, paint);

        final float ARCTIC_LATITUDE = 66.5634f;

        // 1. Círculo Polar Ártico (Norte)
        float arcticCircleY = (float) (height / 2.0f - (ARCTIC_LATITUDE / pixelDegH));

        // 2. Círculo Polar Antártico (Sul)
        float antarcticCircleLat = -ARCTIC_LATITUDE; // Latitude Sul é negativa
        float antarcticCircleY = (float) (height / 2.0f - (antarcticCircleLat / pixelDegH));

        // Configuração para as linhas dos Círculos Polares
        paint.setStrokeWidth(1.5f); // Um pouco mais fina que os trópicos, talvez
        paint.setColor(0xFF4682B4); // Cor azul-aço, por exemplo (ARGB Hex)

        // Círculo Polar Ártico (Norte)
        canvas.drawLine(0.0f, arcticCircleY, (float) width, arcticCircleY, paint);

        // Círculo Polar Antártico (Sul)
        canvas.drawLine(0.0f, antarcticCircleY, (float) width, antarcticCircleY, paint);

    }

    public static void drawDayNightMap(Canvas canvas, Calendar utcDate, int width, int height, Bitmap sunBitmap, Bitmap moonBitmap, Bitmap locationBitmap, double latitude, double longitude) {
        // 1. Configurações e Posições Astronômicas
        pixelDegW = 360.0d / width;
        pixelDegH = 180.0d / height;
        // O centro W não precisa de ajuste mágico se o mapa for 0-360, mas mantemos a sua lógica
        centerDegW = ((width / 2.0d) * pixelDegW) - 2.0d;
        centerDegH = (height / 2.0d) * pixelDegH;

        EquatorialCoordinate sunPos = Sun.getApparentSunPos(utcDate);
        // GHA (Greenwich Hour Angle) do Sol
        double sunGHA = Coordinate.convertRightAscensionToHourAngle(sunPos.rightAscension, utcDate, 0.0d) * 15.0d;
        double sunDeclinationRad = Math.toRadians(sunPos.declination);
        boolean northSun = sunPos.declination >= 0.0d;

        // Posições da Lua e do Local (mantidas para o desenho final)
        EquatorialCoordinate moonPos = Moon.getApparentMoonPos(utcDate);
        double moonGHA = Coordinate.convertRightAscensionToHourAngle(moonPos.rightAscension, utcDate, 0.0d) * 15.0d;

        // Ângulos zenitais limites (em graus) para as fases:
        // Noite: >= 108.0d
        // Crepúsculo Astronômico: >= 102.0d
        // Crepúsculo Náutico: >= 96.0d
        // Crepúsculo Civil: >= 90.0d

        // 2. Definição das Tintas (Paints)
        Paint nightPaint = new Paint();
        nightPaint.setColor(Color.argb(90, 0, 0, 0));
        nightPaint.setStyle(Paint.Style.FILL);

        Paint astroTwiPaint = new Paint();
        astroTwiPaint.setColor(Color.argb(80, 0, 0, 0));
        astroTwiPaint.setStyle(Paint.Style.FILL);

        Paint nautTwiPaint = new Paint();
        nautTwiPaint.setColor(Color.argb(70, 0, 0, 0));
        nautTwiPaint.setStyle(Paint.Style.FILL);

        Paint civilTwiPaint = new Paint();
        civilTwiPaint.setColor(Color.argb(60, 0, 0, 0));
        civilTwiPaint.setStyle(Paint.Style.FILL);


        // 3. Otimização do Desenho Dia/Noite
        // Itera apenas sobre a largura (colunas), otimizando as chamadas drawRect
        for (int x = 0; x < width; x++) {
            double lambda = pixelLambda(x);
            double lambdaRad = Math.toRadians(lambda);
            double cosSunGHA_minus_Lambda = MathExt.cos(sunGHA - lambda); // Pré-cálculo da Longitude (Lambda)

            int yNightLimit = -1;
            int yAstroLimit = -1;
            int yNautLimit = -1;
            int yCivilLimit = -1;

            if (northSun) {
                // Se o Sol está ao Norte (Declinação >= 0), a noite está no Sul (y alto)
                for (int y = 0; y < height; y++) {
                    double phi = pixelPhi(y); // Latitude do pixel y
                    double phiRad = Math.toRadians(phi);

                    // Fórmula do Ângulo Central (Central Angle) para o Zênite do Sol (Zenith Angle)
                    // cos(Zenith Angle) = sin(phi) * sin(Declination) + cos(phi) * cos(Declination) * cos(Hour Angle)
                    double centralAngleCos = (Math.sin(phiRad) * Math.sin(sunDeclinationRad))
                            + (Math.cos(phiRad) * Math.cos(sunDeclinationRad) * cosSunGHA_minus_Lambda);

                    double centralAngle = Math.toDegrees(Math.acos(centralAngleCos));

                    // A escuridão só cresce (ou permanece a mesma) à medida que 'y' aumenta no hemisfério N (indo para o sul)
                    if (centralAngle >= 90.0d && yCivilLimit == -1) {
                        yCivilLimit = y;
                    }
                    if (centralAngle >= 96.0d && yNautLimit == -1) {
                        yNautLimit = y;
                    }
                    if (centralAngle >= 102.0d && yAstroLimit == -1) {
                        yAstroLimit = y;
                    }
                    if (centralAngle >= 108.0d && yNightLimit == -1) {
                        yNightLimit = y;
                        break; // Noite é a região mais escura, podemos parar a busca
                    }
                }
            } else {
                // Se o Sol está ao Sul (Declinação < 0), a noite está no Norte (y baixo)
                for (int y = height - 1; y >= 0; y--) {
                    double phi = pixelPhi(y); // Latitude do pixel y
                    double phiRad = Math.toRadians(phi);

                    double centralAngleCos = (Math.sin(phiRad) * Math.sin(sunDeclinationRad))
                            + (Math.cos(phiRad) * Math.cos(sunDeclinationRad) * cosSunGHA_minus_Lambda);

                    double centralAngle = Math.toDegrees(Math.acos(centralAngleCos));

                    // A escuridão só cresce à medida que 'y' diminui (indo para o norte)
                    if (centralAngle >= 90.0d && yCivilLimit == -1) {
                        yCivilLimit = y + 1; // +1 para incluir o pixel
                    }
                    if (centralAngle >= 96.0d && yNautLimit == -1) {
                        yNautLimit = y + 1;
                    }
                    if (centralAngle >= 102.0d && yAstroLimit == -1) {
                        yAstroLimit = y + 1;
                    }
                    if (centralAngle >= 108.0d && yNightLimit == -1) {
                        yNightLimit = y + 1;
                        break;
                    }
                }
            }

            // Desenha as regiões de escuridão com **uma única chamada drawRect** por coluna
            // Usa a ordem decrescente de escuridão para que as áreas mais claras (crepúsculo)
            // cubram as áreas mais escuras (noite) nas regiões de sobreposição, se houver
            if (northSun) {
                // Noite e Crepúsculos estão na parte inferior (y alto)
                if (yNightLimit != -1) {
                    canvas.drawRect(x, yNightLimit, x + 1, height, nightPaint);
                }
                if (yAstroLimit != -1) {
                    canvas.drawRect(x, yAstroLimit, x + 1, height, astroTwiPaint);
                }
                if (yNautLimit != -1) {
                    canvas.drawRect(x, yNautLimit, x + 1, height, nautTwiPaint);
                }
                if (yCivilLimit != -1) {
                    canvas.drawRect(x, yCivilLimit, x + 1, height, civilTwiPaint);
                }
            } else {
                // Noite e Crepúsculos estão na parte superior (y baixo)
                if (yNightLimit != -1) {
                    canvas.drawRect(x, 0, x + 1, yNightLimit, nightPaint);
                }
                if (yAstroLimit != -1) {
                    canvas.drawRect(x, 0, x + 1, yAstroLimit, astroTwiPaint);
                }
                if (yNautLimit != -1) {
                    canvas.drawRect(x, 0, x + 1, yNautLimit, nautTwiPaint);
                }
                if (yCivilLimit != -1) {
                    canvas.drawRect(x, 0, x + 1, yCivilLimit, civilTwiPaint);
                }
            }
        }

        // 4. Desenho dos Icones do Sol, Lua e Localização (sem alteração)
        Paint objPaint = new Paint();
        canvas.drawBitmap(sunBitmap, null, new Rect(((int) pixelX(sunGHA)) - 13, ((int) pixelY(sunPos.declination)) - 13, ((int) pixelX(sunGHA)) + 13, ((int) pixelY(sunPos.declination)) + 13), objPaint);
        canvas.drawBitmap(moonBitmap, null, new Rect(((int) pixelX(moonGHA)) - 13, ((int) pixelY(moonPos.declination)) - 13, ((int) pixelX(moonGHA)) + 13, ((int) pixelY(moonPos.declination)) + 13), objPaint);

        HorizonCoordinate horCoord = new HorizonCoordinate();
        horCoord.altitude = 90f;
        horCoord.azimuth = 0f;
        EquatorialCoordinate rade = Coordinate.convertHorToEqu(utcDate, longitude, latitude, horCoord);
        double myHA = Coordinate.convertRightAscensionToHourAngle(rade.rightAscension, utcDate, 0.0d) * 15.0d;
        Paint locationPaint = new Paint();
        canvas.drawBitmap(locationBitmap, null, new Rect(((int) pixelX(myHA)) - 13, ((int) pixelY(rade.declination)) - 13, ((int) pixelX(myHA)) + 13, ((int) pixelY(rade.declination)) + 13), locationPaint);


        // 5. Desenho das Linhas de Referência (Trópicos, Equador, Círculos Polares) (sem alteração)
        final float TROPIC_LATITUDE = 23.4366f;
        double pixelDegH_local = 180.0d / height; // Recálculo local (embora já esteja nas vars estáticas)

        // Coordenadas Y dos Trópicos
        float tropicCancerLat = TROPIC_LATITUDE;
        float tropicCancerY = (float) (height / 2.0f - (tropicCancerLat / pixelDegH_local));
        float tropicCapricornLat = -TROPIC_LATITUDE;
        float tropicCapricornY = (float) (height / 2.0f - (tropicCapricornLat / pixelDegH_local));

        // Coordenada Y do Equador
        float equatorY = height / 2.0f;

        // Coordenadas Y dos Círculos Polares
        final float ARCTIC_LATITUDE = 66.5634f;
        float arcticCircleY = (float) (height / 2.0f - (ARCTIC_LATITUDE / pixelDegH_local));
        float antarcticCircleLat = -ARCTIC_LATITUDE;
        float antarcticCircleY = (float) (height / 2.0f - (antarcticCircleLat / pixelDegH_local));


        Paint linePaint = new Paint();

        // Trópico de Câncer e Capricórnio (Coral)
        linePaint.setStrokeWidth(2.0f);
        linePaint.setColor(0xFFFF7F50);
        canvas.drawLine(0.0f, tropicCancerY, (float) width, tropicCancerY, linePaint);
        canvas.drawLine(0.0f, tropicCapricornY, (float) width, tropicCapricornY, linePaint);

        // Equador (Verde)
        linePaint.setColor(0xFF00FF00);
        linePaint.setStrokeWidth(1.0f);
        canvas.drawLine(0.0f, equatorY, (float) width, equatorY, linePaint);

        // Círculos Polares (Azul-Aço)
        linePaint.setStrokeWidth(1.5f);
        linePaint.setColor(0xFF4682B4);
        canvas.drawLine(0.0f, arcticCircleY, (float) width, arcticCircleY, linePaint);
        canvas.drawLine(0.0f, antarcticCircleY, (float) width, antarcticCircleY, linePaint);
    }

}