package com.crystalshard.nightskytoolkit.data;

public class GlossaryItem {
    public String entry;
    public String name;

    public GlossaryItem() {
    }

    public GlossaryItem(String name, String entry) {
        this.name = name;
        this.entry = entry;
    }

    public String toString() {
        return this.name;
    }
}
