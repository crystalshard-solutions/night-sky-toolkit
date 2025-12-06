package com.crystalshard.nightskytoolkit.data;

public class CaldwellSearchResult {
    private String id;
    private String name;
    private String objectType;
    private String otherDesignations;

    public CaldwellSearchResult() {
    }

    public CaldwellSearchResult(String id2, String name2, String otherDesignations2, String objectType2) {
        this.id = id2;
        this.name = name2;
        this.otherDesignations = otherDesignations2;
        this.objectType = objectType2;
    }

    public String toString() {
        return this.id + ". " + this.name;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getOtherDesignations() {
        return this.otherDesignations.replace("|", ",  ");
    }

    public String getType() {
        return this.objectType;
    }
}
