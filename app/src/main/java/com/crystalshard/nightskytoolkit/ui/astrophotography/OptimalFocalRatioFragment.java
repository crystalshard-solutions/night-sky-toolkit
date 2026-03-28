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
import com.crystalshard.nightskytoolkit.databinding.FragmentOptimalFocalRatioBinding;
import com.crystalshard.tables.Astrophotography;
import com.crystalshard.utils.Utility;

public class OptimalFocalRatioFragment extends Fragment {

    private FragmentOptimalFocalRatioBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentOptimalFocalRatioBinding.inflate(inflater, container, false);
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
            String pixelSizeStr = binding.inputPixelSize.getText().toString();
            String wavelengthStr = binding.inputWavelength.getText().toString();

            if (pixelSizeStr.isEmpty() || wavelengthStr.isEmpty()) {
                Toast.makeText(getContext(), R.string.enter_numeric_values, Toast.LENGTH_SHORT).show();
                return;
            }

            double pixelSize = Double.parseDouble(pixelSizeStr);
            double wavelength = Double.parseDouble(wavelengthStr);

            // Calcula a Razão Focal Ideal usando a biblioteca legada
            double optimalRatio = Astrophotography.getCCDOptimalFRatio(pixelSize, wavelength);

            // Exibe o resultado formatado
            binding.txtResult.setText("f/" + Utility.decimalShortFormat.format(optimalRatio));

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