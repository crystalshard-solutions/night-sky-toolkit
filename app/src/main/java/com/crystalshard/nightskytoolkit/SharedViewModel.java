package com.crystalshard.nightskytoolkit;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class SharedViewModel extends ViewModel {
    private Double latitude;
    private Double longitude;

    private boolean dms;

    public Double getLatitude(){
        return latitude;
    }

    public Double getLongitude(){
        return longitude;
    }

    public boolean getDms() { return dms; }

    public void setLatitude(Double lat){
        this.latitude = lat;
    }

    public void setLongitude(Double lon){
        this.longitude = lon;
    }

    public void setDms(boolean d) { this.dms = d; }




}