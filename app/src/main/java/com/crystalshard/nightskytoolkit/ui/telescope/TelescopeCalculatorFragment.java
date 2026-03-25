package com.crystalshard.nightskytoolkit.ui.telescope;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.ObservationLogContentProvider;
import com.crystalshard.nightskytoolkit.data.SpinnerElement;
import com.crystalshard.nightskytoolkit.database.OLEyepieceTable;
import com.crystalshard.nightskytoolkit.database.OLTelescopeTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentTelescopeCalculatorBinding;
import com.crystalshard.tables.Telescope;
import com.crystalshard.utils.Utility;

import java.util.ArrayList;

public class TelescopeCalculatorFragment extends Fragment {

    private FragmentTelescopeCalculatorBinding binding;

    public TelescopeCalculatorFragment() {}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentTelescopeCalculatorBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setupSpinners();
        binding.btnCalculate.setOnClickListener(v -> calculate());
    }

    private void setupSpinners() {
        ArrayList<SpinnerElement> telescopeList = fetchEquipment(ObservationLogContentProvider.TELESCOPE_ALL_URI);
        ArrayAdapter<SpinnerElement> telAdapter = new ArrayAdapter<>(requireContext(), R.layout.spinner_item_small, telescopeList);
        telAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerSavedTelescopes.setAdapter(telAdapter);

        binding.spinnerSavedTelescopes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                SpinnerElement element = (SpinnerElement) parent.getSelectedItem();
                if (element.getId() > 0) loadTelescopeData(element.getId());
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        ArrayList<SpinnerElement> eyepieceList = fetchEquipment(ObservationLogContentProvider.EYEPIECE_ALL_URI);
        ArrayAdapter<SpinnerElement> epAdapter = new ArrayAdapter<>(requireContext(), R.layout.spinner_item_small, eyepieceList);
        epAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerSavedEyepieces.setAdapter(epAdapter);

        binding.spinnerSavedEyepieces.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                SpinnerElement element = (SpinnerElement) parent.getSelectedItem();
                if (element.getId() > 0) loadEyepieceData(element.getId());
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private ArrayList<SpinnerElement> fetchEquipment(Uri uri) {
        ArrayList<SpinnerElement> list = new ArrayList<>();
        list.add(new SpinnerElement("Select saved...", 0));
        try (Cursor cursor = requireActivity().getContentResolver().query(uri, new String[]{"id", "name"}, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    list.add(new SpinnerElement(cursor.getString(1), cursor.getInt(0)));
                } while (cursor.moveToNext());
            }
        } catch (Exception ignored) {}
        return list;
    }

    private void loadTelescopeData(int id) {
        // CORREÇÃO: Usando withAppendedPath para evitar erro de tipos Uri + int
        Uri uri = Uri.withAppendedPath(ObservationLogContentProvider.TELESCOPE_FETCH_URI, String.valueOf(id));
        try (Cursor c = requireActivity().getContentResolver().query(uri, null, null, null, null)) {
            if (c != null && c.moveToFirst()) {
                binding.editAperture.setText(Utility.decimalLongFormat.format(c.getDouble(c.getColumnIndexOrThrow(OLTelescopeTable.COLUMN_APERTURE))));
                binding.editTelescopeFocalLength.setText(Utility.decimalLongFormat.format(c.getDouble(c.getColumnIndexOrThrow("focallength"))));
                calculate();
            }
        }
    }

    private void loadEyepieceData(int id) {
        // CORREÇÃO: Usando withAppendedPath
        Uri uri = Uri.withAppendedPath(ObservationLogContentProvider.EYEPIECE_FETCH_URI, String.valueOf(id));
        try (Cursor c = requireActivity().getContentResolver().query(uri, null, null, null, null)) {
            if (c != null && c.moveToFirst()) {
                binding.editEyepieceFocalLength.setText(Utility.decimalLongFormat.format(c.getDouble(c.getColumnIndexOrThrow("focallength"))));
                binding.editEyepieceAFOV.setText(Utility.decimalLongFormat.format(c.getDouble(c.getColumnIndexOrThrow(OLEyepieceTable.COLUMN_FIELDOFVIEW))));
                calculate();
            }
        }
    }

    private void calculate() {
        double aperture = parseDouble(binding.editAperture);
        double fratio = parseDouble(binding.editFRatio);
        double telFocal = parseDouble(binding.editTelescopeFocalLength);
        double epFocal = parseDouble(binding.editEyepieceFocalLength);
        double epAFOV = parseDouble(binding.editEyepieceAFOV);

        // Auto-complete de campos vazios baseado no triângulo óptico
        if (aperture > 0 && fratio > 0 && telFocal <= 0) {
            telFocal = Telescope.getFocalLen(fratio, aperture);
            binding.editTelescopeFocalLength.setText(Utility.decimalShortFormat.format(telFocal));
        } else if (fratio > 0 && telFocal > 0 && aperture <= 0) {
            aperture = Telescope.getAperture(fratio, telFocal);
            binding.editAperture.setText(Utility.decimalShortFormat.format(aperture));
        } else if (aperture > 0 && telFocal > 0 && fratio <= 0) {
            fratio = Telescope.getFRatio(telFocal, aperture);
            binding.editFRatio.setText(Utility.decimalShortFormat.format(fratio));
        }

        // Cálculos Ópticos
        double mag = (telFocal > 0 && epFocal > 0) ? Telescope.getMagnification(telFocal, epFocal) : -1;
        double fov = (mag > 0 && epAFOV > 0) ? Telescope.getFieldOfView(epAFOV, mag) : -1;
        double exit = (aperture > 0 && mag > 0) ? Telescope.getExitPupil(aperture, mag) : -1;
        double res = (aperture > 0) ? Telescope.getResolvingPower(aperture) : -1;
        double lim = (aperture > 0) ? Telescope.getLimitingMagnitude(aperture) : -1;

        updateResultViews(mag, fov, exit, res, lim);
    }

    private void updateResultViews(double mag, double fov, double exit, double res, double lim) {
        binding.layoutResults.txtMagnification.setText(mag > 0 ? Utility.decimalShortFormat.format(mag) + "x" : "---");
        binding.layoutResults.txtFOV.setText(fov > 0 ? Utility.decimalShortFormat.format(fov) + "°" : "---");
        binding.layoutResults.txtExitPupil.setText(exit > 0 ? Utility.decimalShortFormat.format(exit) + "mm" : "---");
        binding.layoutResults.txtResolvingPower.setText(res > 0 ? Utility.decimalShortFormat.format(res) + "\"" : "---");
        binding.layoutResults.txtLimitingMag.setText(lim > 0 ? Utility.decimalShortFormat.format(lim) : "---");

        // Alerta visual de perda de luz (Pupila > 7mm)
        binding.layoutResults.txtExitPupil.setTextColor(exit > 7.0 ? 0xFFEF5350 : 0xFFFFFFFF);
    }

    private double parseDouble(com.google.android.material.textfield.TextInputEditText edit) {
        String input = edit.getText().toString().replace(",", ".");
        try {
            return Double.parseDouble(input);
        } catch (Exception e) {
            return 0.0;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}