package com.crystalshard.nightskytoolkit.ui.coordinates;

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
import com.crystalshard.nightskytoolkit.databinding.FragmentDmsToDecimalBinding;
import com.crystalshard.tables.DMS;
import com.crystalshard.utils.Utility;

import java.util.ArrayList;
import java.util.List;

public class DmsToDecimalFragment extends Fragment {

    private FragmentDmsToDecimalBinding binding;
    private int currentMode = 0; // 0 = DMS -> Dec | 1 = Dec -> DMS

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentDmsToDecimalBinding.inflate(inflater, container, false);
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
        options.add("DMS -> Decimal");
        options.add("Decimal -> DMS");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, options);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerConversionType.setAdapter(adapter);

        binding.spinnerConversionType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                currentMode = position;
                binding.txtResult.setText(""); // Limpa resultado anterior

                if (position == 0) {
                    binding.layoutDmsInput.setVisibility(View.VISIBLE);
                    binding.layoutDecimalInput.setVisibility(View.GONE);
                } else {
                    binding.layoutDmsInput.setVisibility(View.GONE);
                    binding.layoutDecimalInput.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void calculate() {
        hideKeyboard();

        try {
            if (currentMode == 0) {
                // Modo: DMS para Decimal
                String degStr = binding.inputDeg.getText().toString().trim();
                String minStr = binding.inputMin.getText().toString().trim();
                String secStr = binding.inputSec.getText().toString().trim();

                if (degStr.isEmpty() && minStr.isEmpty() && secStr.isEmpty()) {
                    Toast.makeText(getContext(), R.string.enter_numeric_values, Toast.LENGTH_SHORT).show();
                    return;
                }

                int deg = degStr.isEmpty() ? 0 : Integer.parseInt(degStr);
                int min = minStr.isEmpty() ? 0 : Integer.parseInt(minStr);
                double sec = secStr.isEmpty() ? 0.0 : Double.parseDouble(secStr);

                DMS dms = new DMS(deg, min, sec);
                // Retorna o formato decimal limpo
                String result = Utility.decimalLongFormat.format(dms.getDecFormat()) + "°";
                binding.txtResult.setText(result);

            } else {
                // Modo: Decimal para DMS
                String decStr = binding.inputDecimal.getText().toString().trim();

                if (decStr.isEmpty()) {
                    Toast.makeText(getContext(), R.string.enter_numeric_values, Toast.LENGTH_SHORT).show();
                    return;
                }

                double dec = Double.parseDouble(decStr);
                DMS dms = new DMS(dec);

                // O método getString(2) da classe legada formata como XX° YY' ZZ.ZZ"
                binding.txtResult.setText(dms.getString(2));
            }
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), R.string.enter_numeric_values, Toast.LENGTH_SHORT).show();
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