package com.crystalshard.nightskytoolkit.ui.solar_system;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.crystalshard.nightskytoolkit.databinding.FragmentSolarSystemBinding;

public class SolarSystemFragment extends Fragment {

    public SolarSystemFragment() {}
    private FragmentSolarSystemBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSolarSystemBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}