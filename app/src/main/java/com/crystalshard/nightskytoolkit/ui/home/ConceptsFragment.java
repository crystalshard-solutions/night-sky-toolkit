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
import com.crystalshard.nightskytoolkit.databinding.FragmentConceptsBinding;
import java.util.ArrayList;
import java.util.List;

public class ConceptsFragment extends Fragment {

    private FragmentConceptsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentConceptsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupTime();
        setupLight();
        setupOrientation();
        setupRegions();
        setupGeometry();
    }

    private void setupTime() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_astronomical_time), android.R.drawable.ic_menu_recent_history, R.id.nav_astronomical_time));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_equinoxes), android.R.drawable.ic_menu_today, R.id.nav_equinoxes));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_eclipses), android.R.drawable.ic_menu_compass, R.id.nav_eclipses));

        binding.rvTime.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvTime.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupLight() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_solar_calendar), android.R.drawable.ic_menu_today, R.id.nav_solar_calendar));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_moon_calendar), android.R.drawable.ic_menu_month, R.id.nav_moon_calendar));

        binding.rvLight.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvLight.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupOrientation() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_planisphere), android.R.drawable.ic_menu_mylocation, R.id.nav_planisphere));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_daylight_map), android.R.drawable.ic_menu_mapmode, R.id.nav_daylight_map));

        binding.rvOrientation.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvOrientation.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupRegions() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_constellations), android.R.drawable.ic_menu_edit, R.id.nav_constellations));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_meteor_showers), android.R.drawable.ic_menu_slideshow, R.id.nav_meteor_showers));

        binding.rvRegions.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvRegions.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupGeometry() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_planetary_orbits), android.R.drawable.ic_menu_rotate, R.id.nav_planetary_orbits));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_conjunction_opposition), android.R.drawable.ic_menu_share, R.id.nav_conjunction_opposition));

        binding.rvGeometry.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvGeometry.setAdapter(new ConceptsAdapter(tools));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}