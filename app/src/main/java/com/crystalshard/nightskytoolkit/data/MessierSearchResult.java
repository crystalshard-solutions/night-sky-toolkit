package com.crystalshard.nightskytoolkit.data;

public class MessierSearchResult {
    private String id;
    private String name;
    private String objectType;
    private String otherDesignations;

    public MessierSearchResult() {
    }

    public MessierSearchResult(String id, String name, String otherDesignations, String objectType) {
        this.id = id;
        this.name = name;
        this.otherDesignations = otherDesignations;
        this.objectType = objectType;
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
        return this.otherDesignations.replace("|", ", ");
    }

    public String getType() {
        return this.objectType;
    }
}
