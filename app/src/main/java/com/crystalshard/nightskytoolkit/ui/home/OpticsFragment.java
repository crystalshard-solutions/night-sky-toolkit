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
import com.crystalshard.nightskytoolkit.databinding.FragmentOpticsBinding;
import java.util.ArrayList;
import java.util.List;

public class OpticsFragment extends Fragment {

    private FragmentOpticsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentOpticsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Ativa os três blocos específicos
        setupTelescopeCalculations();
        setupSensorInterface();
        setupManagementAndLimits();
    }

    // 1. Cálculos de Telescópio
    private void setupTelescopeCalculations() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Magnification", android.R.drawable.ic_menu_add, R.id.nav_magnification));
        tools.add(new ConceptsAdapter.ToolModel("F-Ratio", android.R.drawable.ic_menu_sort_by_size, R.id.nav_fratio));
        tools.add(new ConceptsAdapter.ToolModel("Resolving Power", android.R.drawable.ic_menu_zoom, R.id.nav_resolving));
        tools.add(new ConceptsAdapter.ToolModel("Telescope Calc", android.R.drawable.ic_menu_manage, R.id.nav_optic_calc));

        binding.rvTelescopeCalculations.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvTelescopeCalculations.setAdapter(new ConceptsAdapter(tools));
    }

    // 2. Interface com Sensores
    private void setupSensorInterface() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("CCD Resolution", android.R.drawable.ic_menu_camera, R.id.nav_ccd_res));
        tools.add(new ConceptsAdapter.ToolModel("Optimal Ratio", android.R.drawable.ic_menu_preferences, R.id.nav_optimal_ratio));

        binding.rvSensorInterface.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvSensorInterface.setAdapter(new ConceptsAdapter(tools));
    }

    // 3. Gestão e Limites
    private void setupManagementAndLimits() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Manage Gear", android.R.drawable.ic_menu_myplaces, R.id.nav_manage_equipment));
        tools.add(new ConceptsAdapter.ToolModel("Limiting Mag", android.R.drawable.ic_menu_view, R.id.nav_limiting_mag));

        binding.rvManagementLimits.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvManagementLimits.setAdapter(new ConceptsAdapter(tools));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}