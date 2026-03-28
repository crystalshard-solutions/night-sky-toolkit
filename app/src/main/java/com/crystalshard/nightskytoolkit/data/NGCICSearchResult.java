package com.crystalshard.nightskytoolkit.data;

import android.content.Context;
import com.crystalshard.tables.NGCIC;

public class NGCICSearchResult {
    private String id;
    private String name;
    private String objectType;
    private String otherDesignations;

    public NGCICSearchResult() {
    }

    public NGCICSearchResult(String id, String name, String otherDesignations, String objectType) {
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
        return this.name.replace("NGC", "NGC ").replace("IC", "IC ");
    }

    public String getOtherDesignations() {
        return this.otherDesignations.replace("|", ",").replace(",", ", ").replace("PGC", "PGC ").replace("KCPG", "KCPG ").replace("UCG", "UCG ").replace("CGCG", "CGCG ").replace("IRAS", "IRAS ").replace("UGC", "UGC ").replace("M", "M ").replace("VV", "VV ").replace("KARA", "KARA ").replace("Arp", "Arp ").replace("M CG", "MCG ").replace("M K", "MK ");
    }

    public String getTypeDescription(Context context) {
        String[] types = this.objectType.trim().split("\\+");
        String description = "";
        for (String str : types) {
            String t = NGCIC.getObjectType(context, str);
            if (description.length() == 0) {
                description = t;
            } else if (!description.contains(t)) {
                description = description + "," + t;
            }
        }
        return description;
    }
}
