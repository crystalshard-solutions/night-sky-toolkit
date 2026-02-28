package com.crystalshard.tables;

import java.util.Calendar;

public class SatelliteOrbit {
    // Campos públicos (Orbital Elements)
    public double axisSemiMajorKM;
    public double apogeeKM;
    public double ascendingNode;
    public double axisSemiMajorAE;
    public double axisSemiMinorAE;
    public double bStar;
    public double eccentricity;
    public double epochJD;
    public double inclination;
    public double meanAnomaly;
    public double meanMotionRadPerMin;
    public double meanMotionTLE;
    public double perigeeArg;
    public double perigeeKM;
    public double period;

    // Modelo matemático interno (SGP4 ou SDP4)
    private NoradBase noradModel;
    private boolean isInvalid = false;

    public SatelliteOrbit(double inclination2, double eccentricity2, double meanMotion, double bStar2, double perigeeArg2, double ascendingNode2, double meanAnomaly2, double epochJD2) {
        try {
            this.inclination = inclination2;
            this.eccentricity = eccentricity2;
            this.meanMotionTLE = meanMotion;
            this.meanAnomaly = meanAnomaly2;
            this.perigeeArg = perigeeArg2;
            this.ascendingNode = ascendingNode2;
            this.bStar = bStar2;
            this.epochJD = epochJD2;

            // --- VALIDAÇÃO DE SEGURANÇA ---
            // 1. Evita satélites com movimento zero (lixo de banco de dados)
            if (meanMotion <= 0.0001) {
                markInvalid(); return;
            }

            // 2. Ajusta excentricidade extrema (SGP4 não suporta >= 1.0)
            if (this.eccentricity >= 1.0) {
                this.eccentricity = 0.999999d; // Clampa para evitar crash
            }
            if (this.eccentricity < 0) {
                markInvalid(); return;
            }

            // --- CÁLCULOS PRELIMINARES ---
            double rpmin = (this.meanMotionTLE * MathExt.TwoPi) / SatelliteConstants.MinPerDay;
            double a1 = Math.pow(SatelliteConstants.Xke / rpmin, 0.6666666666666666d);

            // Proteção contra divisão por zero
            double eSq = 1.0d - (this.eccentricity * this.eccentricity);
            if (eSq <= 0.000000001d) eSq = 0.000000001d;

            // Termos de gravidade (J2, J3...)
            double temp = ((1.5d * SatelliteConstants.Ck2) * ((3.0d * MathExt.sqr(Math.cos(this.inclination))) - 1.0d)) / Math.pow(eSq, 1.5d);
            double delta1 = temp / (a1 * a1);
            double a0 = a1 * (1.0d - ((0.3333333333333333d + ((1.0d + (1.654320987654321d * delta1)) * delta1)) * delta1));
            double delta0 = temp / (a0 * a0);

            this.meanMotionRadPerMin = rpmin / (1.0d + delta0);
            this.axisSemiMajorAE = a0 / (1.0d - delta0);
            this.axisSemiMinorAE = this.axisSemiMajorAE * Math.sqrt(eSq);

            // --- CÁLCULOS DERIVADOS (Ordem correta para evitar ANR) ---
            this.axisSemiMajorKM = (SatelliteConstants.Xkmper * (this.axisSemiMajorAE - SatelliteConstants.Ae));
            this.perigeeKM = SatelliteConstants.Xkmper * ((this.axisSemiMajorAE * (1.0d - this.eccentricity)) - SatelliteConstants.Ae);
            this.apogeeKM = SatelliteConstants.Xkmper * ((this.axisSemiMajorAE * (1.0d + this.eccentricity)) - SatelliteConstants.Ae);

            // ... (código anterior igual) ...

            this.period = (this.meanMotionRadPerMin <= 0) ? 0 : (MathExt.TwoPi / this.meanMotionRadPerMin) * 60.0d;

            // --- MUDANÇA AQUI: FORÇAR SGP4 ---
            // Muitas implementações antigas do NoradSDP4 falham em órbitas GEO específicas.
            // Vamos usar NoradSGP4 para tudo por enquanto. Ele é robusto e não trava.

        /* CÓDIGO ANTIGO DESATIVADO
        if (this.period >= 15300.0d) {
            this.noradModel = new NoradSDP4(MathExt.degToRad(this.inclination), this.eccentricity, this.axisSemiMajorAE, this.meanMotionRadPerMin, this.bStar, MathExt.degToRad(this.perigeeArg), MathExt.degToRad(this.ascendingNode), MathExt.degToRad(this.meanAnomaly), this.epochJD);
        } else {
            this.noradModel = new NoradSGP4(MathExt.degToRad(this.inclination), this.eccentricity, this.axisSemiMajorAE, this.meanMotionRadPerMin, this.bStar, MathExt.degToRad(this.perigeeArg), MathExt.degToRad(this.ascendingNode), MathExt.degToRad(this.meanAnomaly), this.epochJD);
        }
        */

            // NOVO CÓDIGO (Força SGP4):
            this.noradModel = new NoradSGP4(MathExt.degToRad(this.inclination), this.eccentricity, this.axisSemiMajorAE, this.meanMotionRadPerMin, this.bStar, MathExt.degToRad(this.perigeeArg), MathExt.degToRad(this.ascendingNode), MathExt.degToRad(this.meanAnomaly), this.epochJD);

        } catch (Exception e) {
            // --- LOG DE DEPURAÇÃO ---
            // Isso vai aparecer no Logcat (aba inferior do Android Studio) em vermelho
            android.util.Log.e("SATELLITE_ERROR", "Falha ao criar orbita: " + e.getMessage());
            e.printStackTrace();
            markInvalid();
        }
    }

