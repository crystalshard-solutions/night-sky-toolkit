package com.crystalshard.nightskytoolkit.database;

import static java.util.Map.entry;
import java.util.Map;

public class SatellitesTable {

    // ** CONFIGURAÇÃO DA TABELA ÚNICA **
    public static final String TABLE_NAME = "satellites";

    // ** COLUNAS (Sincronizadas com o Banco de Dados) **
    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_NAME = "name"; // Correção: De OBJECT_NAME para name
    public static final String COLUMN_NORADID = "norad_id"; // Correção: De NORAD_CAT_ID para norad_id
    public static final String COLUMN_INTERNATIONALIDENTIFIER = "international_identifier";
    public static final String COLUMN_CLASSIFICATION_TYPE = "classification_type";

    // Dados orbitais (TLE)
    public static final String COLUMN_CLASS = "class";
    public static final String COLUMN_CLASSIFICATION = "classification";
    public static final String COLUMN_ASCENDINGNODE = "ascendingNode";
    public static final String COLUMN_BSTAR = "bstar";
    public static final String COLUMN_ECCENTRICITY = "eccentricity";
    public static final String COLUMN_EPOCHJD = "epochJD";
    public static final String COLUMN_EPOCHREVNUMBER = "epochRevNumber";
    public static final String COLUMN_FIRSTDERIVATIVEMEANMOTION = "firstDerivativeMeanMotion";
    public static final String COLUMN_SECONDDERIVATIVEMEANMOTION = "secondDerivativeMeanMotion";
    public static final String COLUMN_INCLINATION = "inclination";
    public static final String COLUMN_MEANANOMALY = "meanAnomaly";
    public static final String COLUMN_MEANMOTION = "meanMotion";
    public static final String COLUMN_PERIGEELONGITUDE = "perigeeLongitude";

    // Colunas legadas para manter compatibilidade de compilação
    public static final String COLUMN_EPOCH = "epoch";
    public static final String COLUMN_EPHEMERIS_TYPE = "ephemeris_type";
    public static final String COLUMN_ELEMENT_SET_NO = "element_set_no";
    public static final String COLUMN_TYPE = "type";

    // ** CATEGORIAS (Antigos nomes de tabelas, agora usados como filtros) **
    public static final String CATEGORY_ARGOS = "ARGOS";
    public static final String CATEGORY_GOES = "GOES";
    public static final String CATEGORY_NOAA = "NOAA";
    public static final String CATEGORY_TDRSS = "TDRSS";
    public static final String CATEGORY_AMATEUR = "amateur";
    public static final String CATEGORY_BEIDOU = "beidou";
    public static final String CATEGORY_CUBESAT = "cubesat";
    public static final String CATEGORY_DISASTER_MONITORING = "disaster_monitoring";
    public static final String CATEGORY_EARTH_RESOURCES = "earth_resources";
    public static final String CATEGORY_EDUCATION = "education";
    public static final String CATEGORY_ENGINEERING = "engineering";
    public static final String CATEGORY_EUTELSAT = "eutelsat";
    public static final String CATEGORY_GALILEO = "galileo";
    public static final String CATEGORY_GEO_PROTECTED = "geo_protected";
    public static final String CATEGORY_GEO_PROTECTED_PLUS = "geo_protected_plus";
    public static final String CATEGORY_GEODETIC = "geodetic";
    public static final String CATEGORY_GEOSYNCHRONOUS = "geosynchronous";
    public static final String CATEGORY_GLO_OPS = "glo_ops";
    public static final String CATEGORY_GLOBALSTAR = "globalstar";
    public static final String CATEGORY_GNSS = "gnss";
    public static final String CATEGORY_GPS_OPS = "gps_ops";
    public static final String CATEGORY_HULIANWANG_DIGUI = "hulianwang_digui";
    public static final String CATEGORY_INTELSAT = "intelsat";
    public static final String CATEGORY_IRIDIUM_NEXT = "iridium_next";
    public static final String CATEGORY_KUIPER = "kuiper";
    public static final String CATEGORY_MILITARY = "military";
    public static final String CATEGORY_MUSSON = "musson";
    public static final String CATEGORY_NNSS = "nnss";
    public static final String CATEGORY_ONEWEB = "oneweb";
    public static final String CATEGORY_ORBCOMM = "orbcomm";
    public static final String CATEGORY_OTHER = "other";
    public static final String CATEGORY_OTHER_COMM = "other_comm";
    public static final String CATEGORY_PLANET = "planet";
    public static final String CATEGORY_QIANFAN = "qianfan";
    public static final String CATEGORY_RADAR = "radar";
    public static final String CATEGORY_SARSAT = "sarsat";
    public static final String CATEGORY_SATNOGS = "satnogs";
    public static final String CATEGORY_SBAS = "sbas";
    public static final String CATEGORY_SCIENCE = "science";
    public static final String CATEGORY_SES = "ses";
    public static final String CATEGORY_SPIRE = "spire";
    public static final String CATEGORY_STARLINK = "starlink";
    public static final String CATEGORY_STATIONS = "stations";
    public static final String CATEGORY_TELESAT = "telesat";
    public static final String CATEGORY_WEATHER = "weather";
    public static final String CATEGORY_X_COMM = "x_comm";

