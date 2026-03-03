package com.crystalshard.nightskytoolkit.database;

import static java.util.Map.entry;

import java.util.Map;

public class CometsTable {
    public static final String COLUMN_ABSOLUTEMAGNITUDE = "absoluteMagnitude";
    public static final String COLUMN_ASCENDINGNODE = "ascendingNode";
    public static final String COLUMN_COMETTYPE = "cometType";
    public static final String COLUMN_ECCENTRICITY = "eccentricity";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_INCLINATION = "inclination";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_PERIHELIONDISTANCE = "perihelionDistance";
    public static final String COLUMN_PERIHELIONJD = "perihelionJD";
    public static final String COLUMN_PERIHELIONLONGITUDE = "perihelionLongitude";
    public static final String COLUMN_PERIOD = "period";
    public static final String COLUMN_PERTURBEDEPOCHJD = "perturbedEpochJD";
    public static final String COLUMN_SLOPEPARAMETER = "slopeParameter";
    public static final String TABLE_COMETS = "Comets";

    public static final Map<String, String> typesMap = Map.ofEntries(
            entry("C", "Non-periodic"),
            entry("D", "Disappeared"),
            entry("P", "Periodic")
    );

}

