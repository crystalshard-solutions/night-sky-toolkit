package com.crystalshard.nightskytoolkit.ui.solar_system;

import static android.content.Context.MODE_PRIVATE;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentSolarSystemBinding;

public class SolarSystemFragment extends Fragment {

    public SolarSystemFragment() {}
    private FragmentSolarSystemBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSolarSystemBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.ephemerides.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                requireContext().getSharedPreferences("Ephemerides", MODE_PRIVATE).edit().putString("object", "").apply();
                NavController navController = Navigation.findNavController(view);
                navController.navigate(R.id.action_nav_solar_system_to_nav_ephemerides);
            }
        });

        binding.conjunctionOpposition.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavController navController = Navigation.findNavController(view);
                navController.navigate(R.id.action_nav_solar_system_to_nav_conjunction_opposition);
            }
        });

        binding.planetaryOrbits.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavController navController = Navigation.findNavController(view);
                navController.navigate(R.id.action_nav_solar_system_to_nav_planetary_orbits);
            }
        });

        binding.jupitersMoons.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavController navController = Navigation.findNavController(view);
                navController.navigate(R.id.action_nav_solar_system_to_nav_jupiter_moons);
            }
        });

        binding.saturnsMoons.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavController navController = Navigation.findNavController(view);
                navController.navigate(R.id.action_nav_solar_system_to_nav_saturn_moons);
            }
        });

        binding.comets.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavController navController = Navigation.findNavController(view);
                navController.navigate(R.id.action_nav_solar_system_to_nav_comets_search);
            }
        });

        binding.nearEarthAsteroids.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavController navController = Navigation.findNavController(view);
                navController.navigate(R.id.action_nav_solar_system_to_nav_nea_search);
            }
        });

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}