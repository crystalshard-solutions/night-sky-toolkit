package com.crystalshard.nightskytoolkit.database;

import static java.util.Map.entry;
import java.util.Map;

public class SatellitesTable {
    public static final String COLUMN_ASCENDINGNODE = "RA_OF_ASC_NODE";
    public static final String COLUMN_BSTAR = "BSTAR";
    public static final String COLUMN_CLASS = "class";
    public static final String COLUMN_CLASSIFICATION = "classification";
    public static final String COLUMN_ECCENTRICITY = "ECCENTRICITY";
    public static final String COLUMN_EPOCH = "EPOCH";
    public static final String COLUMN_EPOCHJD = "EPOCH_JD";
    public static final String COLUMN_EPHEMERIS_TYPE = "EPHEMERIS_TYPE";
    public static final String COLUMN_EPOCHREVNUMBER = "REV_AT_EPOCH";
    public static final String COLUMN_FIRSTDERIVATIVEMEANMOTION = "MEAN_MOTION_DOT";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_INCLINATION = "INCLINATION";
    public static final String COLUMN_INTERNATIONALIDENTIFIER = "OBJECT_ID";
    public static final String COLUMN_MEANANOMALY = "MEAN_ANOMALY";
    public static final String COLUMN_MEANMOTION = "MEAN_MOTION";
    public static final String COLUMN_NAME = "OBJECT_NAME";
    public static final String COLUMN_NORADID = "NORAD_CAT_ID";
    public static final String COLUMN_PERIGEELONGITUDE = "ARG_OF_PERICENTER";
    public static final String COLUMN_SECONDDERIVATIVEMEANMOTION = "MEAN_MOTION_DDOT";
    public static final String COLUMN_TYPE = "type";
    public static final String COLUMN_CLASSIFICATION_TYPE = "CLASSIFICATION_TYPE";
    public static final String COLUMN_ELEMENT_SET_NO = "ELEMENT_SET_NO";
    public static final String TABLE_ARGOS = "ARGOS";
    public static final String TABLE_GOES = "GOES";
    public static final String TABLE_NOAA = "NOAA";
    public static final String TABLE_TDRSS = "TDRSS";
    public static final String TABLE_AMATEUR = "amateur";
    public static final String TABLE_BEIDOU = "beidou";
    public static final String TABLE_CUBESAT = "cubesat";
    public static final String TABLE_DISASTER_MONITORING = "disaster_monitoring";
    public static final String TABLE_EARTH_RESOURCES = "earth_resources";
    public static final String TABLE_EDUCATION = "education";
    public static final String TABLE_ENGINEERING = "engineering";
    public static final String TABLE_EUTELSAT = "eutelsat";
    public static final String TABLE_GALILEO = "galileo";
    public static final String TABLE_GEO_PROTECTED = "geo_protected";
    public static final String TABLE_GEO_PROTECTED_PLUS = "geo_protected_plus";
    public static final String TABLE_GEODETIC = "geodetic";
    public static final String TABLE_GEOSYNCHRONOUS = "geosynchronous";
    public static final String TABLE_GLO_OPS = "glo_ops";
    public static final String TABLE_GLOBALSTAR = "globalstar";
    public static final String TABLE_GNSS = "gnss";
    public static final String TABLE_GPS_OPS = "gps_ops";
    public static final String TABLE_HULIANWANG_DIGUI = "hulianwang_digui";
    public static final String TABLE_INTELSAT = "intelsat";
    public static final String TABLE_IRIDIUM_NEXT = "iridium_next";
    public static final String TABLE_KUIPER = "kuiper";
    public static final String TABLE_MILITARY = "military";
    public static final String TABLE_MUSSON = "musson";
    public static final String TABLE_NNSS = "nnss";
    public static final String TABLE_ONEWEB = "oneweb";
    public static final String TABLE_ORBCOMM = "orbcomm";
    public static final String TABLE_OTHER = "other";
    public static final String TABLE_OTHER_COMM = "other_comm";
    public static final String TABLE_PLANET = "planet";
    public static final String TABLE_QIANFAN = "qianfan";
    public static final String TABLE_RADAR = "radar";
    public static final String TABLE_SARSAT = "sarsat";
    public static final String TABLE_SATNOGS = "satnogs";
    public static final String TABLE_SBAS = "sbas";
    public static final String TABLE_SCIENCE = "science";
    public static final String TABLE_SES = "ses";
    public static final String TABLE_SPIRE = "spire";
    public static final String TABLE_STARLINK = "starlink";
    public static final String TABLE_STATIONS = "stations";
    public static final String TABLE_TELESAT = "telesat";
    public static final String TABLE_WEATHER = "weather";
    public static final String TABLE_X_COMM = "x_comm";

