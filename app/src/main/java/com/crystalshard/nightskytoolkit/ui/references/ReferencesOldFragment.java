package com.crystalshard.nightskytoolkit.ui.references;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.crystalshard.nightskytoolkit.databinding.FragmentReferencesBinding;

public class ReferencesOldFragment extends Fragment {

    public ReferencesOldFragment() {}
    private FragmentReferencesBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentReferencesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}