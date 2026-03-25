package com.crystalshard.nightskytoolkit.data;

import java.util.List;

public class EquipmentCategory {
    public String title;
    public String type;
    public List<EquipmentItem> items;
    public boolean isExpanded = false;

    public EquipmentCategory(String title, String type, List<EquipmentItem> items) {
        this.title = title;
        this.type = type;
        this.items = items;
    }
}
