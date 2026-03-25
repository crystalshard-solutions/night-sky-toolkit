package com.crystalshard.nightskytoolkit.ui.coordinates;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentAtmosphericExtinctionBinding;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.Earth;
import com.crystalshard.utils.Utility;

public class AtmosphericExtinctionFragment extends Fragment {

    private FragmentAtmosphericExtinctionBinding binding;
    private boolean useDMS = false;

    public AtmosphericExtinctionFragment() {}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAtmosphericExtinctionBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Carrega preferência de formato
        useDMS = requireActivity().getSharedPreferences("app_preferences", Context.MODE_PRIVATE)
                .getBoolean("use_dms", false);

        setupUI();
        binding.btnCalculate.setOnClickListener(v -> calculate());
    }

    private void setupUI() {
        if (useDMS) {
            binding.layoutAltDecimal.setVisibility(View.GONE);
            binding.layoutAltDMS.setVisibility(View.VISIBLE);
        } else {
            binding.layoutAltDecimal.setVisibility(View.VISIBLE);
            binding.layoutAltDMS.setVisibility(View.GONE);
        }
    }

    private void calculate() {
        double altitude;
        double originalMag;

        try {
            originalMag = parseDouble(binding.editMagnitude.getText().toString());

            if (useDMS) {
                int deg = (int) parseDouble(binding.editDeg.getText().toString());
                int min = (int) parseDouble(binding.editMin.getText().toString());
                double sec = parseDouble(binding.editSec.getText().toString());
                altitude = new DMS(deg, min, sec).getDecFormat();
            } else {
                altitude = parseDouble(binding.editAltDecimal.getText().toString());
            }

            // Validação técnica: Abaixo de 5 graus a extinção é extrema e imprecisa
            if (altitude > 90.0 || altitude < 5.0) {
                Toast.makeText(getContext(), "Altitude must be between 5° and 90°", Toast.LENGTH_SHORT).show();
                return;
            }

            // O cálculo da UraniaLib usa Distância Zenital (90 - Altitude)
            double zenithDistance = 90.0 - altitude;
            double extinction = Earth.getAtmosphericExtinctionMagnitudes(zenithDistance);

            binding.txtExtinctionValue.setText("+" + Utility.decimalShortFormat.format(extinction));
            binding.txtFinalMag.setText(Utility.decimalShortFormat.format(extinction + originalMag));

        } catch (Exception e) {
            Toast.makeText(getContext(), R.string.enter_numeric_values_all_values, Toast.LENGTH_SHORT).show();
        }
    }

    private double parseDouble(String s) {
        if (s == null || s.trim().isEmpty()) return 0;
        return Double.parseDouble(s.replace(",", "."));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}