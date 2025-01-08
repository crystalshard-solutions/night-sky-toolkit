package com.crystalshard.nightskytoolkit.ui.solar_system;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class SolarSystemViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public SolarSystemViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is the Solar System fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}