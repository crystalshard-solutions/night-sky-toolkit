package com.crystalshard.nightskytoolkit.ui.solar_system;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.crystalshard.nightskytoolkit.databinding.FragmentSolarSystemBinding;

public class SolarSystemFragment extends Fragment {

    private FragmentSolarSystemBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        SolarSystemViewModel solarSystemViewModel =
                new ViewModelProvider(this).get(SolarSystemViewModel.class);

        binding = FragmentSolarSystemBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textSolarSystem;
        solarSystemViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}