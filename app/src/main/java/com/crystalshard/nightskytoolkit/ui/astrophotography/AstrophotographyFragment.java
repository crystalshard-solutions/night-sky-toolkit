package com.crystalshard.nightskytoolkit.ui.astrophotography;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.crystalshard.nightskytoolkit.databinding.FragmentAstrophotographyBinding;

public class AstrophotographyFragment extends Fragment {

    public AstrophotographyFragment() {}
    private FragmentAstrophotographyBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAstrophotographyBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}