package com.crystalshard.tables;

public abstract class NoradBase {
    protected double m_aodp;
    protected double m_aycof;
    protected double m_betao = Math.sqrt(this.m_betao2);
    protected double m_betao2 = (1.0d - this.m_eosq);
    protected double m_c1;
    protected double m_c3;
    protected double m_c4;
    protected double m_coef;
    protected double m_coef1;
    protected double m_cosio = Math.cos(this.m_satInc);
    protected double m_eeta;
    protected double m_eosq = (this.m_satEcc * this.m_satEcc);
    protected double m_eta;
    protected double m_etasq;
    protected double m_jd;
    protected double m_omgdot;
    protected double m_perigee;
    protected double m_qoms24;
    protected double m_s4;
    protected double m_satEcc;
    protected double m_satInc;
    protected double m_sinio;
    protected double m_t2cof;
    protected double m_theta2 = (this.m_cosio * this.m_cosio);
    protected double m_tsi;
    protected double m_x1mth2;
    protected double m_x3thm1 = ((3.0d * this.m_theta2) - 1.0d);
    protected double m_x7thm1;
    protected double m_xlcof;
    protected double m_xmdot;
    protected double m_xnodcf;
    protected double m_xnodot;
    protected double m_xnodp;

    public abstract SatelliteECITime getPosition(double d) throws Exception;

    public NoradBase(double inclination, double eccentricity, double semiMajorAxis, double meanMotion, double bStar, double perigeeArg, double jd) {
        this.m_satInc = inclination;
        this.m_satEcc = eccentricity;
        this.m_jd = jd;
        this.m_aodp = semiMajorAxis;
        this.m_xnodp = meanMotion;
        this.m_perigee = SatelliteConstants.Xkmper * ((this.m_aodp * (1.0d - this.m_satEcc)) - SatelliteConstants.Ae);
        this.m_s4 = SatelliteConstants.S;
        this.m_qoms24 = SatelliteConstants.Qoms2t;
        if (this.m_perigee < 156.0d) {
            this.m_s4 = this.m_perigee - 78.0d;
            if (this.m_perigee <= 98.0d) {
                this.m_s4 = 20.0d;
            }
            this.m_qoms24 = Math.pow(((120.0d - this.m_s4) * SatelliteConstants.Ae) / SatelliteConstants.Xkmper, 4.0d);
            this.m_s4 = (this.m_s4 / SatelliteConstants.Xkmper) + SatelliteConstants.Ae;
        }
        double pinvsq = 1.0d / (((this.m_aodp * this.m_aodp) * this.m_betao2) * this.m_betao2);
        this.m_tsi = 1.0d / (this.m_aodp - this.m_s4);
        this.m_eta = this.m_aodp * this.m_satEcc * this.m_tsi;
        this.m_etasq = this.m_eta * this.m_eta;
        this.m_eeta = this.m_satEcc * this.m_eta;
        double psisq = Math.abs(1.0d - this.m_etasq);
        this.m_coef = this.m_qoms24 * Math.pow(this.m_tsi, 4.0d);
        this.m_coef1 = this.m_coef / Math.pow(psisq, 3.5d);
        this.m_c1 = bStar * this.m_coef1 * this.m_xnodp * ((this.m_aodp * (1.0d + (1.5d * this.m_etasq) + (this.m_eeta * (4.0d + this.m_etasq)))) + ((((0.75d * SatelliteConstants.Ck2) * this.m_tsi) / psisq) * this.m_x3thm1 * (8.0d + (3.0d * this.m_etasq * (8.0d + this.m_etasq)))));
        this.m_sinio = Math.sin(this.m_satInc);
        double a3ovk2 = ((-SatelliteConstants.Xj3) / SatelliteConstants.Ck2) * Math.pow(SatelliteConstants.Ae, 3.0d);
        this.m_c3 = (((((this.m_coef * this.m_tsi) * a3ovk2) * this.m_xnodp) * SatelliteConstants.Ae) * this.m_sinio) / this.m_satEcc;
        this.m_x1mth2 = 1.0d - this.m_theta2;
        this.m_c4 = 2.0d * this.m_xnodp * this.m_coef1 * this.m_aodp * this.m_betao2 * (((this.m_eta * (2.0d + (0.5d * this.m_etasq))) + (this.m_satEcc * (0.5d + (2.0d * this.m_etasq)))) - ((((2.0d * SatelliteConstants.Ck2) * this.m_tsi) / (this.m_aodp * psisq)) * (((-3.0d * this.m_x3thm1) * ((1.0d - (2.0d * this.m_eeta)) + (this.m_etasq * (1.5d - (0.5d * this.m_eeta))))) + (((0.75d * this.m_x1mth2) * ((2.0d * this.m_etasq) - (this.m_eeta * (1.0d + this.m_etasq)))) * Math.cos(2.0d * perigeeArg)))));
        double theta4 = this.m_theta2 * this.m_theta2;
        double temp1 = 3.0d * SatelliteConstants.Ck2 * pinvsq * this.m_xnodp;
        double temp2 = SatelliteConstants.Ck2 * temp1 * pinvsq;
        double temp3 = 1.25d * SatelliteConstants.Ck4 * pinvsq * pinvsq * this.m_xnodp;
        this.m_xmdot = this.m_xnodp + (0.5d * temp1 * this.m_betao * this.m_x3thm1) + (0.0625d * temp2 * this.m_betao * ((13.0d - (78.0d * this.m_theta2)) + (137.0d * theta4)));
        this.m_omgdot = (-0.5d * temp1 * (1.0d - (5.0d * this.m_theta2))) + (0.0625d * temp2 * ((7.0d - (114.0d * this.m_theta2)) + (395.0d * theta4))) + (((3.0d - (36.0d * this.m_theta2)) + (49.0d * theta4)) * temp3);
        double xhdot1 = (-temp1) * this.m_cosio;
        this.m_xnodot = (((0.5d * temp2 * (4.0d - (19.0d * this.m_theta2))) + (2.0d * temp3 * (3.0d - (7.0d * this.m_theta2)))) * this.m_cosio) + xhdot1;
        this.m_xnodcf = 3.5d * this.m_betao2 * xhdot1 * this.m_c1;
        this.m_t2cof = 1.5d * this.m_c1;
        this.m_xlcof = (((0.125d * a3ovk2) * this.m_sinio) * (3.0d + (5.0d * this.m_cosio))) / (1.0d + this.m_cosio);
        this.m_aycof = 0.25d * a3ovk2 * this.m_sinio;
        this.m_x7thm1 = (7.0d * this.m_theta2) - 1.0d;
    }

