package com.crystalshard.tables;

public class NoradSGP4 extends NoradBase {
    double m_ascendingNode;
    double m_bStar;
    private double m_c5 = ((((2.0d * this.m_coef1) * this.m_aodp) * this.m_betao2) * ((1.0d + (2.75d * (this.m_etasq + this.m_eeta))) + (this.m_eeta * this.m_etasq)));
    private double m_delmo = Math.pow(1.0d + (this.m_eta * Math.cos(this.m_meanAnomaly)), 3.0d);
    double m_eccentricity;
    double m_inclination;
    double m_meanAnomaly;
    double m_meanMotion;
    private double m_omgcof = ((this.m_bStar * this.m_c3) * Math.cos(this.m_perigeeArg));
    double m_perigeeArg;
    private double m_sinmo = Math.sin(this.m_meanAnomaly);
    private double m_xmcof = ((((-0.6666666666666666d * this.m_coef) * this.m_bStar) * SatelliteConstants.Ae) / this.m_eeta);

    public NoradSGP4(double inclination, double eccentricity, double semiMajorAxis, double meanMotion, double bStar, double perigeeArg, double ascendingNode, double meanAnomaly, double epochJD) {
        super(inclination, eccentricity, semiMajorAxis, meanMotion, bStar, perigeeArg, epochJD);
        this.m_inclination = inclination;
        this.m_eccentricity = eccentricity;
        this.m_meanMotion = meanMotion;
        this.m_meanAnomaly = meanAnomaly;
        this.m_perigeeArg = perigeeArg;
        this.m_ascendingNode = ascendingNode;
        this.m_bStar = bStar;
    }

    public SatelliteECITime getPosition(double tsince) throws Exception {
        boolean isimp = false;
        if ((this.m_aodp * (1.0d - this.m_satEcc)) / SatelliteConstants.Ae < (220.0d / SatelliteConstants.Xkmper) + SatelliteConstants.Ae) {
            isimp = true;
        }
        double d2 = 0.0d;
        double d3 = 0.0d;
        double d4 = 0.0d;
        double t3cof = 0.0d;
        double t4cof = 0.0d;
        double t5cof = 0.0d;
        if (!isimp) {
            double c1sq = this.m_c1 * this.m_c1;
            d2 = 4.0d * this.m_aodp * this.m_tsi * c1sq;
            double temp = ((this.m_tsi * d2) * this.m_c1) / 3.0d;
            d3 = ((17.0d * this.m_aodp) + this.m_s4) * temp;
            d4 = 0.5d * temp * this.m_aodp * this.m_tsi * ((221.0d * this.m_aodp) + (31.0d * this.m_s4)) * this.m_c1;
            t3cof = d2 + (2.0d * c1sq);
            t4cof = 0.25d * ((3.0d * d3) + (this.m_c1 * ((12.0d * d2) + (10.0d * c1sq))));
            t5cof = 0.2d * ((3.0d * d4) + (12.0d * this.m_c1 * d3) + (6.0d * d2 * d2) + (15.0d * c1sq * ((2.0d * d2) + c1sq)));
        }
        double xmdf = this.m_meanAnomaly + (this.m_xmdot * tsince);
        double omgadf = this.m_perigeeArg + (this.m_omgdot * tsince);
        double omega = omgadf;
        double xmp = xmdf;
        double tsq = tsince * tsince;
        double xnode = this.m_ascendingNode + (this.m_xnodot * tsince) + (this.m_xnodcf * tsq);
        double tempa = 1.0d - (this.m_c1 * tsince);
        double tempe = this.m_bStar * this.m_c4 * tsince;
        double templ = this.m_t2cof * tsq;
        if (!isimp) {
            double temp2 = (this.m_omgcof * tsince) + (this.m_xmcof * (Math.pow(1.0d + (this.m_eta * Math.cos(xmdf)), 3.0d) - this.m_delmo));
            xmp = xmdf + temp2;
            omega = omgadf - temp2;
            double tcube = tsq * tsince;
            double tfour = tsince * tcube;
            tempa = ((tempa - (d2 * tsq)) - (d3 * tcube)) - (d4 * tfour);
            tempe += this.m_bStar * this.m_c5 * (Math.sin(xmp) - this.m_sinmo);
            templ = (t3cof * tcube) + templ + (((tsince * t5cof) + t4cof) * tfour);
        }
        double a = this.m_aodp * MathExt.sqr(tempa);
        return finalPosition(this.m_satInc, omgadf, this.m_satEcc - tempe, a, xmp + omega + xnode + (this.m_xnodp * templ), xnode, SatelliteConstants.Xke / Math.pow(a, 1.5d), tsince);
    }
}
