package com.crystalshard.nightskytoolkit.ui.coordinates;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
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
import com.crystalshard.nightskytoolkit.databinding.FragmentPrecessionBinding;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.EquatorialCoordinate;
import com.crystalshard.tables.HMS;
import com.crystalshard.tables.Precession;
import com.crystalshard.utils.Utility;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class PrecessionFragment extends Fragment {

    private FragmentPrecessionBinding binding;

    private Calendar fromEpochDate = new GregorianCalendar();
    private Calendar toEpochDate = new GregorianCalendar();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentPrecessionBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Define FromDate para J2000.0 (O Padrão Ouro Astronômico)
        fromEpochDate.set(Calendar.YEAR, 2000);
        fromEpochDate.set(Calendar.MONTH, Calendar.JANUARY);
        fromEpochDate.set(Calendar.DAY_OF_MONTH, 1);
        fromEpochDate.set(Calendar.HOUR_OF_DAY, 0);
        fromEpochDate.set(Calendar.MINUTE, 0);
        fromEpochDate.set(Calendar.SECOND, 0);

        updateDateTexts();

        binding.btnDateFrom.setOnClickListener(v -> showDateTimePicker(true));
        binding.btnDateTo.setOnClickListener(v -> showDateTimePicker(false));
        binding.btnCalculate.setOnClickListener(v -> calculate());
    }

    private void calculate() {
        hideKeyboard();
        try {
            double raDec = new HMS(
                    parseIntSafe(binding.inputRaH.getText().toString()),
                    parseIntSafe(binding.inputRaM.getText().toString()),
                    parseDoubleSafe(binding.inputRaS.getText().toString())
            ).getDecFormat();

            double decDec = new DMS(
                    parseIntSafe(binding.inputDecD.getText().toString()),
                    parseIntSafe(binding.inputDecM.getText().toString()),
                    parseDoubleSafe(binding.inputDecS.getText().toString())
            ).getDecFormat();

            // Biblioteca legada para calcular o deslocamento
            EquatorialCoordinate endingCoordinates = Precession.getPrecession(fromEpochDate, toEpochDate, raDec, decDec);

            binding.txtResRa.setText(endingCoordinates.getRightAscensionHMS().getString(2));
            binding.txtResDec.setText(endingCoordinates.getDeclinationDMS().getString(2));

        } catch (Exception e) {
            Toast.makeText(getContext(), R.string.enter_numeric_values, Toast.LENGTH_SHORT).show();
        }
    }

    private void showDateTimePicker(boolean isFromDate) {
        Calendar targetCal = isFromDate ? fromEpochDate : toEpochDate;

        DatePickerDialog datePicker = new DatePickerDialog(requireContext(), (view, y, m, d) -> {
            targetCal.set(Calendar.YEAR, y);
            targetCal.set(Calendar.MONTH, m);
            targetCal.set(Calendar.DAY_OF_MONTH, d);

            TimePickerDialog timePicker = new TimePickerDialog(requireContext(), (timeView, h, min) -> {
                targetCal.set(Calendar.HOUR_OF_DAY, h);
                targetCal.set(Calendar.MINUTE, min);
                updateDateTexts();
            }, targetCal.get(Calendar.HOUR_OF_DAY), targetCal.get(Calendar.MINUTE), true);
            timePicker.show();

        }, targetCal.get(Calendar.YEAR), targetCal.get(Calendar.MONTH), targetCal.get(Calendar.DAY_OF_MONTH));

        datePicker.show();
    }

    private void updateDateTexts() {
        binding.btnDateFrom.setText(Utility.dateTimeFormat.format(fromEpochDate.getTime()));
        binding.btnDateTo.setText(Utility.dateTimeFormat.format(toEpochDate.getTime()));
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