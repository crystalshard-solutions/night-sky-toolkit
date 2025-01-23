package com.crystalshard.nightskytoolkit.data;

public class TableArrayItem {
    private boolean _isHeader;
    private boolean _isSymbol;
    private int _symbolIndex;
    private String[] text;

    public TableArrayItem() {
    }

    public TableArrayItem(String[] text2, boolean isHeader) {
        this.text = text2;
        this._isHeader = isHeader;
        this._isSymbol = false;
        this._symbolIndex = 0;
    }

    public TableArrayItem(String[] text2, boolean isHeader, boolean isSymbol, int symbolIndex) {
        this.text = text2;
        this._isHeader = isHeader;
        this._isSymbol = isSymbol;
        this._symbolIndex = symbolIndex;
    }

    public String toString() {
        return this.text.toString();
    }

    public String getText(int i) {
        return this.text[i];
    }

    public String[] getText() {
        return this.text;
    }

    public boolean isHeader() {
        return this._isHeader;
    }

    public boolean isSymbol() {
        return this._isSymbol;
    }

    public int getSymbolIndex() {
        return this._symbolIndex;
    }
}
