package com.crystalshard.nightskytoolkit.ui.astrophotography;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentMaxUntrackedExposureTimeBinding;
import com.crystalshard.tables.Astrophotography;
import com.crystalshard.tables.DMS;
import com.crystalshard.utils.Utility;

public class MaxUntrackedExposureTimeFragment extends Fragment {

    private FragmentMaxUntrackedExposureTimeBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentMaxUntrackedExposureTimeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.btnCalculate.setOnClickListener(v -> calculate());
    }

    private void calculate() {
        hideKeyboard();
        try {
            String focalLengthStr = binding.inputFocalLength.getText().toString();

            if (focalLengthStr.isEmpty()) {
                Toast.makeText(getContext(), R.string.enter_numeric_values, Toast.LENGTH_SHORT).show();
                return;
            }

            double focalLength = Double.parseDouble(focalLengthStr);

            // Obtém a Declinação e converte para decimal
            double declinationDec = new DMS(
                    parseIntSafe(binding.inputDecD.getText().toString()),
                    parseIntSafe(binding.inputDecM.getText().toString()),
                    parseDoubleSafe(binding.inputDecS.getText().toString())
            ).getDecFormat();

            // Cálculo através da biblioteca legada
            double maxTime = Astrophotography.getMaxUntrackedExposureTime(focalLength, declinationDec);

            // Exibe o tempo final em segundos
            binding.txtResult.setText(Utility.decimalLongFormat.format(maxTime) + "s");

        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), R.string.enter_numeric_values, Toast.LENGTH_SHORT).show();
        }
    }

    private int parseIntSafe(String val) {
        return val.isEmpty() ? 0 : Integer.parseInt(val);
    }

    private double parseDoubleSafe(String val) {
        return val.isEmpty() ? 0.0 : Double.parseDouble(val);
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