package com.crystalshard.nightskytoolkit.ui.stars;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.crystalshard.nightskytoolkit.databinding.FragmentHertzsprungRussellDiagramBinding;

public class HertzsprungRussellDiagramFragment extends Fragment {

    public HertzsprungRussellDiagramFragment() {}
    private FragmentHertzsprungRussellDiagramBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentHertzsprungRussellDiagramBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}