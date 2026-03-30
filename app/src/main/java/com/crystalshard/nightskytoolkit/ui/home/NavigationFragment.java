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
import android.content.Context;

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
        setupCelestialMath();
    }

    private void setupAlignmentTools() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_compass), android.R.drawable.ic_menu_mylocation, R.id.nav_clinometer_compass));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_polar_finder), android.R.drawable.ic_menu_compass, R.id.nav_polar_finder));

        binding.rvAlignmentTools.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvAlignmentTools.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupEphemerides() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_ephemerides), android.R.drawable.ic_menu_mylocation, R.id.nav_ephemerides, () -> {
            requireContext().getSharedPreferences("Ephemerides", Context.MODE_PRIVATE)
                    .edit()
                    .putString("object", getString(R.string.sun))
                    .apply();
        }));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_jupiter_moons), android.R.drawable.ic_menu_view, R.id.nav_jupiter_moons));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_saturns_moons), android.R.drawable.ic_menu_view, R.id.nav_saturn_moons));

        binding.rvEphemerides.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvEphemerides.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupCelestialMath() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_visual_limiting_magnitude), android.R.drawable.ic_menu_view, R.id.nav_visual_limiting_magnitude));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_atmospheric_refraction), android.R.drawable.ic_menu_view, R.id.nav_atmospheric_refraction));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_atmospheric_extinction), android.R.drawable.ic_menu_info_details, R.id.nav_atmospheric_extinction));

        binding.rvCelestialMath.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvCelestialMath.setAdapter(new ConceptsAdapter(tools));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}