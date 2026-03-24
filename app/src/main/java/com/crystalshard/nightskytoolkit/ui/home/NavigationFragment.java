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
import com.crystalshard.nightskytoolkit.databinding.FragmentNavigationBinding;
import java.util.ArrayList;
import java.util.List;

public class NavigationFragment extends Fragment {

    private FragmentNavigationBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentNavigationBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupAlignmentTools();
        setupEphemerides();
        setupFieldData();
        setupCelestialMath();
    }

    private void setupAlignmentTools() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Clinometer & Compass", android.R.drawable.ic_menu_mylocation, R.id.nav_clinometer_compass));
        tools.add(new ConceptsAdapter.ToolModel("Polar Finder", android.R.drawable.ic_menu_compass, R.id.nav_polar_finder));
        tools.add(new ConceptsAdapter.ToolModel("Coord. Conv.", android.R.drawable.ic_menu_rotate, R.id.nav_coordinate_conversion));

        binding.rvAlignmentTools.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvAlignmentTools.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupEphemerides() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Ephemerides", android.R.drawable.ic_menu_mylocation, R.id.nav_ephemerides));

        binding.rvEphemerides.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvEphemerides.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupFieldData() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("DMS to Decimal", android.R.drawable.ic_menu_sort_alphabetically, R.id.nav_dms_to_decimal));
        tools.add(new ConceptsAdapter.ToolModel("Angular Separation", android.R.drawable.ic_menu_sort_by_size, R.id.nav_angular_separation));
        tools.add(new ConceptsAdapter.ToolModel("Precession", android.R.drawable.ic_menu_rotate, R.id.nav_precession));

        binding.rvFieldData.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvFieldData.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupCelestialMath() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Limiting Mag", android.R.drawable.ic_menu_view, R.id.nav_visual_limiting_magnitude));
        tools.add(new ConceptsAdapter.ToolModel("Refraction", android.R.drawable.ic_menu_view, R.id.nav_atmospheric_refraction));
        tools.add(new ConceptsAdapter.ToolModel("Atmospheric Extinction", android.R.drawable.ic_menu_info_details, R.id.nav_atmospheric_extinction));

        binding.rvCelestialMath.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvCelestialMath.setAdapter(new ConceptsAdapter(tools));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}