    // Mapeamento: Nome Exibido -> Valor salvo na coluna 'classification_type'
    public static final Map<String, String> tablesMap = Map.ofEntries(
            entry("Space Stations", CATEGORY_STATIONS),
            entry("Weather", CATEGORY_WEATHER),
            entry("NOAA", CATEGORY_NOAA),
            entry("GOES", CATEGORY_GOES),
            entry("Earth Resources", CATEGORY_EARTH_RESOURCES),
            entry("Search & Rescue (SARSAT)", CATEGORY_SARSAT),
            entry("Disaster Monitoring", CATEGORY_DISASTER_MONITORING),
            entry("Tracking and Data Relay Satellite System (TDRSS)", CATEGORY_TDRSS),
            entry("ARGOS Data Collection System", CATEGORY_ARGOS),
            entry("Planet", CATEGORY_PLANET),
            entry("Spire", CATEGORY_SPIRE),
            entry("Active Geosynchronous", CATEGORY_GEOSYNCHRONOUS),
            entry("GEO Protected Zone", CATEGORY_GEO_PROTECTED),
            entry("GEO Protected Zone Plus", CATEGORY_GEO_PROTECTED_PLUS),
            entry("Intelsat", CATEGORY_INTELSAT),
            entry("SES", CATEGORY_SES),
            entry("Eutelsat", CATEGORY_EUTELSAT),
            entry("Telesat", CATEGORY_TELESAT),
            entry("Iridium NEXT", CATEGORY_IRIDIUM_NEXT),
            entry("Starlink", CATEGORY_STARLINK),
            entry("OneWeb", CATEGORY_ONEWEB),
            entry("Hulianwang Digui", CATEGORY_HULIANWANG_DIGUI),
            entry("Kuiper", CATEGORY_KUIPER),
            entry("Qianfan", CATEGORY_QIANFAN),
            entry("Orbcomm", CATEGORY_ORBCOMM),
            entry("Globalstar", CATEGORY_GLOBALSTAR),
            entry("Amateur Radio", CATEGORY_AMATEUR),
            entry("SatNOGS", CATEGORY_SATNOGS),
            entry("Experimental Comm", CATEGORY_X_COMM),
            entry("Other Comm", CATEGORY_OTHER_COMM),
            entry("GNSS", CATEGORY_GNSS),
            entry("GPS Operational", CATEGORY_GPS_OPS),
            entry("GLONASS Operational", CATEGORY_GLO_OPS),
            entry("Galileo", CATEGORY_GALILEO),
            entry("Beidou", CATEGORY_BEIDOU),
            entry("Satellite-Based Augmentation System (WAAS/EGNOS/MSAS)", CATEGORY_SBAS),
            entry("Navy Navigation Satellite System (NNSS)", CATEGORY_NNSS),
            entry("Russian LEO Navigation", CATEGORY_MUSSON),
            entry("Space & Earth Science", CATEGORY_SCIENCE),
            entry("Geodetic", CATEGORY_GEODETIC),
            entry("Engineering", CATEGORY_ENGINEERING),
            entry("Education", CATEGORY_EDUCATION),
            entry("Miscellaneous Military", CATEGORY_MILITARY),
            entry("Radar Calibration", CATEGORY_RADAR),
            entry("CubeSats", CATEGORY_CUBESAT),
            entry("Other Satellites", CATEGORY_OTHER)
    );

