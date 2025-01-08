package com.crystalshard.nightskytoolkit.data;
import androidx.annotation.NonNull;

import java.util.Calendar;

public class UpcomingEventResult {
    public Calendar date;
    public String description;
    public String eventType;
    public boolean shortDate;

    public UpcomingEventResult() {
    }

    public UpcomingEventResult(Calendar date, String description, String eventType, boolean shortDate) {
        this.date = date;
        this.description = description;
        this.eventType = eventType;
        this.shortDate = shortDate;
    }

    public Calendar getDate(){
        return date;
    }

    public String getDescription(){
        return description;
    }

    public String getEventType(){
        return eventType;
    }

    public Boolean getShortDate(){
        return shortDate;
    }


}
