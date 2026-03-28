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
import com.crystalshard.nightskytoolkit.databinding.FragmentExposureTimeBinding;
import com.crystalshard.tables.Astrophotography;
import com.crystalshard.utils.Utility;

public class ExposureTimeFragment extends Fragment {

    private FragmentExposureTimeBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentExposureTimeBinding.inflate(inflater, container, false);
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
            String origTimeStr = binding.inputOriginalTime.getText().toString();
            String origRatioStr = binding.inputOriginalRatio.getText().toString();
            String newRatioStr = binding.inputNewRatio.getText().toString();

            if (origTimeStr.isEmpty() || origRatioStr.isEmpty() || newRatioStr.isEmpty()) {
                Toast.makeText(getContext(), R.string.enter_numeric_values, Toast.LENGTH_SHORT).show();
                return;
            }

            double origTime = Double.parseDouble(origTimeStr);
            double origRatio = Double.parseDouble(origRatioStr);
            double newRatio = Double.parseDouble(newRatioStr);

            // Operação via UraniaLib
            double newTime = Astrophotography.getNewExposureTime(origTime, origRatio, newRatio);

            // Formatação do resultado com "s" de segundos
            binding.txtResult.setText(Utility.decimalShortFormat.format(newTime) + "s");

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