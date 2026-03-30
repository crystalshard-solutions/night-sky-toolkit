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
import com.crystalshard.nightskytoolkit.databinding.FragmentCalculatorsBinding;

import java.util.ArrayList;
import java.util.List;

public class CalculatorsFragment extends Fragment {

    private FragmentCalculatorsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCalculatorsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupConverting();
        setupDistance();
        setupProperties();

    }

    private void setupConverting() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_dms_decimal), android.R.drawable.ic_menu_sort_alphabetically, R.id.nav_dms_to_decimal));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_coordinate_conversion), android.R.drawable.ic_menu_rotate, R.id.nav_coordinate_conversion));

        binding.rvConverting.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvConverting.setAdapter(new ConceptsAdapter(tools));
    }
    private void setupDistance() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_angular_separation), android.R.drawable.ic_menu_sort_by_size, R.id.nav_angular_separation));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_precession), android.R.drawable.ic_menu_rotate, R.id.nav_precession));

        binding.rvDistance.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvDistance.setAdapter(new ConceptsAdapter(tools));
    }

    private void setupProperties() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_magnitude), android.R.drawable.ic_menu_send, R.id.nav_magnitude));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_cosmological_redshift), android.R.drawable.ic_menu_sort_by_size, R.id.nav_cosmological_redshift));

        binding.rvProperties.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvProperties.setAdapter(new ConceptsAdapter(tools));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}