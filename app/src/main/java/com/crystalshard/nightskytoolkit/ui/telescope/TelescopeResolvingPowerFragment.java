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
import com.crystalshard.nightskytoolkit.databinding.FragmentTelescopeResolvingPowerBinding;
import com.crystalshard.tables.Telescope;
import com.crystalshard.utils.Utility;

public class TelescopeResolvingPowerFragment extends Fragment {

    private FragmentTelescopeResolvingPowerBinding binding;
    private String[] modes;

    public TelescopeResolvingPowerFragment() {}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentTelescopeResolvingPowerBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        modes = getResources().getStringArray(R.array.telescope_airydisc_types_array);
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

        // Padrão: Airy Disc Diameter (Posição 2)
        binding.spinnerCalcType.setSelection(2);
    }

    private void updateUI(String selectedMode) {
        binding.txtResultValue.setText("---");

        binding.layoutAperture.setVisibility(View.VISIBLE);
        binding.layoutWavelength.setVisibility(View.VISIBLE);
        binding.layoutAiryDisc.setVisibility(View.VISIBLE);

        if (selectedMode.equals(getString(R.string.find_aperture))) {
            binding.layoutAperture.setVisibility(View.GONE);
            binding.txtResultLabel.setText(R.string.aperture);
        } else if (selectedMode.equals(getString(R.string.find_wavelength))) {
            binding.layoutWavelength.setVisibility(View.GONE);
            binding.txtResultLabel.setText(R.string.wavelength);
        } else {
            binding.layoutAiryDisc.setVisibility(View.GONE);
            binding.txtResultLabel.setText(R.string.airydisc_diameter);
        }
    }

    private void calculate() {
        String currentMode = binding.spinnerCalcType.getSelectedItem().toString();

        try {
            double aperture = parseDouble(binding.editAperture);
            double wavelength = parseDouble(binding.editWavelength);
            double airyDiam = parseDouble(binding.editAiryDisc);

            double result = 0;
            String unit = "";

            if (currentMode.equals(getString(R.string.find_aperture))) {
                if (wavelength <= 0 || airyDiam <= 0) throw new Exception();
                result = Telescope.getApertureAiry(airyDiam, wavelength);
                unit = " mm";
            } else if (currentMode.equals(getString(R.string.find_wavelength))) {
                if (aperture <= 0 || airyDiam <= 0) throw new Exception();
                result = Telescope.getWavelengthAiry(airyDiam, aperture);
                unit = " nm";
            } else {
                if (aperture <= 0 || wavelength <= 0) throw new Exception();
                result = Telescope.getAiryDiam(aperture, wavelength);
                unit = "\"";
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