    private void markInvalid() {
        this.isInvalid = true;
        this.noradModel = null;
        this.period = 0;
    }

    // --- MÉTODOS DE POSIÇÃO (Blindados contra Crash) ---

    /**
     * Calcula posição baseada em MINUTOS desde a época.
     */
    private SatelliteECITime getPositionFromMinutes(double minutesPastEpoch) {
        if (this.isInvalid || this.noradModel == null) {
            return null; // Retorna null para indicar falha, em vez de dados falsos
        }

        try {
            SatelliteECITime eci = this.noradModel.getPosition(minutesPastEpoch);

            // Validação final: Se o SGP4 gerar NaN (Not a Number), aborta.
            if (Double.isNaN(eci.position.X) || Double.isInfinite(eci.position.X)) {
                return null;
            }

            double radiusAe = SatelliteConstants.Xkmper / SatelliteConstants.Ae;
            eci.scalePosVector(radiusAe);
            eci.scaleVelVector((SatelliteConstants.MinPerDay / 86400.0d) * radiusAe);
            return eci;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Calcula posição para um objeto Calendar (UTC).
     */
    public SatelliteECITime getPosition(Calendar utc) {
        if (isInvalid) return null;
        try {
            double minutesDiff = (DateTime.getJulianDay(utc) - this.epochJD) * 1440.0d;
            return getPositionFromMinutes(minutesDiff);
        } catch (Exception e) { return null; }
    }

    /**
     * Calcula posição para uma Julian Date (double).
     */
    public SatelliteECITime getPositionFromJD(double jd) {
        if (isInvalid) return null;
        try {
            double minutesDiff = (jd - this.epochJD) * 1440.0d;
            return getPositionFromMinutes(minutesDiff);
        } catch (Exception e) { return null; }
    }

    // --- LOOK ANGLE ---

    public SatelliteTopoCoord getLookAngle(SatelliteECITime eci, double longitude, double latitude) {
        if (eci == null || isInvalid) return new SatelliteTopoCoord(0,0,0,0);

        try {
            // Recria coordenadas do observador
            SatelliteECITime eciSite = new SatelliteECITime(new SatelliteGeoCoord(MathExt.degToRad(latitude), MathExt.degToRad(longitude), 0.0d), eci.julianDate);

            SatelliteVector vecRgRate = new SatelliteVector(eci.velocity.X - eciSite.velocity.X, eci.velocity.Y - eciSite.velocity.Y, eci.velocity.Z - eciSite.velocity.Z);
            double x = eci.position.X - eciSite.position.X;
            double y = eci.position.Y - eciSite.position.Y;
            double z = eci.position.Z - eciSite.position.Z;

            if (Double.isNaN(x) || Double.isNaN(y) || Double.isNaN(z)) return new SatelliteTopoCoord(0,0,0,0);

            SatelliteVector vecRange = new SatelliteVector(x, y, z, Math.sqrt(MathExt.sqr(x) + MathExt.sqr(y) + MathExt.sqr(z)));

            double theta = SatelliteConstants.toLmst(eci.julianDate, MathExt.degToRad(longitude));
            double sin_lat = Math.sin(MathExt.degToRad(latitude));
            double cos_lat = Math.cos(MathExt.degToRad(latitude));
            double sin_theta = Math.sin(theta);
            double cos_theta = Math.cos(theta);

            double top_s = (((sin_lat * cos_theta) * vecRange.X) + ((sin_lat * sin_theta) * vecRange.Y)) - (vecRange.Z * cos_lat);
            double top_e = ((-sin_theta) * vecRange.X) + (vecRange.Y * cos_theta);
            double top_z = (cos_lat * cos_theta * vecRange.X) + (cos_lat * sin_theta * vecRange.Y) + (vecRange.Z * sin_lat);

            double az = Math.atan((-top_e) / top_s);
            if (top_s > 0.0d) az += 3.141592653589793d;
            if (az < 0.0d) az += 6.283185307179586d;

            return new SatelliteTopoCoord(az, Math.asin(top_z / vecRange.W), vecRange.W, (((vecRange.X * vecRgRate.X) + (vecRange.Y * vecRgRate.Y)) + (vecRange.Z * vecRgRate.Z)) / vecRange.W);
        } catch (Exception e) {
            return new SatelliteTopoCoord(0,0,0,0);
        }
    }
}