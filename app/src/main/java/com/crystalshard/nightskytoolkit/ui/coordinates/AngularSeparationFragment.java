package com.crystalshard.nightskytoolkit.ui.coordinates;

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
import com.crystalshard.nightskytoolkit.databinding.FragmentAngularSeparationBinding;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.General;
import com.crystalshard.tables.HMS;

public class AngularSeparationFragment extends Fragment {

    private FragmentAngularSeparationBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAngularSeparationBinding.inflate(inflater, container, false);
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
            // Objeto 1: Ascensão Reta (Horas) e Declinação (Graus) -> Ambos convertidos para Graus Decimais
            double firstRA = new HMS(
                    parseIntSafe(binding.obj1RaH.getText().toString()),
                    parseIntSafe(binding.obj1RaM.getText().toString()),
                    parseDoubleSafe(binding.obj1RaS.getText().toString())
            ).getDecFormat();

            double firstDecl = new DMS(
                    parseIntSafe(binding.obj1DecD.getText().toString()),
                    parseIntSafe(binding.obj1DecM.getText().toString()),
                    parseDoubleSafe(binding.obj1DecS.getText().toString())
            ).getDecFormat();

            // Objeto 2: Ascensão Reta (Horas) e Declinação (Graus) -> Ambos convertidos para Graus Decimais
            double secondRA = new HMS(
                    parseIntSafe(binding.obj2RaH.getText().toString()),
                    parseIntSafe(binding.obj2RaM.getText().toString()),
                    parseDoubleSafe(binding.obj2RaS.getText().toString())
            ).getDecFormat();

            double secondDecl = new DMS(
                    parseIntSafe(binding.obj2DecD.getText().toString()),
                    parseIntSafe(binding.obj2DecM.getText().toString()),
                    parseDoubleSafe(binding.obj2DecS.getText().toString())
            ).getDecFormat();

            // Cálculo usando biblioteca tables
            double separationDec = General.getAngularSeparation(firstRA, firstDecl, secondRA, secondDecl);
            DMS angularSeparation = new DMS(separationDec);

            // Exibição Limpa
            binding.txtResult.setText(angularSeparation.getString(2));

        } catch (Exception e) {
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