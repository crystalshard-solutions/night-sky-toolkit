package com.crystalshard.tables;

public class NoradSDP4 extends NoradBase {
    double dp_atime;
    double dp_d2201;
    double dp_d2211;
    double dp_d3210;
    double dp_d3222;
    double dp_d4410;
    double dp_d4422;
    double dp_d5220;
    double dp_d5232;
    double dp_d5421;
    double dp_d5433;
    double dp_del1;
    double dp_del2;
    double dp_del3;
    double dp_e3;
    double dp_ee2;
    double dp_omegaq;
    double dp_se2;
    double dp_se3;
    double dp_sgh2;
    double dp_sgh3;
    double dp_sgh4;
    double dp_sh2;
    double dp_sh3;
    double dp_si2;
    double dp_si3;
    double dp_sl2;
    double dp_sl3;
    double dp_sl4;
    double dp_sse;
    double dp_ssg;
    double dp_ssh;
    double dp_ssi;
    double dp_ssl;
    double dp_step2;
    double dp_stepn;
    double dp_stepp;
    double dp_thgr;
    double dp_xfact;
    double dp_xgh2;
    double dp_xgh3;
    double dp_xgh4;
    double dp_xh2;
    double dp_xh3;
    double dp_xi2;
    double dp_xi3;
    double dp_xl2;
    double dp_xl3;
    double dp_xl4;
    double dp_xlamo;
    double dp_xli;
    double dp_xni;
    double dp_xqncl;
    double dp_zmol;
    double dp_zmos;
    boolean gp_reso;
    boolean gp_sync;
    double m_ascendingNode;
    double m_bStar;
    double m_eccentricity;
    double m_inclination;
    double m_meanAnomaly;
    double m_meanMotion;
    double m_perigeeArg;
    double thdt = 0.0043752691d;
    double zel = 0.0549d;
    double zes = 0.01675d;
    double znl = 1.5835218E-4d;
    double zns = 1.19459E-5d;

