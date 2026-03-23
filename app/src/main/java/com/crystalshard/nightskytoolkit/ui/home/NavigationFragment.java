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

        setupAlignmentTools();   // Bloco 1: Alinhamento
        setupFieldData();        // Bloco 2: Dados de Campo
        setupCelestialMath();    // Bloco 3: Geometria
    }

    private void setupAlignmentTools() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Polar Finder", android.R.drawable.ic_menu_compass, R.id.nav_polar_finder));
        tools.add(new ConceptsAdapter.ToolModel("Clinometer & Compass", android.R.drawable.ic_menu_mylocation, R.id.nav_clinometer_compass));
        tools.add(new ConceptsAdapter.ToolModel("Satellites", android.R.drawable.ic_menu_send, R.id.nav_satellites_search));

        binding.rvAlignmentTools.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvAlignmentTools.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupFieldData() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Ephemerides", android.R.drawable.ic_menu_mylocation, R.id.nav_ephemerides));
        tools.add(new ConceptsAdapter.ToolModel("Jupiter Moons", android.R.drawable.ic_menu_view, R.id.nav_jupiter_moons));
        tools.add(new ConceptsAdapter.ToolModel("Saturn Moons", android.R.drawable.ic_menu_view, R.id.nav_saturn_moons));
        tools.add(new ConceptsAdapter.ToolModel("Comets", android.R.drawable.ic_menu_search, R.id.nav_comets_search));

        binding.rvFieldData.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvFieldData.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupCelestialMath() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Coord. Conv.", android.R.drawable.ic_menu_rotate, R.id.nav_coordinate_conversion));
        tools.add(new ConceptsAdapter.ToolModel("Ang. Separation", android.R.drawable.ic_menu_sort_by_size, R.id.nav_angular_separation));
        tools.add(new ConceptsAdapter.ToolModel("Atm. Extinction", android.R.drawable.ic_menu_info_details, R.id.nav_atmospheric_extinction));

        binding.rvCelestialMath.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvCelestialMath.setAdapter(new ConceptsAdapter(tools));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}