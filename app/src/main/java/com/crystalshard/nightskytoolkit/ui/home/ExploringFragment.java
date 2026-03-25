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
import com.crystalshard.nightskytoolkit.databinding.FragmentExploringBinding;

public class ExploringFragment extends Fragment {

    private FragmentExploringBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentExploringBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        NavController navController = Navigation.findNavController(view);

        binding.cardGroupCatalogs.setOnClickListener(v ->
                navController.navigate(R.id.action_nav_exploring_to_fragment_catalog));

        binding.cardGroupCalculators.setOnClickListener(v ->
                navController.navigate(R.id.action_nav_exploring_to_fragment_calculators));

        binding.cardGroupAstroPhoto.setOnClickListener(v ->
                navController.navigate(R.id.action_nav_exploring_to_fragment_astro_photo));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}