    public static final Map<String, String> typesMap = Map.ofEntries(
            entry("Space Stations", "Special-Interest Satellites"),
            entry("Weather", "Weather & Earth Resources Satellites"),
            entry("NOAA", "Weather & Earth Resources Satellites"),
            entry("GOES", "Weather & Earth Resources Satellites"),
            entry("Earth Resources", "Weather & Earth Resources Satellites"),
            entry("Search & Rescue (SARSAT)", "Weather & Earth Resources Satellites"),
            entry("Disaster Monitoring", "Weather & Earth Resources Satellites"),
            entry("Tracking and Data Relay Satellite System (TDRSS)", "Weather & Earth Resources Satellites"),
            entry("ARGOS Data Collection System", "Weather & Earth Resources Satellites"),
            entry("Planet", "Weather & Earth Resources Satellites"),
            entry("Spire", "Weather & Earth Resources Satellites"),
            entry("Active Geosynchronous", "Communications Satellites"),
            entry("GEO Protected Zone", "Communications Satellites"),
            entry("GEO Protected Zone Plus", "Communications Satellites"),
            entry("Intelsat", "Communications Satellites"),
            entry("SES", "Communications Satellites"),
            entry("Eutelsat", "Communications Satellites"),
            entry("Telesat", "Communications Satellites"),
            entry("Iridium NEXT", "Communications Satellites"),
            entry("Starlink", "Communications Satellites"),
            entry("OneWeb", "Communications Satellites"),
            entry("Hulianwang Digui", "Communications Satellites"),
            entry("Kuiper", "Communications Satellites"),
            entry("Qianfan", "Communications Satellites"),
            entry("Orbcomm", "Communications Satellites"),
            entry("Globalstar", "Communications Satellites"),
            entry("Amateur Radio", "Communications Satellites"),
            entry("SatNOGS", "Communications Satellites"),
            entry("Experimental Comm", "Communications Satellites"),
            entry("Other Comm", "Communications Satellites"),
            entry("GNSS", "Navigation Satellites"),
            entry("GPS Operational", "Navigation Satellites"),
            entry("GLONASS Operational", "Navigation Satellites"),
            entry("Galileo", "Navigation Satellites"),
            entry("Beidou", "Navigation Satellites"),
            entry("Satellite-Based Augmentation System (WAAS/EGNOS/MSAS)", "Navigation Satellites"),
            entry("Navy Navigation Satellite System (NNSS)", "Navigation Satellites"),
            entry("Russian LEO Navigation", "Navigation Satellites"),
            entry("Space & Earth Science", "Scientific Satellites"),
            entry("Geodetic", "Scientific Satellites"),
            entry("Engineering", "Scientific Satellites"),
            entry("Education", "Scientific Satellites"),
            entry("Miscellaneous Military", "Miscellaneous Satellites"),
            entry("Radar Calibration", "Miscellaneous Satellites"),
            entry("CubeSats", "Miscellaneous Satellites"),
            entry("Other Satellites", "Miscellaneous Satellites")
    );