    public NoradSDP4(double inclination, double eccentricity, double semiMajorAxis, double meanMotion, double bStar, double perigeeArg, double ascendingNode, double meanAnomaly, double epochJD) {
        super(inclination, eccentricity, semiMajorAxis, meanMotion, bStar, perigeeArg, epochJD);
        double g211;
        double g310;
        double g322;
        double g410;
        double g422;
        double g520;
        double g533;
        double g521;
        double g532;
        this.m_inclination = inclination;
        this.m_eccentricity = eccentricity;
        this.m_meanMotion = meanMotion;
        this.m_meanAnomaly = meanAnomaly;
        this.m_perigeeArg = perigeeArg;
        this.m_ascendingNode = ascendingNode;
        this.m_bStar = bStar;
        double sinarg = Math.sin(perigeeArg);
        double cosarg = Math.cos(perigeeArg);
        this.dp_thgr = SatelliteConstants.toGmst(epochJD);
        double eq = eccentricity;
        double aqnv = 1.0d / semiMajorAxis;
        this.dp_xqncl = inclination;
        double xmao = meanAnomaly;
        double xpidot = this.m_omgdot + this.m_xnodot;
        double sinq = Math.sin(ascendingNode);
        double cosq = Math.cos(ascendingNode);
        this.dp_omegaq = perigeeArg;
        double day = epochJD - SatelliteConstants.EPOCH_JAN0_12H_1900;
        double dpi_xnodce = 4.523602d - (9.2422029E-4d * day);
        double dpi_stem = Math.sin(dpi_xnodce);
        double dpi_ctem = Math.cos(dpi_xnodce);
        double dpi_zcosil = 0.91375164d - (0.03568096d * dpi_ctem);
        double dpi_zsinil = Math.sqrt(1.0d - (dpi_zcosil * dpi_zcosil));
        double dpi_zsinhl = (0.089683511d * dpi_stem) / dpi_zsinil;
        double dpi_zcoshl = Math.sqrt(1.0d - (dpi_zsinhl * dpi_zsinhl));
        double dpi_gam = 5.8351514d + (0.001944368d * day);
        this.dp_zmol = SatelliteConstants.Fmod2p((4.7199672d + (0.2299715d * day)) - dpi_gam);
        double dpi_zx = (SatelliteConstants.acTan((0.39785416d * dpi_stem) / dpi_zsinil, (dpi_zcoshl * dpi_ctem) + ((0.91744867d * dpi_zsinhl) * dpi_stem)) + dpi_gam) - dpi_xnodce;
        double dpi_zcosgl = Math.cos(dpi_zx);
        double dpi_zsingl = Math.sin(dpi_zx);
        this.dp_zmos = 6.2565837d + (0.017201977d * day);
        this.dp_zmos = SatelliteConstants.Fmod2p(this.dp_zmos);
        double zcosg = 0.1945905d;
        double zsing = -0.98088458d;
        double zcosi = 0.91744867d;
        double zsini = 0.39785416d;
        double zcosh = cosq;
        double zsinh = sinq;
        double cc = 2.9864797E-6d;
        double zn = this.zns;
        double ze = this.zes;
        double xnoi = 1.0d / meanMotion;
        double se = 0.0d;
        double si = 0.0d;
        double sl = 0.0d;
        double sgh = 0.0d;
        double sh = 0.0d;
        double eosq = MathExt.sqr(eccentricity);
        for (int pass = 1; pass <= 2; pass++) {
            double a1 = (zcosg * zcosh) + (zsing * zcosi * zsinh);
            double a3 = ((-zsing) * zcosh) + (zcosg * zcosi * zsinh);
            double a7 = ((-zcosg) * zsinh) + (zsing * zcosi * zcosh);
            double a8 = zsing * zsini;
            double a9 = (zsing * zsinh) + (zcosg * zcosi * zcosh);
            double a10 = zcosg * zsini;
            double a2 = (this.m_cosio * a7) + (this.m_sinio * a8);
            double a4 = (this.m_cosio * a9) + (this.m_sinio * a10);
            double a5 = ((-this.m_sinio) * a7) + (this.m_cosio * a8);
            double a6 = ((-this.m_sinio) * a9) + (this.m_cosio * a10);
            double x1 = (a1 * cosarg) + (a2 * sinarg);
            double x2 = (a3 * cosarg) + (a4 * sinarg);
            double x3 = ((-a1) * sinarg) + (a2 * cosarg);
            double x4 = ((-a3) * sinarg) + (a4 * cosarg);
            double x5 = a5 * sinarg;
            double x6 = a6 * sinarg;
            double x7 = a5 * cosarg;
            double x8 = a6 * cosarg;
            double z31 = ((12.0d * x1) * x1) - ((3.0d * x3) * x3);
            double z32 = ((24.0d * x1) * x2) - ((6.0d * x3) * x4);
            double z33 = ((12.0d * x2) * x2) - ((3.0d * x4) * x4);
            double z1 = (3.0d * ((a1 * a1) + (a2 * a2))) + (z31 * eosq);
            double z2 = (6.0d * ((a1 * a3) + (a2 * a4))) + (z32 * eosq);
            double z3 = (3.0d * ((a3 * a3) + (a4 * a4))) + (z33 * eosq);
            double z11 = (-6.0d * a1 * a5) + ((((-24.0d * x1) * x7) - ((6.0d * x3) * x5)) * eosq);
            double z12 = (-6.0d * ((a1 * a6) + (a3 * a5))) + (((-24.0d * ((x2 * x7) + (x1 * x8))) - (6.0d * ((x3 * x6) + (x4 * x5)))) * eosq);
            double z13 = (-6.0d * a3 * a6) + ((((-24.0d * x2) * x8) - ((6.0d * x4) * x6)) * eosq);
            double z21 = (6.0d * a2 * a5) + ((((24.0d * x1) * x5) - ((6.0d * x3) * x7)) * eosq);
            double z22 = (6.0d * ((a4 * a5) + (a2 * a6))) + (((24.0d * ((x2 * x5) + (x1 * x6))) - (6.0d * ((x4 * x7) + (x3 * x8)))) * eosq);
            double z23 = (6.0d * a4 * a6) + ((((24.0d * x2) * x6) - ((6.0d * x4) * x8)) * eosq);
            double z14 = z1 + z1 + (this.m_betao2 * z31);
            double z24 = z2 + z2 + (this.m_betao2 * z32);
            double z34 = z3 + z3 + (this.m_betao2 * z33);
            double s3 = cc * xnoi;
            double s2 = (-0.5d * s3) / this.m_betao;
            double s4 = s3 * this.m_betao;
            double s1 = -15.0d * eq * s4;
            double s6 = (x2 * x3) + (x1 * x4);
            double s7 = (x2 * x4) - (x1 * x3);
            se = s1 * zn * ((x1 * x3) + (x2 * x4));
            si = s2 * zn * (z11 + z13);
            sl = (-zn) * s3 * (((z14 + z34) - 14.0d) - (6.0d * eosq));
            sgh = s4 * zn * ((z31 + z33) - 6.0d);
            if (inclination < 0.052359877d) {
                sh = 0.0d;
            } else {
                sh = (-zn) * s2 * (z21 + z23);
            }
            this.dp_ee2 = 2.0d * s1 * s6;
            this.dp_e3 = 2.0d * s1 * s7;
            this.dp_xi2 = 2.0d * s2 * z12;
            this.dp_xi3 = 2.0d * s2 * (z13 - z11);
            this.dp_xl2 = -2.0d * s3 * z24;
            this.dp_xl3 = -2.0d * s3 * (z34 - z14);
            this.dp_xl4 = -2.0d * s3 * (-21.0d - (9.0d * eosq)) * ze;
            this.dp_xgh2 = 2.0d * s4 * z32;
            this.dp_xgh3 = 2.0d * s4 * (z33 - z31);
            this.dp_xgh4 = -18.0d * s4 * ze;
            this.dp_xh2 = -2.0d * s2 * z22;
            this.dp_xh3 = -2.0d * s2 * (z23 - z21);
            if (pass == 1) {
                this.dp_sse = se;
                this.dp_ssi = si;
                this.dp_ssl = sl;
                this.dp_ssh = sh / this.m_sinio;
                this.dp_ssg = sgh - (this.m_cosio * this.dp_ssh);
                this.dp_se2 = this.dp_ee2;
                this.dp_si2 = this.dp_xi2;
                this.dp_sl2 = this.dp_xl2;
                this.dp_sgh2 = this.dp_xgh2;
                this.dp_sh2 = this.dp_xh2;
                this.dp_se3 = this.dp_e3;
                this.dp_si3 = this.dp_xi3;
                this.dp_sl3 = this.dp_xl3;
                this.dp_sgh3 = this.dp_xgh3;
                this.dp_sh3 = this.dp_xh3;
                this.dp_sl4 = this.dp_xl4;
                this.dp_sgh4 = this.dp_xgh4;
                zcosg = dpi_zcosgl;
                zsing = dpi_zsingl;
                zcosi = dpi_zcosil;
                zsini = dpi_zsinil;
                zcosh = (dpi_zcoshl * cosq) + (dpi_zsinhl * sinq);
                zsinh = (sinq * dpi_zcoshl) - (cosq * dpi_zsinhl);
                zn = this.znl;
                cc = 4.7968065E-7d;
                ze = this.zel;
            }
        }
        this.dp_sse += se;
        this.dp_ssi += si;
        this.dp_ssl += sl;
        this.dp_ssg = (this.dp_ssg + sgh) - ((this.m_cosio / this.m_sinio) * sh);
        this.dp_ssh += sh / this.m_sinio;
        this.gp_reso = false;
        this.gp_sync = false;
        double bfact = 0.0d;
        if (meanMotion > 0.0034906585d && meanMotion < 0.0052359877d) {
            this.gp_reso = true;
            this.gp_sync = true;
            double f220 = 0.75d * (1.0d + this.m_cosio) * (1.0d + this.m_cosio);
            double f311 = (((0.9375d * this.m_sinio) * this.m_sinio) * (1.0d + (3.0d * this.m_cosio))) - (0.75d * (1.0d + this.m_cosio));
            double f330 = 1.0d + this.m_cosio;
            this.dp_del1 = 3.0d * this.m_xnodp * this.m_xnodp * aqnv * aqnv;
            this.dp_del2 = 2.0d * this.dp_del1 * f220 * (1.0d + ((-2.5d + (0.8125d * eosq)) * eosq)) * 1.7891679E-6d;
            this.dp_del3 = 3.0d * this.dp_del1 * f330 * 1.875d * f330 * f330 * (1.0d + ((-6.0d + (6.60937d * eosq)) * eosq)) * 2.2123015E-7d * aqnv;
            this.dp_del1 = this.dp_del1 * f311 * (1.0d + (2.0d * eosq)) * 2.1460748E-6d * aqnv;
            this.dp_xlamo = ((xmao + ascendingNode) + perigeeArg) - this.dp_thgr;
            bfact = this.dp_ssl + ((this.m_xmdot + xpidot) - this.thdt) + this.dp_ssg + this.dp_ssh;
        } else if (meanMotion >= 0.00826d && meanMotion <= 0.00924d && eq >= 0.5d) {
            this.gp_reso = true;
            double eoc = eq * eosq;
            double g201 = -0.306d - ((eq - 0.64d) * 0.44d);
            if (eq <= 0.65d) {
                g211 = (3.616d - (13.247d * eq)) + (16.29d * eosq);
                g310 = ((-19.302d + (117.39d * eq)) - (228.419d * eosq)) + (156.591d * eoc);
                g322 = ((-18.9068d + (109.7927d * eq)) - (214.6334d * eosq)) + (146.5816d * eoc);
                g410 = ((-41.122d + (242.694d * eq)) - (471.094d * eosq)) + (313.953d * eoc);
                g422 = ((-146.407d + (841.88d * eq)) - (1629.014d * eosq)) + (1083.435d * eoc);
                g520 = ((-532.114d + (3017.977d * eq)) - (5740.0d * eosq)) + (3708.276d * eoc);
            } else {
                g211 = ((-72.099d + (331.819d * eq)) - (508.738d * eosq)) + (266.724d * eoc);
                g310 = ((-346.844d + (1582.851d * eq)) - (2415.925d * eosq)) + (1246.113d * eoc);
                g322 = ((-342.585d + (1554.908d * eq)) - (2366.899d * eosq)) + (1215.972d * eoc);
                g410 = ((-1052.797d + (4758.686d * eq)) - (7193.992d * eosq)) + (3651.957d * eoc);
                g422 = ((-3581.69d + (16178.11d * eq)) - (24462.77d * eosq)) + (12422.52d * eoc);
                if (eq <= 0.715d) {
                    g520 = (1464.74d - (4664.75d * eq)) + (3763.64d * eosq);
                } else {
                    g520 = ((-5149.66d + (29936.92d * eq)) - (54087.36d * eosq)) + (31324.56d * eoc);
                }
            }
            if (eq < 0.7d) {
                g533 = ((-919.2277d + (4988.61d * eq)) - (9064.77d * eosq)) + (5542.21d * eoc);
                g521 = ((-822.71072d + (4568.6173d * eq)) - (8491.4146d * eosq)) + (5337.524d * eoc);
                g532 = ((-853.666d + (4690.25d * eq)) - (8624.77d * eosq)) + (5341.4d * eoc);
            } else {
                g533 = ((-37995.78d + (161616.52d * eq)) - (229838.2d * eosq)) + (109377.94d * eoc);
                g521 = ((-51752.104d + (218913.95d * eq)) - (309468.16d * eosq)) + (146349.42d * eoc);
                g532 = ((-40023.88d + (170470.89d * eq)) - (242699.48d * eosq)) + (115605.82d * eoc);
            }
            double sini2 = this.m_sinio * this.m_sinio;
            double cosi2 = this.m_cosio * this.m_cosio;
            double f2202 = 0.75d * (1.0d + (2.0d * this.m_cosio) + cosi2);
            double f321 = 1.875d * this.m_sinio * ((1.0d - (2.0d * this.m_cosio)) - (3.0d * cosi2));
            double f322 = -1.875d * this.m_sinio * ((1.0d + (2.0d * this.m_cosio)) - (3.0d * cosi2));
            double f522 = 9.84375d * this.m_sinio * ((((1.0d - (2.0d * this.m_cosio)) - (5.0d * cosi2)) * sini2) + (0.33333333d * (-2.0d + (4.0d * this.m_cosio) + (6.0d * cosi2))));
            double f523 = this.m_sinio * ((4.92187512d * sini2 * ((-2.0d - (4.0d * this.m_cosio)) + (10.0d * cosi2))) + (6.56250012d * ((1.0d + (2.0d * this.m_cosio)) - (3.0d * cosi2))));
            double f542 = 29.53125d * this.m_sinio * ((2.0d - (8.0d * this.m_cosio)) + ((-12.0d + (8.0d * this.m_cosio) + (10.0d * cosi2)) * cosi2));
            double f543 = 29.53125d * this.m_sinio * ((-2.0d - (8.0d * this.m_cosio)) + (((12.0d + (8.0d * this.m_cosio)) - (10.0d * cosi2)) * cosi2));
            double temp1 = 3.0d * this.m_xnodp * this.m_xnodp * aqnv * aqnv;
            double temp = temp1 * 1.7891679E-6d;
            this.dp_d2201 = temp * f2202 * g201;
            this.dp_d2211 = temp * 1.5d * sini2 * g211;
            double temp12 = temp1 * aqnv;
            double temp2 = temp12 * 3.7393792E-7d;
            this.dp_d3210 = temp2 * f321 * g310;
            this.dp_d3222 = temp2 * f322 * g322;
            double temp13 = temp12 * aqnv;
            double temp3 = 2.0d * temp13 * 7.3636953E-9d;
            this.dp_d4410 = temp3 * 35.0d * sini2 * f2202 * g410;
            this.dp_d4422 = temp3 * 39.375d * sini2 * sini2 * g422;
            double temp14 = temp13 * aqnv;
            double temp4 = temp14 * 1.1428639E-7d;
            this.dp_d5220 = temp4 * f522 * g520;
            this.dp_d5232 = temp4 * f523 * g532;
            double temp5 = 2.0d * temp14 * 2.1765803E-9d;
            this.dp_d5421 = temp5 * f542 * g521;
            this.dp_d5433 = temp5 * f543 * g533;
            this.dp_xlamo = (((xmao + ascendingNode) + ascendingNode) - this.dp_thgr) - this.dp_thgr;
            bfact = this.dp_ssl + ((((this.m_xmdot + this.m_xnodot) + this.m_xnodot) - this.thdt) - this.thdt) + this.dp_ssh + this.dp_ssh;
        }
        if (this.gp_reso || this.gp_sync) {
            this.dp_xfact = bfact - this.m_xnodp;
            this.dp_xli = this.dp_xlamo;
            this.dp_xni = this.m_xnodp;
            this.dp_stepp = 720.0d;
            this.dp_stepn = -720.0d;
            this.dp_step2 = 259200.0d;
        }
    }

