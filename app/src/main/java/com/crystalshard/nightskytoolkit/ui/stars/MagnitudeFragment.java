package com.crystalshard.nightskytoolkit.ui.stars;

import android.content.Context;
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
import com.crystalshard.nightskytoolkit.databinding.FragmentMagnitudeBinding;
import com.crystalshard.tables.Magnitude;
import com.crystalshard.utils.Utility;

import java.util.ArrayList;
import java.util.List;

public class MagnitudeFragment extends Fragment {

    private FragmentMagnitudeBinding binding;
    private int currentMode = 2; // Default: Encontrar Magnitude Absoluta

    // Tipos de cálculo
    private static final int FIND_VISUAL_MAG = 0;
    private static final int FIND_DISTANCE = 1;
    private static final int FIND_ABS_MAG = 2;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentMagnitudeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupSpinner();

        binding.btnCalculate.setOnClickListener(v -> calculate());
    }

    private void setupSpinner() {
        List<String> options = new ArrayList<>();
        options.add("Encontrar Magnitude Visual");
        options.add("Encontrar Distância");
        options.add("Encontrar Magnitude Absoluta");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, options);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerCalcType.setAdapter(adapter);

        // Seleciona o modo padrão
        binding.spinnerCalcType.setSelection(FIND_ABS_MAG);

        binding.spinnerCalcType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                currentMode = position;
                updateVisibilityAndLabels();
                binding.txtResult.setText(""); // Limpa resultado anterior
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void updateVisibilityAndLabels() {
        // Reseta visibilidade
        binding.layoutVisMag.setVisibility(View.VISIBLE);
        binding.layoutDistance.setVisibility(View.VISIBLE);
        binding.layoutAbsMag.setVisibility(View.VISIBLE);

        // Oculta o campo que será calculado e atualiza o rótulo de resultado
        switch (currentMode) {
            case FIND_VISUAL_MAG:
                binding.layoutVisMag.setVisibility(View.GONE);
                binding.lblResultTarget.setText("Magnitude Visual (m)");
                break;
            case FIND_DISTANCE:
                binding.layoutDistance.setVisibility(View.GONE);
                binding.lblResultTarget.setText("Distância (Anos-luz)");
                break;
            case FIND_ABS_MAG:
                binding.layoutAbsMag.setVisibility(View.GONE);
                binding.lblResultTarget.setText("Magnitude Absoluta (M)");
                break;
        }
    }

    private void calculate() {
        hideKeyboard();
        try {
            double visMag = 0, distance = 0, absMag = 0;

            // Extrai apenas os valores visíveis necessários
            if (currentMode != FIND_VISUAL_MAG) {
                visMag = Double.parseDouble(binding.inputVisMag.getText().toString());
            }
            if (currentMode != FIND_DISTANCE) {
                distance = Double.parseDouble(binding.inputDistance.getText().toString());
            }
            if (currentMode != FIND_ABS_MAG) {
                absMag = Double.parseDouble(binding.inputAbsMag.getText().toString());
            }

            // Executa o cálculo apropriado usando a UraniaLib
            double result = 0.0;
            String unit = "";

            switch (currentMode) {
                case FIND_VISUAL_MAG:
                    result = Magnitude.getVisualMag(distance, absMag);
                    break;
                case FIND_DISTANCE:
                    result = Magnitude.getDistance(visMag, absMag);
                    unit = " AL"; // Anos-luz
                    break;
                case FIND_ABS_MAG:
                    result = Magnitude.getAbsoluteMag(distance, visMag);
                    break;
            }

            binding.txtResult.setText(Utility.decimalLongFormat.format(result) + unit);

        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Por favor, preencha todos os campos corretamente.", Toast.LENGTH_SHORT).show();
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