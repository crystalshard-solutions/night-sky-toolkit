package com.crystalshard.nightskytoolkit.data;

public class SpinnerElement {
    private int mId;
    private String mText;

    public SpinnerElement(String text, int id) {
        this.mText = text;
        this.mId = id;
    }

    public int getId() {
        return this.mId;
    }

    public void setId(int id) {
        this.mId = id;
    }

    public String getmText() {
        return this.mText;
    }

    public void setmText(String mText) {
        this.mText = mText;
    }

    public String toString() {
        return this.mText;
    }
}
