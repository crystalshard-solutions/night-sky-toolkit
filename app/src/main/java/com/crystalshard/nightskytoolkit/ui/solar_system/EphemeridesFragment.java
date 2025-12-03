package com.crystalshard.nightskytoolkit.ui.solar_system;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.crystalshard.nightskytoolkit.databinding.FragmentEphemeridesBinding;
import com.crystalshard.tables.DwarfPlanetConstants;
import com.crystalshard.tables.PlanetConstants;

public class EphemeridesFragment extends Fragment {

    public EphemeridesFragment() {}
    private FragmentEphemeridesBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentEphemeridesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String currentObject = "";
        Handler handler = new Handler(Looper.getMainLooper());
        int TABLE_AZIMUTH = 100000;
        int TABLE_ALTITUDE = 100001;
        PlanetConstants planetConstants = new PlanetConstants();
        DwarfPlanetConstants dwarfPlanetConstants = new DwarfPlanetConstants();
    }
}