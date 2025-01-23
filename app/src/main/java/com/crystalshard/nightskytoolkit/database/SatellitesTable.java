package com.crystalshard.nightskytoolkit.database;

import static java.util.Map.entry;

import java.util.HashMap;
import java.util.Map;

public class SatellitesTable {
    public static final String COLUMN_ASCENDINGNODE = "RA_OF_ASC_NODE";
    public static final String COLUMN_BSTAR = "BSTAR";
    public static final String COLUMN_CLASS = "class";
    public static final String COLUMN_CLASSIFICATION = "classification";
    public static final String COLUMN_ECCENTRICITY = "ECCENTRICITY";
    public static final String COLUMN_EPOCH = "EPOCH";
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
    public static final String TABLE_GORIZONT = "gorizont";
    public static final String TABLE_GPS_OPS = "gps_ops";
    public static final String TABLE_INTELSAT = "intelsat";
    public static final String TABLE_IRIDIUM = "iridium";
    public static final String TABLE_IRIDIUM_NEXT = "iridium_next";
    public static final String TABLE_MILITARY = "military";
    public static final String TABLE_MOLNIYA = "molniya";
    public static final String TABLE_MUSSON = "musson";
    public static final String TABLE_NNSS = "nnss";
    public static final String TABLE_ONEWEB = "oneweb";
    public static final String TABLE_ORBCOMM = "orbcomm";
    public static final String TABLE_OTHER = "other";
    public static final String TABLE_OTHER_COMM = "other_comm";
    public static final String TABLE_PLANET = "planet";
    public static final String TABLE_RADAR = "radar";
    public static final String TABLE_RADUGA = "raduga";
    public static final String TABLE_SARSAT = "sarsat";
    public static final String TABLE_SATNOGS = "satnogs";
    public static final String TABLE_SBAS = "sbas";
    public static final String TABLE_SCIENCE = "science";
    public static final String TABLE_SES = "ses";
    public static final String TABLE_SPIRE = "spire";
    public static final String TABLE_STARLINK = "starlink";
    public static final String TABLE_STATIONS = "stations";
    public static final String TABLE_SWARM = "swarm";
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
        entry("Iridium", TABLE_IRIDIUM),
        entry("Iridium NEXT", TABLE_IRIDIUM_NEXT),
        entry("Starlink", TABLE_STARLINK),
        entry("OneWeb", TABLE_ONEWEB),
        entry("Orbcomm", TABLE_ORBCOMM),
        entry("Globalstar", TABLE_GLOBALSTAR),
        entry("Swarm", TABLE_SWARM),
        entry("Amateur Radio", TABLE_AMATEUR),
        entry("SatNOGS", TABLE_SATNOGS),
        entry("Experimental Comm", TABLE_X_COMM),
        entry("Other Comm", TABLE_OTHER_COMM),
        entry("Gorizont", TABLE_GORIZONT),
        entry("Raduga", TABLE_RADUGA),
        entry("Molniya", TABLE_MOLNIYA),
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

    public static String table;

    public static String getTable() {
        return table;
    }
    public static void setTable(String table) {
        SatellitesTable.table = table;
    }

}