    private boolean DeepCalcDotTerms(double[] pxndot, double[] pxnddt, double[] pxldot) {
        if (this.gp_sync) {
            pxndot[0] = (this.dp_del1 * Math.sin(this.dp_xli - 0.13130908d)) + (this.dp_del2 * Math.sin(2.0d * (this.dp_xli - 2.8843198d))) + (this.dp_del3 * Math.sin(3.0d * (this.dp_xli - 0.37448087d)));
            pxnddt[0] = (this.dp_del1 * Math.cos(this.dp_xli - 0.13130908d)) + (2.0d * this.dp_del2 * Math.cos(2.0d * (this.dp_xli - 2.8843198d))) + (3.0d * this.dp_del3 * Math.cos(3.0d * (this.dp_xli - 0.37448087d)));
        } else {
            double xomi = this.dp_omegaq + (this.m_omgdot * this.dp_atime);
            double x2omi = xomi + xomi;
            double x2li = this.dp_xli + this.dp_xli;
            pxndot[0] = (this.dp_d2201 * Math.sin((this.dp_xli + x2omi) - 5.7686396d)) + (this.dp_d2211 * Math.sin(this.dp_xli - 5.7686396d)) + (this.dp_d3210 * Math.sin((this.dp_xli + xomi) - 0.95240898d)) + (this.dp_d3222 * Math.sin(((-xomi) + this.dp_xli) - 0.95240898d)) + (this.dp_d4410 * Math.sin((x2omi + x2li) - 1.8014998d)) + (this.dp_d4422 * Math.sin(x2li - 1.8014998d)) + (this.dp_d5220 * Math.sin((this.dp_xli + xomi) - 1.050833d)) + (this.dp_d5232 * Math.sin(((-xomi) + this.dp_xli) - 1.050833d)) + (this.dp_d5421 * Math.sin((xomi + x2li) - 4.4108898d)) + (this.dp_d5433 * Math.sin(((-xomi) + x2li) - 4.4108898d));
            pxnddt[0] = (this.dp_d2201 * Math.cos((this.dp_xli + x2omi) - 5.7686396d)) + (this.dp_d2211 * Math.cos(this.dp_xli - 5.7686396d)) + (this.dp_d3210 * Math.cos((this.dp_xli + xomi) - 0.95240898d)) + (this.dp_d3222 * Math.cos(((-xomi) + this.dp_xli) - 0.95240898d)) + (this.dp_d5220 * Math.cos((this.dp_xli + xomi) - 1.050833d)) + (this.dp_d5232 * Math.cos(((-xomi) + this.dp_xli) - 1.050833d)) + (2.0d * ((this.dp_d4410 * Math.cos((x2omi + x2li) - 1.8014998d)) + (this.dp_d4422 * Math.cos(x2li - 1.8014998d)) + (this.dp_d5421 * Math.cos((xomi + x2li) - 4.4108898d)) + (this.dp_d5433 * Math.cos(((-xomi) + x2li) - 4.4108898d))));
        }
        pxldot[0] = this.dp_xni + this.dp_xfact;
        pxnddt[0] = pxnddt[0] * pxldot[0];
        return true;
    }

