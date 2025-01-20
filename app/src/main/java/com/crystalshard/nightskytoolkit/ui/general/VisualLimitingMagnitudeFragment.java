package com.crystalshard.nightskytoolkit.ui.general;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.crystalshard.nightskytoolkit.databinding.FragmentVisualLimitingMagnitudeBinding;

public class VisualLimitingMagnitudeFragment extends Fragment {

    public VisualLimitingMagnitudeFragment() {}
    private FragmentVisualLimitingMagnitudeBinding binding;



    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentVisualLimitingMagnitudeBinding.inflate(inflater, container, false);


        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);



    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();

        binding = null;
    }
}