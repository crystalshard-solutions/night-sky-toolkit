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

        // 1. Mecânica e Mapas Celestes
        setupMechanics();

        // 2. Estrelas e Astrofísica
        setupStars();

        // 3. Sistema Solar
        setupSolarSystem();

        // 4. Referências e Linguagem
        setupReferences();
    }

    private void setupMechanics() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Planisphere", android.R.drawable.ic_menu_mylocation, R.id.nav_planisphere));
        tools.add(new ConceptsAdapter.ToolModel("Astro Time", android.R.drawable.ic_menu_recent_history, R.id.nav_astronomical_time));
        tools.add(new ConceptsAdapter.ToolModel("Equinoxes", android.R.drawable.ic_menu_today, R.id.nav_equinoxes));
        tools.add(new ConceptsAdapter.ToolModel("Refraction", android.R.drawable.ic_menu_view, R.id.nav_atmospheric_refraction));

        binding.rvCelestialMechanics.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvCelestialMechanics.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupStars() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Constellations", android.R.drawable.ic_menu_edit, R.id.nav_constellations));
        tools.add(new ConceptsAdapter.ToolModel("Classification", android.R.drawable.ic_menu_sort_alphabetically, R.id.nav_stellar_classification));
        tools.add(new ConceptsAdapter.ToolModel("H-R Diagram", android.R.drawable.ic_menu_gallery, R.id.nav_hertzsprung_russel_diagram));
        tools.add(new ConceptsAdapter.ToolModel("Magnitude", android.R.drawable.ic_menu_send, R.id.nav_visual_limiting_magnitude));

        binding.rvStarsPhysics.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvStarsPhysics.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupSolarSystem() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Orbits", android.R.drawable.ic_menu_rotate, R.id.nav_planetary_orbits));
        tools.add(new ConceptsAdapter.ToolModel("Meteor Showers", android.R.drawable.ic_menu_slideshow, R.id.nav_meteor_showers));
        tools.add(new ConceptsAdapter.ToolModel("Eclipses", android.R.drawable.ic_menu_compass, R.id.nav_eclipses));

        binding.rvSolarSystemConcepts.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvSolarSystemConcepts.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupReferences() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Glossary", android.R.drawable.ic_menu_search, R.id.nav_glossary));
        tools.add(new ConceptsAdapter.ToolModel("Symbols", android.R.drawable.ic_menu_info_details, R.id.nav_astronomical_symbols));
        tools.add(new ConceptsAdapter.ToolModel("Constants", android.R.drawable.ic_menu_save, R.id.nav_astronomical_constants));
        tools.add(new ConceptsAdapter.ToolModel("SI Units", android.R.drawable.ic_menu_manage, R.id.nav_si_units));

        binding.rvReferences.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvReferences.setAdapter(new ConceptsAdapter(tools));
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}