    private void DeepCalcIntegrator(double[] pxndot, double[] pxnddt, double[] pxldot, double delta) {
        DeepCalcDotTerms(pxndot, pxnddt, pxldot);
        this.dp_xli = this.dp_xli + (pxldot[0] * delta) + (pxndot[0] * this.dp_step2);
        this.dp_xni = this.dp_xni + (pxndot[0] * delta) + (pxnddt[0] * this.dp_step2);
        this.dp_atime += delta;
    }

    private boolean DeepSecular(double[] xmdf, double[] omgadf, double[] xnode, double[] emm, double[] xincc, double[] xnn, double tsince) {
        double delt;
        xmdf[0] = xmdf[0] + (this.dp_ssl * tsince);
        omgadf[0] = omgadf[0] + (this.dp_ssg * tsince);
        xnode[0] = xnode[0] + (this.dp_ssh * tsince);
        emm[0] = this.m_eccentricity + (this.dp_sse * tsince);
        xincc[0] = this.m_inclination + (this.dp_ssi * tsince);
        if (xincc[0] < 0.0d) {
            xincc[0] = -xincc[0];
            xnode[0] = xnode[0] + 3.141592653589793d;
            omgadf[0] = omgadf[0] - 3.141592653589793d;
        }
        double[] xnddt = {0.0d};
        double[] xndot = {0.0d};
        double[] xldot = {0.0d};
        double delt2 = 0.0d;
        boolean fDone = false;
        if (!this.gp_reso) {
            return true;
        }
        while (!fDone) {
            if (this.dp_atime == 0.0d || ((tsince >= 0.0d && this.dp_atime < 0.0d) || (tsince < 0.0d && this.dp_atime >= 0.0d))) {
                if (tsince < 0.0d) {
                    delt = this.dp_stepn;
                } else {
                    delt = this.dp_stepp;
                }
                this.dp_atime = 0.0d;
                this.dp_xni = this.m_xnodp;
                this.dp_xli = this.dp_xlamo;
                fDone = true;
            } else if (Math.abs(tsince) < Math.abs(this.dp_atime)) {
                delt2 = this.dp_stepp;
                if (tsince >= 0.0d) {
                    delt2 = this.dp_stepn;
                }
                DeepCalcIntegrator(xndot, xnddt, xldot, delt2);
            } else {
                double delt3 = this.dp_stepn;
                if (tsince > 0.0d) {
                    delt3 = this.dp_stepp;
                }
                fDone = true;
            }
        }
        while (Math.abs(tsince - this.dp_atime) >= this.dp_stepp) {
            DeepCalcIntegrator(xndot, xnddt, xldot, delt2);
        }
        double ft = tsince - this.dp_atime;
        DeepCalcDotTerms(xndot, xnddt, xldot);
        xnn[0] = this.dp_xni + (xndot[0] * ft) + (xnddt[0] * ft * ft * 0.5d);
        double xl = this.dp_xli + (xldot[0] * ft) + (xndot[0] * ft * ft * 0.5d);
        double temp = (-xnode[0]) + this.dp_thgr + (this.thdt * tsince);
        xmdf[0] = (xl - omgadf[0]) + temp;
        if (this.gp_sync) {
            return true;
        }
        xmdf[0] = xl + temp + temp;
        return true;
    }

