package com.crystalshard.nightskytoolkit.data;

public class TableItem {
    private boolean _isHeader;
    private boolean hasId;
    private String label;
    private String text;

    public TableItem() {
    }

    public TableItem(String label, String text, boolean isHeader) {
        this.label = label;
        this.text = text;
        this._isHeader = isHeader;
        this.hasId = false;
    }

    public String toString() {
        return this.label + ". " + this.text;
    }

    public String getText() {
        return this.text;
    }

    public boolean isHeader() {
        return this._isHeader;
    }

    public String getLabel() {
        return this.label;
    }
}
