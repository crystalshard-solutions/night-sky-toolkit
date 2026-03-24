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

        setupManagement();
        setupTelescopeCalculations();
        setupLimits();

    }

    private void setupManagement() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Manage Gear", android.R.drawable.ic_menu_myplaces, R.id.nav_manage_equipment));

        binding.rvManagement.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvManagement.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupTelescopeCalculations() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Telescope Calc", android.R.drawable.ic_menu_manage, R.id.nav_telescope_calculator));
        tools.add(new ConceptsAdapter.ToolModel("F-Ratio", android.R.drawable.ic_menu_sort_by_size, R.id.nav_telescope_fratio));
        tools.add(new ConceptsAdapter.ToolModel("Magnification", android.R.drawable.ic_menu_add, R.id.nav_telescope_magnification));

        binding.rvTelescopeCalculations.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvTelescopeCalculations.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupLimits() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel("Resolving Power", android.R.drawable.ic_menu_zoom, R.id.nav_telescope_resolving_power));
        tools.add(new ConceptsAdapter.ToolModel("CCD Resolution", android.R.drawable.ic_menu_zoom, R.id.nav_ccd_resolution));

        binding.rvLimits.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvLimits.setAdapter(new ConceptsAdapter(tools));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}