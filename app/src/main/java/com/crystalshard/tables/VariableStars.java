package com.crystalshard.tables;

import com.crystalshard.utils.Utility;

public class VariableStars {
    public static String getVariableType(String type) {
        if (type.equals("ZZO")) {
            return "ZZ Ceti";
        }
        if (type.equals("AM")) {
            return "AM Hercules";
        }
        if (type.equals("R")) {
            return "R";
        }
        if (type.equals("BE")) {
            return "BE";
        }
        if (type.equals("EP")) {
            return "EP";
        }
        if (type.equals("SRS")) {
            return "Semiregular pulsating red giant";
        }
        if (type.equals("GDOR")) {
            return "Gamma Doradus";
        }
        if (type.equals("RPHS")) {
            return "Rapidly pulsating hot star";
        }
        if (type.equals("LPB")) {
            return "Long period pulsating B star";
        }
        if (type.equals("BLBOO")) {
            return "Anomalous Cepheids";
        }
        if (type.equals("FU")) {
            return "FU Orionis";
        }
        if (type.equals("GCAS")) {
            return "Gamma Cas";
        }
        if (type.equals("I")) {
            return "Irregular";
        }
        if (type.equals("IA")) {
            return "O-A irregular";
        }
        if (type.equals("IB")) {
            return "F-G irregular";
        }
        if (type.equals("IN")) {
            return "Orion variable";
        }
        if (type.equals("INA")) {
            return "B-A Orion variable";
        }
        if (type.equals("INB")) {
            return "F-M Orion variable";
        }
        if (type.equals("INT") || type.equals("IT")) {
            return "T Tauri";
        }
        if (type.equals("IN(YY)")) {
            return "Orion variable with infall";
        }
        if (type.equals("IS")) {
            return "Rapid irregular";
        }
        if (type.equals("ISA")) {
            return "B-A rapid irregular";
        }
        if (type.equals("ISB")) {
            return "F-M rapid irrgular";
        }
        if (type.equals("RCB")) {
            return "R Coronae Borealis";
        }
        if (type.equals("RS")) {
            return "RS Canum Venaticorum";
        }
        if (type.equals("SDOR")) {
            return "S Doradus";
        }
        if (type.equals("UV")) {
            return "UV Ceti";
        }
        if (type.equals("UVN")) {
            return "Flaring Orion variable";
        }
        if (type.equals("WR")) {
            return "Wolf-Rayet";
        }
        if (type.equals("ACYG")) {
            return "Alpha Cygni";
        }
        if (type.equals("BCEP")) {
            return "Beta Cephei";
        }
        if (type.equals("BCEPS")) {
            return "Short period Beta Cephei";
        }
        if (type.equals("CEP")) {
            return "Cepheid";
        }
        if (type.equals("CEP(B)")) {
            return "Multiple mode Cepheid";
        }
        if (type.equals("CW")) {
            return "W Virginis";
        }
        if (type.equals("CWA")) {
            return "W Virginis period longer 8 days";
        }
        if (type.equals("CWB")) {
            return " W Virginis period shorter 8 days";
        }
        if (type.equals("DCEP") || type.equals("DCEPS")) {
            return "Delta Cepheid";
        }
        if (type.equals("DSCT")) {
            return "Delta Scuti";
        }
        if (type.equals("DSCTC")) {
            return "Low amplitude Delta Scuti";
        }
        if (type.equals("L")) {
            return "SLow irregular";
        }
        if (type.equals("LB")) {
            return "Slow irregular of late spectral type";
        }
        if (type.equals("LC")) {
            return "Slow irregular of supergiants";
        }
        if (type.equals("M")) {
            return "Mira Ceti";
        }
        if (type.equals("PVTEL")) {
            return "PV Telescopii";
        }
        if (type.equals("RR") || type.equals("RR(B)")) {
            return "RR Lyrae";
        }
        if (type.equals("RV") || type.equals("RVA") || type.equals("RVB")) {
            return "RV Tauri";
        }
        if (type.equals("SR") || type.equals("SRA") || type.equals("SRB") || type.equals("SRC") || type.equals("SRD")) {
            return "Semiregular variable";
        }
        if (type.equals("SXPHE")) {
            return "Pulsating dwarf";
        }
        if (type.equals("ZZ")) {
            return "ZZ Ceti";
        }
        if (type.equals("ZZA")) {
            return "DA spectral type ZZ Ceti";
        }
        if (type.equals("ZZB")) {
            return "DB spectral type ZZ Ceti";
        }
        if (type.equals("ACV")) {
            return "Alpha2 Canum Venaticorum";
        }
        if (type.equals("ACVO")) {
            return "Rapidly oscillating Alpha2 Canum Venaticorum";
        }
        if (type.equals("BY")) {
            return "BY Draconis";
        }
        if (type.equals("ELL")) {
            return "Rotating ellipsoidal";
        }
        if (type.equals("FKCOM")) {
            return "FK Comae Berenices";
        }
        if (type.equals("PSR")) {
            return "Optically variable pulsar";
        }
        if (type.equals("SXARI")) {
            return "SX Arietis";
        }
        if (type.equals("N")) {
            return "Nova";
        }
        if (type.equals("NA")) {
            return "Fast nova";
        }
        if (type.equals("NB")) {
            return "Slow nova";
        }
        if (type.equals("NC")) {
            return "Nova";
        }
        if (type.equals("NL")) {
            return "Novalike variable";
        }
        if (type.equals("NR")) {
            return "Recurrent nova";
        }
        if (type.equals("SN")) {
            return "Supernova";
        }
        if (type.equals("SNI")) {
            return "Type I supernova";
        }
        if (type.equals("SNII")) {
            return "Type II supernova";
        }
        if (type.equals("UG")) {
            return "U Geminorum";
        }
        if (type.equals("UGSS")) {
            return "SS Cygni";
        }
        if (type.equals("UGSU")) {
            return "SU Ursae Majoris";
        }
        if (type.equals("UGZ")) {
            return "Z Camelopardalis";
        }
        if (type.equals("ZAND")) {
            return "Z Andromedae";
        }
        if (type.equals("E")) {
            return "Eclipsing binary";
        }
        if (type.equals("EA")) {
            return "Algol";
        }
        if (type.equals("EB")) {
            return "Beta Lyrae";
        }
        if (type.equals("EW")) {
            return "W Ursae Majoris";
        }
        if (type.equals("GS")) {
            return "One or both giant or supergiant";
        }
        if (type.equals("PN")) {
            return "UU Sagittae";
        }
        if (type.equals("RS")) {
            return "RS Canum Venaticorum";
        }
        if (type.equals("WD")) {
            return "White dwarf component";
        }
        if (type.equals("WR")) {
            return "Wolf-Rayet component";
        }
        if (type.equals("AR")) {
            return "AR Lacertae";
        }
        if (type.equals("D")) {
            return "Detached system";
        }
        if (type.equals("DM")) {
            return "Detached main-sequence system";
        }
        if (type.equals("DS")) {
            return "Detached subgiant system";
        }
        if (type.equals("DW")) {
            return "Detached system";
        }
        if (type.equals("K")) {
            return "Contact system";
        }
        if (type.equals("KE")) {
            return "Early spectral type contact system";
        }
        if (type.equals("KW")) {
            return "W Ursa Majoris constact system";
        }
        if (type.equals("SD")) {
            return "Semidetached system";
        }
        if (type.equals("X")) {
            return "X-ray close binary system";
        }
        if (type.equals("XB")) {
            return "X-ray burster";
        }
        if (type.equals("XF")) {
            return "Fluctuating X-ray system";
        }
        if (type.equals("XI")) {
            return "X-ray irregular";
        }
        if (type.equals("XJ")) {
            return "X-ray system with jets";
        }
        if (type.equals("XND") || type.equals("XNG")) {
            return "Novalike X-ray system";
        }
        if (type.equals("XP") || type.equals("XP")) {
            return "X-ray pulsar system";
        }
        if (type.equals("XPRM")) {
            return "X-ray pulsar system with late-type dwarf";
        }
        if (type.equals("XPR")) {
            return "X-ray pulsar system";
        }
        if (type.equals("XM")) {
            return "X-ray pulsar system with late-type dwarf";
        }
        if (type.equals("BLLAC")) {
            return "Extragalactic BL Lacertae-type object";
        }
        if (type.equals("CST")) {
            return "Nonvariable star";
        }
        if (type.equals("GAL") || type.equals("QSO")) {
            return "Quasistellar extragalactic object";
        }
        return "Unknown";
    }

