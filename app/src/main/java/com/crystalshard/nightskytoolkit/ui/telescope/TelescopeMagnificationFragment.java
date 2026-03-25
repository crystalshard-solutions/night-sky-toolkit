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
import com.crystalshard.nightskytoolkit.databinding.FragmentTelescopeMagnificationBinding;
import com.crystalshard.tables.Telescope;
import com.crystalshard.utils.Utility;

public class TelescopeMagnificationFragment extends Fragment {

    private FragmentTelescopeMagnificationBinding binding;
    private String[] modes;

    public TelescopeMagnificationFragment() {}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentTelescopeMagnificationBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        modes = getResources().getStringArray(R.array.telescope_magnification_types_array);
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

        // Padrão: Find Magnification (Posição 0)
        binding.spinnerCalcType.setSelection(0);
    }

    private void updateUI(String selectedMode) {
        binding.txtResultValue.setText("---");

        // Reseta visibilidade
        binding.layoutTelescopeFocal.setVisibility(View.VISIBLE);
        binding.layoutEyepieceFocal.setVisibility(View.VISIBLE);
        binding.layoutMagnification.setVisibility(View.VISIBLE);

        if (selectedMode.equals(getString(R.string.find_magnification))) {
            binding.layoutMagnification.setVisibility(View.GONE);
            binding.txtResultLabel.setText(R.string.magnification);
        } else if (selectedMode.equals(getString(R.string.find_telescope_focal_length))) {
            binding.layoutTelescopeFocal.setVisibility(View.GONE);
            binding.txtResultLabel.setText(R.string.telescope_focal_length);
        } else if (selectedMode.equals(getString(R.string.find_eyepiece_focal_length))) {
            binding.layoutEyepieceFocal.setVisibility(View.GONE);
            binding.txtResultLabel.setText(R.string.eyepiece_focal_length);
        }
    }

    private void calculate() {
        String currentMode = binding.spinnerCalcType.getSelectedItem().toString();

        try {
            double telFocal = parseDouble(binding.editTelescopeFocal);
            double epFocal = parseDouble(binding.editEyepieceFocal);
            double mag = parseDouble(binding.editMagnification);

            double result = 0;
            String unit = "";

            if (currentMode.equals(getString(R.string.find_magnification))) {
                if (telFocal <= 0 || epFocal <= 0) throw new Exception();
                result = Telescope.getMagnification(telFocal, epFocal);
                unit = "X";
            } else if (currentMode.equals(getString(R.string.find_telescope_focal_length))) {
                if (epFocal <= 0 || mag <= 0) throw new Exception();
                result = Telescope.getTeleFocalLenMag(epFocal, mag);
                unit = " mm";
            } else if (currentMode.equals(getString(R.string.find_eyepiece_focal_length))) {
                if (telFocal <= 0 || mag <= 0) throw new Exception();
                result = Telescope.getEPFocalLenMag(telFocal, mag);
                unit = " mm";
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