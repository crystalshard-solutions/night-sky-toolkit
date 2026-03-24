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
import com.crystalshard.nightskytoolkit.databinding.FragmentCatalogsBinding;

import java.util.ArrayList;
import java.util.List;

public class CatalogsFragment extends Fragment {

    private FragmentCatalogsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCatalogsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupIndexing();
        setupSearching();
        setupPlanets();
        setupStars();
        setupProperties();
        setupEvolution();
    }

    private void setupIndexing() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Messier Catalog", android.R.drawable.ic_menu_search, R.id.nav_messier_catalog));
        tools.add(new ConceptsAdapter.ToolModel("Caldwell Catalog", android.R.drawable.ic_menu_search, R.id.nav_caldwell_catalog));
        tools.add(new ConceptsAdapter.ToolModel("NGC/IC Search", android.R.drawable.ic_search_category_default, R.id.nav_ngc_ic_catalog_search));
        tools.add(new ConceptsAdapter.ToolModel("SIMBAD Database", android.R.drawable.ic_menu_info_details, R.id.nav_simbad_object_search));

        binding.rvIndexing.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvIndexing.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupSearching() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Satellites", android.R.drawable.ic_menu_send, R.id.nav_satellites_search));
        tools.add(new ConceptsAdapter.ToolModel("Comets", android.R.drawable.ic_menu_search, R.id.nav_comets_search));
        tools.add(new ConceptsAdapter.ToolModel("N.E. Asteroids", android.R.drawable.ic_menu_help, R.id.nav_nea_search));

        binding.rvSearching.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvSearching.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupPlanets() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Jupiter Moons", android.R.drawable.ic_menu_view, R.id.nav_jupiter_moons));
        tools.add(new ConceptsAdapter.ToolModel("Saturn Moons", android.R.drawable.ic_menu_view, R.id.nav_saturn_moons));


        binding.rvPlanets.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvPlanets.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupStars() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Brightest Stars", android.R.drawable.btn_star_big_on, R.id.nav_brightest_stars));
        tools.add(new ConceptsAdapter.ToolModel("Variable Stars", android.R.drawable.ic_menu_gallery, R.id.nav_variable_stars));
        tools.add(new ConceptsAdapter.ToolModel("Binary Stars", android.R.drawable.ic_menu_share, R.id.nav_visual_binary_stars));


        binding.rvStars.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvStars.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupProperties() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Magnitude", android.R.drawable.ic_menu_send, R.id.nav_magnitude));
        tools.add(new ConceptsAdapter.ToolModel("Redshift Calc", android.R.drawable.ic_menu_sort_by_size, R.id.nav_cosmological_redshift));

        binding.rvProperties.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvProperties.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupEvolution() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Stellar Classification", android.R.drawable.ic_menu_sort_alphabetically, R.id.nav_stellar_classification));
        tools.add(new ConceptsAdapter.ToolModel("H-R Diagram", android.R.drawable.ic_menu_gallery, R.id.nav_hertzsprung_russel_diagram));

        binding.rvEvolution.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvEvolution.setAdapter(new ConceptsAdapter(tools));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}