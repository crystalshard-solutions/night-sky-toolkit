package com.crystalshard.nightskytoolkit.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentToolsBinding;

public class ToolsFragment extends Fragment {

    private FragmentToolsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentToolsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        NavController navController = Navigation.findNavController(view);

        // Grupo 1: Entender o Céu -> FragmentConcepts
        binding.cardGroupConcepts.setOnClickListener(v ->
                navController.navigate(R.id.action_nav_tools_to_fragment_concepts));

        // Grupo 2: Preparar o Equipamento -> FragmentOptics
        binding.cardGroupOptics.setOnClickListener(v ->
                navController.navigate(R.id.action_nav_tools_to_fragment_optics));

        // Grupo 3: No Campo -> FragmentNavigation
        binding.cardGroupField.setOnClickListener(v ->
                navController.navigate(R.id.action_nav_tools_to_fragment_navigation));

        // Grupo 4: Astrofotografia -> FragmentAstroPhoto
        binding.cardGroupPhoto.setOnClickListener(v ->
                navController.navigate(R.id.action_nav_tools_to_fragment_astro_photo));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}