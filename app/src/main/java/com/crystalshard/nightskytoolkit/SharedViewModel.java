package com.crystalshard.nightskytoolkit;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class SharedViewModel extends ViewModel {
    private Double latitude;
    private Double longitude;

    public Double getLatitude(){
        return latitude;
    }

    public Double getLongitude(){
        return longitude;
    }

    public void setLatitude(Double lat){
        this.latitude = lat;
    }

    public void setLongitude(Double lon){
        this.longitude = lon;
    }

}