package com.crystalshard.nightskytoolkit.ui.deep_sky;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentCosmologicalRedshiftBinding;
import com.crystalshard.units.Length;
import com.crystalshard.tables.Constant;
import com.crystalshard.tables.General;
import com.crystalshard.tables.MathExt;
import com.crystalshard.utils.Utility;

import java.util.ArrayList;
import java.util.List;

public class CosmologicalRedshiftFragment extends Fragment {

    private FragmentCosmologicalRedshiftBinding binding;
    private int currentMode = 0; // 0 = Pelo Comprimento de Onda, 1 = Pelo Valor do Redshift
    private boolean useMetric;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCosmologicalRedshiftBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        SharedPreferences prefs = requireActivity().getSharedPreferences("user_info", Context.MODE_PRIVATE);
        useMetric = prefs.getBoolean("prefUseMetric", true);

        setupSpinner();

        binding.btnCalculate.setOnClickListener(v -> calculate());
    }

    private void setupSpinner() {
        List<String> options = new ArrayList<>();
        options.add("Encontrar Redshift por Comprimento de Onda");
        options.add("Encontrar Distância por Valor de Redshift");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, options);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerCalcType.setAdapter(adapter);

        binding.spinnerCalcType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                currentMode = position;
                updateVisibility();
                clearResults();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void updateVisibility() {
        if (currentMode == 0) { // Por Comprimento de Onda
            binding.layoutWavelengthInput.setVisibility(View.VISIBLE);
            binding.layoutRedshiftInput.setVisibility(View.GONE);
            binding.resBoxRedshift.setVisibility(View.VISIBLE);
        } else { // Pelo Redshift
            binding.layoutWavelengthInput.setVisibility(View.GONE);
            binding.layoutRedshiftInput.setVisibility(View.VISIBLE);
            binding.resBoxRedshift.setVisibility(View.INVISIBLE); // Mantém o layout alinhado
        }
    }

    private void clearResults() {
        binding.txtResRedshift.setText("---");
        binding.txtResDistance.setText("---");
        binding.txtResVelocity.setText("---");
        binding.txtResHubble.setText("---");
    }

    private void calculate() {
        hideKeyboard();
        try {
            double redshift = 0.0;

            if (currentMode == 0) {
                double originalWavelength = Double.parseDouble(binding.inputStandardWave.getText().toString());
                double observedWavelength = Double.parseDouble(binding.inputObservedWave.getText().toString());
                redshift = General.getRedshift(originalWavelength, observedWavelength);

                binding.txtResRedshift.setText(Utility.decimalLongFormat.format(redshift));
            } else {
                redshift = Double.parseDouble(binding.inputRedshift.getText().toString());
            }

            if (redshift > 0.0) {
                double distance = General.getHubbleDistance(redshift);
                double velocity = General.getSpecialRelativisticRedshiftVelocity(redshift);

                binding.txtResDistance.setText(Utility.decimalLongFormat.format(MathExt.roundToSignificantFigures(distance, 2)) + " Mpc");

                if (useMetric) {
                    binding.txtResVelocity.setText(Utility.decimalLongFormat.format(Length.MetersToKM(MathExt.roundToSignificantFigures(velocity, 4))) + " km/s");
                    binding.txtResHubble.setText(Utility.decimalLongFormat.format(Length.MetersToKM(Constant.HUBBLE_CONSTANT)) + " km/s/Mpc");
                } else {
                    binding.txtResVelocity.setText(Utility.decimalLongFormat.format(Length.MetersToMiles(MathExt.roundToSignificantFigures(velocity, 4))) + " mi/s");
                    binding.txtResHubble.setText(Utility.decimalLongFormat.format(Length.MetersToMiles(Constant.HUBBLE_CONSTANT)) + " mi/s/Mpc");
                }
            } else {
                Toast.makeText(getContext(), "Redshift inválido. Deve ser maior que 0.", Toast.LENGTH_SHORT).show();
                clearResults();
            }

        } catch (Exception e) {
            Toast.makeText(getContext(), R.string.enter_numeric_values, Toast.LENGTH_SHORT).show();
            clearResults();
        }
    }

    private void hideKeyboard() {
        View view = requireActivity().getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) requireActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}