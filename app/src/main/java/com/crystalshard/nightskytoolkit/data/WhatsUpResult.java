package com.crystalshard.nightskytoolkit.data;

public class WhatsUpResult {
    public String description;
    public String eventType;

    public WhatsUpResult() {
    }

    public WhatsUpResult(String description, String eventType) {
        this.description = description;
        this.eventType = eventType;
    }

    public String getDescription(){
        return description;
    }

    public String getEventType(){
        return eventType;
    }
}
