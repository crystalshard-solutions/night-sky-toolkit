package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class EarthandMoonViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public EarthandMoonViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is the Earth and Moon fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}