    /* access modifiers changed from: protected */
    public SatelliteECITime finalPosition(double incl, double omega, double e, double a, double xl, double xnode, double xn, double tsince) throws Exception {
        if (e * e > 1.0d) {
            throw new Exception("Error in satellite data");
        }
        double beta = Math.sqrt(1.0d - (e * e));
        double axn = e * Math.cos(omega);
        double temp = 1.0d / ((a * beta) * beta);
        double xll = this.m_xlcof * temp * axn;
        double ayn = (Math.sin(omega) * e) + (temp * this.m_aycof);
        double capu = SatelliteConstants.Fmod2p((xl + xll) - xnode);
        double temp2 = capu;
        double temp3 = 0.0d;
        double temp4 = 0.0d;
        double temp5 = 0.0d;
        double temp6 = 0.0d;
        double sinepw = 0.0d;
        double cosepw = 0.0d;
        boolean fDone = false;
        for (int i = 1; i <= 10 && !fDone; i++) {
            sinepw = Math.sin(temp2);
            cosepw = Math.cos(temp2);
            temp3 = axn * sinepw;
            temp4 = ayn * cosepw;
            temp5 = axn * cosepw;
            temp6 = ayn * sinepw;
            double epw = ((((capu - temp4) + temp3) - temp2) / ((1.0d - temp5) - temp6)) + temp2;
            if (Math.abs(epw - temp2) <= 1.0E-6d) {
                fDone = true;
            } else {
                temp2 = epw;
            }
        }
        double esine = temp3 - temp4;
        double temp7 = 1.0d - ((axn * axn) + (ayn * ayn));
        double pl = a * temp7;
        double r = a * (1.0d - (temp5 + temp6));
        double temp1 = 1.0d / r;
        double rdot = SatelliteConstants.Xke * Math.sqrt(a) * esine * temp1;
        double rfdot = SatelliteConstants.Xke * Math.sqrt(pl) * temp1;
        double temp22 = a * temp1;
        double betal = Math.sqrt(temp7);
        double temp32 = 1.0d / (1.0d + betal);
        double cosu = temp22 * ((cosepw - axn) + (ayn * esine * temp32));
        double sinu = temp22 * ((sinepw - ayn) - ((axn * esine) * temp32));
        double u = SatelliteConstants.acTan(sinu, cosu);
        double sin2u = 2.0d * sinu * cosu;
        double cos2u = ((2.0d * cosu) * cosu) - 1.0d;
        double temp8 = 1.0d / pl;
        double temp12 = SatelliteConstants.Ck2 * temp8;
        double temp23 = temp12 * temp8;
        double rk = ((1.0d - (((1.5d * temp23) * betal) * this.m_x3thm1)) * r) + (0.5d * temp12 * this.m_x1mth2 * cos2u);
        double uk = u - (((0.25d * temp23) * this.m_x7thm1) * sin2u);
        double xnodek = xnode + (1.5d * temp23 * this.m_cosio * sin2u);
        double xinck = incl + (1.5d * temp23 * this.m_cosio * this.m_sinio * cos2u);
        double rdotk = rdot - (((xn * temp12) * this.m_x1mth2) * sin2u);
        double rfdotk = rfdot + (xn * temp12 * ((this.m_x1mth2 * cos2u) + (1.5d * this.m_x3thm1)));
        double sinuk = Math.sin(uk);
        double cosuk = Math.cos(uk);
        double sinik = Math.sin(xinck);
        double cosik = Math.cos(xinck);
        double sinnok = Math.sin(xnodek);
        double cosnok = Math.cos(xnodek);
        double xmx = (-sinnok) * cosik;
        double xmy = cosnok * cosik;
        double ux = (xmx * sinuk) + (cosnok * cosuk);
        double uy = (xmy * sinuk) + (sinnok * cosuk);
        double uz = sinik * sinuk;
        double vx = (xmx * cosuk) - (cosnok * sinuk);
        double vy = (xmy * cosuk) - (sinnok * sinuk);
        double vz = sinik * cosuk;
        SatelliteVector vecPos = new SatelliteVector(rk * ux, rk * uy, rk * uz);
        double jd = this.m_jd + (tsince / 3600.0d);
        if (vecPos.magnitude() * (SatelliteConstants.Xkmper / SatelliteConstants.Ae) >= SatelliteConstants.Xkmper) {
            return new SatelliteECITime(vecPos, new SatelliteVector((rdotk * ux) + (rfdotk * vx), (rdotk * uy) + (rfdotk * vy), (rdotk * uz) + (rfdotk * vz)), jd);
        }
        throw new Exception("Orbit has decayed");
    }
}
