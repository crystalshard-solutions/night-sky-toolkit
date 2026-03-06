package com.crystalshard.nightskytoolkit.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentAstroPhotoBinding;
import java.util.ArrayList;
import java.util.List;

public class AstroPhotoFragment extends Fragment {

    private FragmentAstroPhotoBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAstroPhotoBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupCaptureDynamics();
        setupAstroMath();
    }

    private void setupCaptureDynamics() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("CCD Resolution", android.R.drawable.ic_menu_zoom, R.id.nav_ccd_resolution));
        tools.add(new ConceptsAdapter.ToolModel("Exposure Time", android.R.drawable.ic_menu_recent_history, R.id.nav_exposure_time));
        tools.add(new ConceptsAdapter.ToolModel("Untracked Max", android.R.drawable.ic_menu_slideshow, R.id.nav_max_untracked_exposure_time));
        tools.add(new ConceptsAdapter.ToolModel("Opt. Focal Ratio", android.R.drawable.ic_menu_preferences, R.id.nav_optimal_focal_ratio));

        binding.rvCaptureDynamics.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvCaptureDynamics.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupAstroMath() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("DMS to Decimal", android.R.drawable.ic_menu_sort_alphabetically, R.id.nav_dms_to_decimal));
        tools.add(new ConceptsAdapter.ToolModel("Precession", android.R.drawable.ic_menu_rotate, R.id.nav_precession));

        binding.rvAstroMath.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvAstroMath.setAdapter(new ConceptsAdapter(tools));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}