    public static String getVariableClass(String type) {
        if (Utility.stringContains(type, new String[]{"FU", "GCAS", "I", "IA", "IB", "IN", "INA", "INB", "INT", "IT", "IN(YY)", "IS", "ISA", "ISB", "RCB", "RS", "SDOR", "UV", "UVN", "WR"})) {
            return "Eruptive";
        }
        if (Utility.stringContains(type, new String[]{"ACYG", "BCEP", "BCEPS", "CEP", "CEP(B)", "CW", "CWA", "CWB", "DCEP", "DCEPS", "DSCT", "DSCTC", "GDOR", "L", "LB", "LC", "M", "PVTEL", "RPHS", "RR", "RR(B)", "RRAB", "RRC", "RV", "RVA", "RVB", "SR", "SRA", "SRB", "SRC", "SRD", "SXPHE", "ZZ", "ZZA", "ZZB"})) {
            return "Pulsating";
        }
        if (Utility.stringContains(type, new String[]{"ACV", "ACVO", "BY", "ELL", "FKCOM", "PSR", "SXARI"})) {
            return "Rotating";
        }
        if (Utility.stringContains(type, new String[]{"N", "NA", "NB", "NC", "NL", "NR", "SN", "SNI", "SNII", "UG", "UGSS", "UGSU", "UGZ", "ZAND"})) {
            return "Cataclysmic variables";
        }
        if (Utility.stringContains(type, new String[]{"E", "EA", "EB", "EW", "GS", "PN", "RS", "WD", "WR", "AR", "D", "DM", "DS", "DW", "K", "KE", "KW", "SD"})) {
            return "Eclipsing binary systems";
        }
        if (Utility.stringContains(type, new String[]{"X", "XB", "XF", "XI", "XJ", "XND", "XNG", "XP", "XPR", "XPRM", "XM"})) {
            return "Intense variable X-Ray source";
        }
        if (type.length() > 0) {
            return "Other";
        }
        return "Unknown";
    }
}
