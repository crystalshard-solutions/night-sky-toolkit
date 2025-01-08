package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.crystalshard.nightskytoolkit.databinding.FragmentEarthAndMoonBinding;

public class EarthandMoonFragment extends Fragment {

    private FragmentEarthAndMoonBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        EarthandMoonViewModel earthandMoonViewModel =
                new ViewModelProvider(this).get(EarthandMoonViewModel.class);

        binding = FragmentEarthAndMoonBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textEarthAndMoon;
        earthandMoonViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}