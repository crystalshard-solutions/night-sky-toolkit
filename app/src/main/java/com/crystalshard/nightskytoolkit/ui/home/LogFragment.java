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
import com.crystalshard.nightskytoolkit.databinding.FragmentLogBinding;
import com.crystalshard.nightskytoolkit.ui.home.ConceptsAdapter;
import java.util.ArrayList;
import java.util.List;

public class LogFragment extends Fragment {

    private FragmentLogBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentLogBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupLogActions();
    }

    private void setupLogActions() {
        List<ConceptsAdapter.ToolModel> tools = new ArrayList<>();

        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_log_entry), android.R.drawable.ic_menu_add, R.id.nav_log_entry));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_view_log_entries), android.R.drawable.ic_menu_recent_history, R.id.nav_view_log_entries));
        tools.add(new ConceptsAdapter.ToolModel(getString(R.string.submenu_export_log), android.R.drawable.ic_menu_save, R.id.nav_export_log));

        binding.rvLogActions.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvLogActions.setAdapter(new ConceptsAdapter(tools));
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}