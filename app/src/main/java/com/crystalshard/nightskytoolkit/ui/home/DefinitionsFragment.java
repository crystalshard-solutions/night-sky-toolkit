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
import com.crystalshard.nightskytoolkit.databinding.FragmentDefinitionsBinding;

public class DefinitionsFragment extends Fragment {

    private FragmentDefinitionsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDefinitionsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        NavController navController = Navigation.findNavController(view);

        // Grupo 1: Entender o Céu -> FragmentLogs
        binding.cardGroupLogs.setOnClickListener(v ->
                navController.navigate(R.id.action_nav_definitions_to_fragment_log));

        // Grupo 2: Preparar o Equipamento -> FragmentReferences
        binding.cardGroupReferences.setOnClickListener(v ->
                navController.navigate(R.id.action_nav_definitions_to_fragment_references));

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}