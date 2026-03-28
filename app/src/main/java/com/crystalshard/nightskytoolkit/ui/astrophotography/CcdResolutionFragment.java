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
import com.crystalshard.nightskytoolkit.databinding.FragmentCcdResolutionBinding;
import com.crystalshard.tables.Astrophotography;
import com.crystalshard.utils.Utility;

public class CcdResolutionFragment extends Fragment {

    private FragmentCcdResolutionBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCcdResolutionBinding.inflate(inflater, container, false);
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
            String focalLengthStr = binding.inputFocalLength.getText().toString();

            if (pixelSizeStr.isEmpty() || focalLengthStr.isEmpty()) {
                Toast.makeText(getContext(), "Tamanho do pixel e distância focal são obrigatórios.", Toast.LENGTH_SHORT).show();
                return;
            }

            double pixelSize = Double.parseDouble(pixelSizeStr);
            double focalLength = Double.parseDouble(focalLengthStr);

            String ccdWidthStr = binding.inputCcdWidth.getText().toString();
            String ccdHeightStr = binding.inputCcdHeight.getText().toString();

            double ccdWidth = ccdWidthStr.isEmpty() ? 0.0 : Double.parseDouble(ccdWidthStr);
            double ccdHeight = ccdHeightStr.isEmpty() ? 0.0 : Double.parseDouble(ccdHeightStr);

            // Calcula a resolução usando a biblioteca legada
            double resolution = Astrophotography.getCCDResolution(pixelSize, focalLength);

            binding.txtResScale.setText(Utility.decimalShortFormat.format(resolution) + "\"/pixel");

            // Calcula o FOV apenas se a resolução do sensor foi informada
            if (ccdWidth > 0.0 && ccdHeight > 0.0) {
                double widthFOV = resolution * ccdWidth;
                double heightFOV = resolution * ccdHeight;
                binding.txtResFov.setText(Utility.decimalShortFormat.format(widthFOV) + "\" x " + Utility.decimalShortFormat.format(heightFOV) + "\"");
            } else {
                binding.txtResFov.setText("---");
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