    public static final Map<String, String> linksMap = Map.ofEntries(
            entry("Space Stations", "https://celestrak.org/NORAD/elements/gp.php?GROUP=stations&FORMAT=tle"),
            entry("Weather", "https://celestrak.org/NORAD/elements/gp.php?GROUP=weather&FORMAT=tle"),
            entry("NOAA", "https://celestrak.org/NORAD/elements/gp.php?GROUP=noaa&FORMAT=tle"),
            entry("GOES", "https://celestrak.org/NORAD/elements/gp.php?GROUP=goes&FORMAT=tle"),
            entry("Earth Resources", "https://celestrak.org/NORAD/elements/gp.php?GROUP=resource&FORMAT=tle"),
            entry("Search & Rescue (SARSAT)", "https://celestrak.org/NORAD/elements/gp.php?GROUP=sarsat&FORMAT=tle"),
            entry("Disaster Monitoring","https://celestrak.org/NORAD/elements/gp.php?GROUP=dmc&FORMAT=tle"),
            entry("Tracking and Data Relay Satellite System (TDRSS)", "https://celestrak.org/NORAD/elements/gp.php?GROUP=tdrss&FORMAT=tle"),
            entry("ARGOS Data Collection System", "https://celestrak.org/NORAD/elements/gp.php?GROUP=argos&FORMAT=tle"),
            entry("Planet", "https://celestrak.org/NORAD/elements/gp.php?GROUP=planet&FORMAT=tle"),
            entry("Spire", "https://celestrak.org/NORAD/elements/gp.php?GROUP=spire&FORMAT=tle"),
            entry("Active Geosynchronous", "https://celestrak.org/NORAD/elements/gp.php?GROUP=geo&FORMAT=tle"),
            entry("GEO Protected Zone", "https://celestrak.org/NORAD/elements/gp.php?SPECIAL=gpz&FORMAT=tle"),
            entry("GEO Protected Zone Plus", "https://celestrak.org/NORAD/elements/gp.php?SPECIAL=gpz-plus&FORMAT=tle"),
            entry("Intelsat", "https://celestrak.org/NORAD/elements/gp.php?GROUP=intelsat&FORMAT=tle"),
            entry("SES", "https://celestrak.org/NORAD/elements/gp.php?GROUP=ses&FORMAT=tle"),
            entry("Eutelsat", "https://celestrak.org/NORAD/elements/gp.php?GROUP=eutelsat&FORMAT=tle"),
            entry("Telesat", "https://celestrak.org/NORAD/elements/gp.php?GROUP=telesat&FORMAT=tle"),
            entry("Iridium NEXT", "https://celestrak.org/NORAD/elements/gp.php?GROUP=iridium-NEXT&FORMAT=tle"),
            entry("Starlink", "https://celestrak.org/NORAD/elements/gp.php?GROUP=starlink&FORMAT=tle"),
            entry("OneWeb", "https://celestrak.org/NORAD/elements/gp.php?GROUP=oneweb&FORMAT=tle"),
            entry("Hulianwang Digui", "https://celestrak.org/NORAD/elements/gp.php?GROUP=hulianwang&FORMAT=tle"),
            entry("Kuiper", "https://celestrak.org/NORAD/elements/gp.php?GROUP=kuiper&FORMAT=tle"),
            entry("Qianfan", "https://celestrak.org/NORAD/elements/gp.php?GROUP=qianfan&FORMAT=tle"),
            entry("Orbcomm", "https://celestrak.org/NORAD/elements/gp.php?GROUP=orbcomm&FORMAT=tle"),
            entry("Globalstar", "https://celestrak.org/NORAD/elements/gp.php?GROUP=globalstar&FORMAT=tle"),
            entry("Amateur Radio", "https://celestrak.org/NORAD/elements/gp.php?GROUP=amateur&FORMAT=tle"),
            entry("SatNOGS", "https://celestrak.org/NORAD/elements/gp.php?GROUP=satnogs&FORMAT=tle"),
            entry("Experimental Comm", "https://celestrak.org/NORAD/elements/gp.php?GROUP=x-comm&FORMAT=tle"),
            entry("Other Comm", "https://celestrak.org/NORAD/elements/gp.php?GROUP=other-comm&FORMAT=tle"),
            entry("GNSS", "https://celestrak.org/NORAD/elements/gp.php?GROUP=gnss&FORMAT=tle"),
            entry("GPS Operational", "https://celestrak.org/NORAD/elements/gp.php?GROUP=gps-ops&FORMAT=tle"),
            entry("GLONASS Operational", "https://celestrak.org/NORAD/elements/gp.php?GROUP=glo-ops&FORMAT=tle"),
            entry("Galileo", "https://celestrak.org/NORAD/elements/gp.php?GROUP=galileo&FORMAT=tle"),
            entry("Beidou", "https://celestrak.org/NORAD/elements/gp.php?GROUP=beidou&FORMAT=tle"),
            entry("Satellite-Based Augmentation System (WAAS/EGNOS/MSAS)", "https://celestrak.org/NORAD/elements/gp.php?GROUP=sbas&FORMAT=tle"),
            entry("Navy Navigation Satellite System (NNSS)", "https://celestrak.org/NORAD/elements/gp.php?GROUP=nnss&FORMAT=tle"),
            entry("Russian LEO Navigation", "https://celestrak.org/NORAD/elements/gp.php?GROUP=musson&FORMAT=tle"),
            entry("Space & Earth Science", "https://celestrak.org/NORAD/elements/gp.php?GROUP=science&FORMAT=tle"),
            entry("Geodetic", "https://celestrak.org/NORAD/elements/gp.php?GROUP=geodetic&FORMAT=tle"),
            entry("Engineering", "https://celestrak.org/NORAD/elements/gp.php?GROUP=engineering&FORMAT=tle"),
            entry("Education", "https://celestrak.org/NORAD/elements/gp.php?GROUP=education&FORMAT=tle"),
            entry("Miscellaneous Military", "https://celestrak.org/NORAD/elements/gp.php?GROUP=military&FORMAT=tle"),
            entry("Radar Calibration", "https://celestrak.org/NORAD/elements/gp.php?GROUP=radar&FORMAT=tle"),
            entry("CubeSats", "https://celestrak.org/NORAD/elements/gp.php?GROUP=cubesat&FORMAT=tle"),
            entry("Other Satellites", "https://celestrak.org/NORAD/elements/gp.php?GROUP=other&FORMAT=tle")
    );

    // ** MÉTODO FIXO: Sempre retorna a tabela única **
    public static String getTable() {
        return TABLE_NAME;
    }

    // Método setter mantido apenas para não quebrar compatibilidade, mas não faz nada.
    public static void setTable(String table) {
        // No-op
    }
}