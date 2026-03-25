package com.crystalshard.nightskytoolkit.data;

public class EquipmentItem {
    public int id;
    public String itemType;
    public String name;

    public EquipmentItem() {
    }

    public EquipmentItem(int id, String name, String itemType) {
        this.id = id;
        this.name = name;
        this.itemType = itemType;
    }

    public String toString() {
        return this.name;
    }
}