    private boolean DeepPeriodics(double[] e, double[] xincc, double[] omgadf, double[] xnode, double[] xmam, double tsince) {
        double sinis = Math.sin(xincc[0]);
        double cosis = Math.cos(xincc[0]);
        double zm = this.dp_zmos + (this.zns * tsince);
        double zf = zm + (2.0d * this.zes * Math.sin(zm));
        double sinzf = Math.sin(zf);
        double f2 = ((0.5d * sinzf) * sinzf) - 0.25d;
        double f3 = -0.5d * sinzf * Math.cos(zf);
        double ses = (this.dp_se2 * f2) + (this.dp_se3 * f3);
        double sis = (this.dp_si2 * f2) + (this.dp_si3 * f3);
        double sls = (this.dp_sl2 * f2) + (this.dp_sl3 * f3) + (this.dp_sl4 * sinzf);
        double sghs = (this.dp_sgh2 * f2) + (this.dp_sgh3 * f3) + (this.dp_sgh4 * sinzf);
        double shs = (this.dp_sh2 * f2) + (this.dp_sh3 * f3);
        double zm2 = this.dp_zmol + (this.znl * tsince);
        double zf2 = zm2 + (2.0d * this.zel * Math.sin(zm2));
        double sinzf2 = Math.sin(zf2);
        double f22 = ((0.5d * sinzf2) * sinzf2) - 0.25d;
        double f32 = -0.5d * sinzf2 * Math.cos(zf2);
        double sel = (this.dp_ee2 * f22) + (this.dp_e3 * f32);
        double sil = (this.dp_xi2 * f22) + (this.dp_xi3 * f32);
        double sll = (this.dp_xl2 * f22) + (this.dp_xl3 * f32) + (this.dp_xl4 * sinzf2);
        double pinc = sis + sil;
        double pl = sls + sll;
        double pgh = sghs + (this.dp_xgh2 * f22) + (this.dp_xgh3 * f32) + (this.dp_xgh4 * sinzf2);
        double ph = shs + (this.dp_xh2 * f22) + (this.dp_xh3 * f32);
        xincc[0] = xincc[0] + pinc;
        e[0] = e[0] + ses + sel;
        if (this.dp_xqncl >= 0.2d) {
            double ph2 = ph / this.m_sinio;
            omgadf[0] = omgadf[0] + (pgh - (this.m_cosio * ph2));
            xnode[0] = xnode[0] + ph2;
            xmam[0] = xmam[0] + pl;
            return true;
        }
        double sinok = Math.sin(xnode[0]);
        double cosok = Math.cos(xnode[0]);
        xnode[0] = SatelliteConstants.acTan((sinis * sinok) + (ph * cosok) + (pinc * cosis * sinok), (sinis * cosok) + ((-ph) * sinok) + (pinc * cosis * cosok));
        xmam[0] = xmam[0] + pl;
        omgadf[0] = ((((xmam[0] + omgadf[0]) + (xnode[0] * cosis)) + ((pl + pgh) - ((xnode[0] * pinc) * sinis))) - xmam[0]) - (Math.cos(xincc[0]) * xnode[0]);
        return true;
    }

