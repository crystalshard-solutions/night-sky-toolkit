package com.crystalshard.nightskytoolkit.ui.telescope;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentTelescopeFratioBinding;
import com.crystalshard.tables.Telescope;
import com.crystalshard.utils.Utility;

public class TelescopeFratioFragment extends Fragment {

    private FragmentTelescopeFratioBinding binding;
    private String[] modes;

    public TelescopeFratioFragment() {}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentTelescopeFratioBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        modes = getResources().getStringArray(R.array.telescope_fratio_types_array);
        setupSpinner();
        binding.btnCalculate.setOnClickListener(v -> calculate());
    }

    private void setupSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), R.layout.spinner_item_small, modes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerCalcType.setAdapter(adapter);

        binding.spinnerCalcType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateUI(modes[position]);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Padrão do legado: Iniciar na posição 2 (geralmente encontrar F-Ratio)
        binding.spinnerCalcType.setSelection(2);
    }

    private void updateUI(String selectedMode) {
        binding.txtResultValue.setText("---");

        // Mostra todos os campos para resetar o estado
        binding.layoutAperture.setVisibility(View.VISIBLE);
        binding.layoutFocalLength.setVisibility(View.VISIBLE);
        binding.layoutFRatio.setVisibility(View.VISIBLE);

        // Lógica do Legado: Esconde a incógnita
        if (selectedMode.equals(getString(R.string.find_aperture))) {
            binding.layoutAperture.setVisibility(View.GONE);
            binding.txtResultLabel.setText(R.string.aperture);
        } else if (selectedMode.equals(getString(R.string.find_focal_length))) {
            binding.layoutFocalLength.setVisibility(View.GONE);
            binding.txtResultLabel.setText(R.string.focallength);
        } else {
            // Caso padrão: Encontrar Razão Focal (F-Ratio)
            binding.layoutFRatio.setVisibility(View.GONE);
            binding.txtResultLabel.setText(R.string.fratio);
        }
    }

    private void calculate() {
        String currentMode = binding.spinnerCalcType.getSelectedItem().toString();

        try {
            double aperture = parseDouble(binding.editAperture);
            double focalLength = parseDouble(binding.editFocalLength);
            double fratio = parseDouble(binding.editFRatio);

            double result;
            String unit = "";

            if (currentMode.equals(getString(R.string.find_aperture))) {
                // Aperture = Focal / F-Ratio
                if (focalLength <= 0 || fratio <= 0) throw new Exception();
                result = Telescope.getAperture(fratio, focalLength);
                unit = " mm";
            } else if (currentMode.equals(getString(R.string.find_focal_length))) {
                // Focal = Aperture * F-Ratio
                if (aperture <= 0 || fratio <= 0) throw new Exception();
                result = Telescope.getFocalLen(fratio, aperture);
                unit = " mm";
            } else {
                // F-Ratio = Focal / Aperture
                if (aperture <= 0 || focalLength <= 0) throw new Exception();
                result = Telescope.getFRatio(focalLength, aperture);
            }

            binding.txtResultValue.setText(Utility.decimalShortFormat.format(result) + unit);

        } catch (Exception e) {
            Toast.makeText(requireContext(), R.string.enter_numeric_values_all_values, Toast.LENGTH_SHORT).show();
        }
    }

    private double parseDouble(com.google.android.material.textfield.TextInputEditText edit) {
        String s = edit.getText().toString().trim().replace(",", ".");
        if (s.isEmpty()) return 0;
        try {
            return Double.parseDouble(s);
        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}