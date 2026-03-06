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
import com.crystalshard.nightskytoolkit.databinding.FragmentExploreBinding;
import com.crystalshard.nightskytoolkit.ui.home.ConceptsAdapter;
import java.util.ArrayList;
import java.util.List;

public class ExploreFragment extends Fragment {

    private FragmentExploreBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentExploreBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Nossa vizinhança
        setupSolarSystemExplore();

        // 2. Alvos pontuais
        setupStarsExplore();

        // 3. O universo profundo
        setupDeepSkyExplore();
    }

    private void setupSolarSystemExplore() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Solar Calendar", android.R.drawable.ic_menu_today, R.id.nav_solar_calendar));
        tools.add(new ConceptsAdapter.ToolModel("Moon Calendar", android.R.drawable.ic_menu_month, R.id.nav_moon_calendar));
        tools.add(new ConceptsAdapter.ToolModel("Daylight Map", android.R.drawable.ic_menu_mapmode, R.id.nav_daylight_map));
        tools.add(new ConceptsAdapter.ToolModel("Planetary Orbits", android.R.drawable.ic_menu_rotate, R.id.nav_planetary_orbits));
        tools.add(new ConceptsAdapter.ToolModel("Conjunctions/Oppositions", android.R.drawable.ic_menu_share, R.id.nav_conjunction_opposition));
        tools.add(new ConceptsAdapter.ToolModel("N.E. Asteroids", android.R.drawable.ic_menu_help, R.id.nav_nea_search));

        binding.rvSolarSystemExplore.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvSolarSystemExplore.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupStarsExplore() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Brightest Stars", android.R.drawable.btn_star_big_on, R.id.nav_brightest_stars));
        tools.add(new ConceptsAdapter.ToolModel("Variable Stars", android.R.drawable.ic_menu_gallery, R.id.nav_variable_stars));
        tools.add(new ConceptsAdapter.ToolModel("Binary Stars", android.R.drawable.ic_menu_share, R.id.nav_visual_binary_stars));

        binding.rvStarsExplore.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvStarsExplore.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupDeepSkyExplore() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Messier Catalog", android.R.drawable.ic_menu_search, R.id.nav_messier_catalog));
        tools.add(new ConceptsAdapter.ToolModel("Caldwell Catalog", android.R.drawable.ic_menu_search, R.id.nav_caldwell_catalog));
        tools.add(new ConceptsAdapter.ToolModel("NGC/IC Search", android.R.drawable.ic_search_category_default, R.id.nav_ngc_ic_catalog_search));
        tools.add(new ConceptsAdapter.ToolModel("SIMBAD Database", android.R.drawable.ic_menu_info_details, R.id.nav_simbad_object_search));
        tools.add(new ConceptsAdapter.ToolModel("Redshift Calc", android.R.drawable.ic_menu_sort_by_size, R.id.nav_cosmological_redshift));

        binding.rvDeepSkyExplore.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvDeepSkyExplore.setAdapter(new ConceptsAdapter(tools));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}