    // TODO: change names to @string
    public static final Map<String, String> tablesMap = Map.ofEntries(
        entry("Space Stations", TABLE_STATIONS),
        entry("Weather", TABLE_WEATHER),
        entry("NOAA", TABLE_NOAA),
        entry("GOES", TABLE_GOES),
        entry("Earth Resources", TABLE_EARTH_RESOURCES),
        entry("Search & Rescue (SARSAT)", TABLE_SARSAT),
        entry("Disaster Monitoring", TABLE_DISASTER_MONITORING),
        entry("Tracking and Data Relay Satellite System (TDRSS)", TABLE_TDRSS),
        entry("ARGOS Data Collection System", TABLE_ARGOS),
        entry("Planet", TABLE_PLANET),
        entry("Spire", TABLE_SPIRE),
        entry("Active Geosynchronous", TABLE_GEOSYNCHRONOUS),
        entry("GEO Protected Zone", TABLE_GEO_PROTECTED),
        entry("GEO Protected Zone Plus", TABLE_GEO_PROTECTED_PLUS),
        entry("Intelsat", TABLE_INTELSAT),
        entry("SES", TABLE_SES),
        entry("Eutelsat", TABLE_EUTELSAT),
        entry("Telesat", TABLE_TELESAT),
        entry("Iridium NEXT", TABLE_IRIDIUM_NEXT),
        entry("Starlink", TABLE_STARLINK),
        entry("OneWeb", TABLE_ONEWEB),
        entry("Hulianwang Digui", TABLE_HULIANWANG_DIGUI),
        entry("Kuiper", TABLE_KUIPER),
        entry("Qianfan", TABLE_QIANFAN),
        entry("Orbcomm", TABLE_ORBCOMM),
        entry("Globalstar", TABLE_GLOBALSTAR),
        entry("Amateur Radio", TABLE_AMATEUR),
        entry("SatNOGS", TABLE_SATNOGS),
        entry("Experimental Comm", TABLE_X_COMM),
        entry("Other Comm", TABLE_OTHER_COMM),
        entry("GNSS", TABLE_GNSS),
        entry("GPS Operational", TABLE_GPS_OPS),
        entry("GLONASS Operational", TABLE_GLO_OPS),
        entry("Galileo", TABLE_GALILEO),
        entry("Beidou", TABLE_BEIDOU),
        entry("Satellite-Based Augmentation System (WAAS/EGNOS/MSAS)", TABLE_SBAS),
        entry("Navy Navigation Satellite System (NNSS)", TABLE_NNSS),
        entry("Russian LEO Navigation", TABLE_MUSSON),
        entry("Space & Earth Science", TABLE_SCIENCE),
        entry("Geodetic", TABLE_GEODETIC),
        entry("Engineering", TABLE_ENGINEERING),
        entry("Education", TABLE_EDUCATION),
        entry("Miscellaneous Military", TABLE_MILITARY),
        entry("Radar Calibration", TABLE_RADAR),
        entry("CubeSats", TABLE_CUBESAT),
        entry("Other Satellites", TABLE_OTHER)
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

    public static String table;

    public static String getTable() {
        return table;
    }
    public static void setTable(String table) {
        SatellitesTable.table = table;
    }

}