    public SatelliteECITime getPosition(double tsince) throws Exception {
        double[] xmdf = {this.m_meanAnomaly + (this.m_xmdot * tsince)};
        double[] omgadf = {this.m_perigeeArg + (this.m_omgdot * tsince)};
        double tsq = tsince * tsince;
        double[] xnode = {new double[]{this.m_ascendingNode + (this.m_xnodot * tsince)}[0] + (this.m_xnodcf * tsq)};
        double tempa = 1.0d - (this.m_c1 * tsince);
        double tempe = this.m_bStar * this.m_c4 * tsince;
        double templ = this.m_t2cof * tsq;
        double[] xn = {this.m_xnodp};
        double[] em = {0.0d};
        double[] xinc = {0.0d};
        DeepSecular(xmdf, omgadf, xnode, em, xinc, xn, tsince);
        double a = Math.pow(SatelliteConstants.Xke / xn[0], 0.6666666666666666d) * MathExt.sqr(tempa);
        double[] e = {em[0] - tempe};
        double[] xmam = {xmdf[0] + (this.m_xnodp * templ)};
        DeepPeriodics(e, xinc, omgadf, xnode, xmam, tsince);
        double xl = xmam[0] + omgadf[0] + xnode[0];
        xn[0] = SatelliteConstants.Xke / Math.pow(a, 1.5d);
        return finalPosition(xinc[0], omgadf[0], e[0], a, xl, xnode[0], xn[0], tsince);
    }
}
