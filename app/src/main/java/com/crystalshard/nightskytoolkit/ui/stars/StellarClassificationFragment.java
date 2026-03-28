package com.crystalshard.nightskytoolkit.ui.stars;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentStellarClassificationBinding;

import java.util.ArrayList;
import java.util.List;

public class StellarClassificationFragment extends Fragment {

    private FragmentStellarClassificationBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentStellarClassificationBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        List<StellarClassificationAdapter.StellarClassModel> items = new ArrayList<>();

        // O: Blue
        items.add(new StellarClassificationAdapter.StellarClassModel(
                "O", getString(R.string.blue), "&gt;33,000K", "&gt;16M<sub><small>☉</small></sub>", "&gt;6.6R<sub><small>☉</small></sub>", "&gt;30,000L<sub><small>☉</small></sub>", getString(R.string.weak)
        ));
        // B: Blue-White
        items.add(new StellarClassificationAdapter.StellarClassModel(
                "B", getString(R.string.bluewhite), "10,000-33,000K", "2.1-16M<sub><small>☉</small></sub>", "1.8-6.6R<sub><small>☉</small></sub>", "25-30,000L<sub><small>☉</small></sub>", getString(R.string.medium)
        ));
        // A: White
        items.add(new StellarClassificationAdapter.StellarClassModel(
                "A", getString(R.string.white), "7,500-10,000K", "1.4-2.1M<sub><small>☉</small></sub>", "1.4-1.8R<sub><small>☉</small></sub>", "5-25L<sub><small>☉</small></sub>", getString(R.string.strong)
        ));
        // F: Yellow-White
        items.add(new StellarClassificationAdapter.StellarClassModel(
                "F", getString(R.string.yellowwhite), "6,000-7,500K", "1.04-1.4M<sub><small>☉</small></sub>", "1.15-1.4R<sub><small>☉</small></sub>", "1.5-5L<sub><small>☉</small></sub>", getString(R.string.medium)
        ));
        // G: Yellow
        items.add(new StellarClassificationAdapter.StellarClassModel(
                "G", getString(R.string.yellow), "5,200-6,000K", "0.8-1.04M<sub><small>☉</small></sub>", "0.96-1.15R<sub><small>☉</small></sub>", "0.6-1.5L<sub><small>☉</small></sub>", getString(R.string.weak)
        ));
        // K: Orange
        items.add(new StellarClassificationAdapter.StellarClassModel(
                "K", getString(R.string.orange), "3,700-5,200K", "0.45-0.8M<sub><small>☉</small></sub>", "0.7-0.96R<sub><small>☉</small></sub>", "0.08-0.6L<sub><small>☉</small></sub>", getString(R.string.very_weak)
        ));
        // M: Red
        items.add(new StellarClassificationAdapter.StellarClassModel(
                "M", getString(R.string.red), "2,000-3,700K", "&lt;0.45M<sub><small>☉</small></sub>", "&lt;0.7R<sub><small>☉</small></sub>", "&lt;0.08L<sub><small>☉</small></sub>", getString(R.string.very_weak)
        ));
        // L: Red-Brown
        items.add(new StellarClassificationAdapter.StellarClassModel(
                "L", getString(R.string.redbrown), "1,300-2,000K", "-", "-", "-", getString(R.string.extr_weak)
        ));
        // T: Brown
        items.add(new StellarClassificationAdapter.StellarClassModel(
                "T", getString(R.string.brown), "700-1,300K", "-", "-", "-", getString(R.string.extr_weak)
        ));
        // Y: Dark Brown
        items.add(new StellarClassificationAdapter.StellarClassModel(
                "Y", getString(R.string.darkbrown), "&lt;700K", "-", "-", "-", getString(R.string.extr_weak)
        ));

        binding.rv.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rv.setAdapter(new StellarClassificationAdapter(items));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}