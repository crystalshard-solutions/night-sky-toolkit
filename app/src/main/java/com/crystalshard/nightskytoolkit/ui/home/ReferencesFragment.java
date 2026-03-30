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
import com.crystalshard.nightskytoolkit.databinding.FragmentReferencesBinding;
import com.crystalshard.nightskytoolkit.ui.home.ConceptsAdapter;
import java.util.ArrayList;
import java.util.List;

public class ReferencesFragment extends Fragment {

    private FragmentReferencesBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentReferencesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupReferencesActions();
    }

    private void setupReferencesActions() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();

        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_glossary), android.R.drawable.ic_menu_add, R.id.nav_glossary));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_astronomical_symbols), android.R.drawable.ic_menu_recent_history, R.id.nav_astronomical_symbols));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_astronomical_constants), android.R.drawable.ic_menu_save, R.id.nav_astronomical_constants));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_si_units), android.R.drawable.ic_menu_save, R.id.nav_si_units));

        binding.rvReferencesActions.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvReferencesActions.setAdapter(new ConceptsAdapter(tools));
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}