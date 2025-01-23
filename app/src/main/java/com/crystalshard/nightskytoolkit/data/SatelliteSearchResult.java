package com.crystalshard.nightskytoolkit.data;

import com.crystalshard.tables.DateTime;

import java.util.Calendar;

public class SatelliteSearchResult {
    private String classification;
    private String name;
    private String noradId;
    private String table;

    public SatelliteSearchResult() {
    }

    public SatelliteSearchResult(String name, String noradId, String classification,  String table) {
        this.name = name;
        this.classification = classification;
        this.noradId = noradId;
        this.table = table;
    }

    public String getTable() {
        return this.table.trim();
    }
    public String getClassification() {
        return this.classification.trim();
    }
    public String getNoradId() {
        return this.noradId.trim();
    }

    public String getName() {
        return this.name.trim();
    }


}
