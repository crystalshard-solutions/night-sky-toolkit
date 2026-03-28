package com.crystalshard.nightskytoolkit.ui.coordinates;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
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
import com.crystalshard.nightskytoolkit.databinding.FragmentCoordinateConversionBinding;
import com.crystalshard.tables.Coordinate;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.Earth;
import com.crystalshard.tables.EclipticCoordinate;
import com.crystalshard.tables.EquatorialCoordinate;
import com.crystalshard.tables.GalacticCoordinate;
import com.crystalshard.tables.HMS;
import com.crystalshard.tables.HorizonCoordinate;
import com.crystalshard.utils.Utility;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

public class CoordinateConversionFragment extends Fragment {

    private FragmentCoordinateConversionBinding binding;

    // Nomes Exatos para as Comparações
    private final String STR_HOR = "Horizontal";
    private final String STR_EQU = "Equatorial";
    private final String STR_ECL = "Eclíptica";
    private final String STR_GAL = "Galáctica";

    private String fromType = STR_EQU;
    private String toType = STR_HOR;

    private Calendar selectedDate = new GregorianCalendar();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCoordinateConversionBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        SharedPreferences prefs = requireActivity().getSharedPreferences("user_info", Context.MODE_PRIVATE);
        binding.inputLat.setText(String.valueOf(prefs.getFloat("prefLastKnownLatitude", 0.0f)));
        binding.inputLon.setText(String.valueOf(prefs.getFloat("prefLastKnownLongitude", 0.0f)));

        updateDateText();
        setupSpinners();

        binding.btnDate.setOnClickListener(v -> showDateTimePicker());
        binding.btnCalculate.setOnClickListener(v -> calculate());
    }

    private void setupSpinners() {
        List<String> options = new ArrayList<>();
        options.add(STR_EQU);
        options.add(STR_HOR);
        options.add(STR_ECL);
        options.add(STR_GAL);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, options);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        binding.spinnerFrom.setAdapter(adapter);
        binding.spinnerTo.setAdapter(adapter);

        // Seleções Iniciais (Equatorial -> Horizontal)
        binding.spinnerFrom.setSelection(0);
        binding.spinnerTo.setSelection(1);

        AdapterView.OnItemSelectedListener listener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                fromType = binding.spinnerFrom.getSelectedItem().toString();
                toType = binding.spinnerTo.getSelectedItem().toString();
                updateLabelsAndVisibility();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        };

        binding.spinnerFrom.setOnItemSelectedListener(listener);
        binding.spinnerTo.setOnItemSelectedListener(listener);
    }

    private void updateLabelsAndVisibility() {
        if (fromType.equals(STR_HOR) || toType.equals(STR_HOR)) {
            binding.layoutContext.setVisibility(View.VISIBLE);
        } else {
            binding.layoutContext.setVisibility(View.GONE);
        }

        // Labels de Entrada (FROM) e Hints (h, m, s vs °, ', ")
        switch (fromType) {
            case STR_HOR:
                binding.lblVal1.setText("Altitude");
                binding.lblVal2.setText("Azimute");
                setHints("°", "'", "\"");
                break;
            case STR_EQU:
                binding.lblVal1.setText("Ascensão Reta");
                binding.lblVal2.setText("Declinação");
                setHints("h", "m", "s");
                break;
            case STR_ECL:
                binding.lblVal1.setText("Longitude Eclíp.");
                binding.lblVal2.setText("Latitude Eclíp.");
                setHints("°", "'", "\"");
                break;
            case STR_GAL:
                binding.lblVal1.setText("Longitude Gal. (L)");
                binding.lblVal2.setText("Latitude Gal. (B)");
                setHints("°", "'", "\"");
                break;
        }

        binding.lblResTarget.setText("Coordenadas " + toType);
        switch (toType) {
            case STR_HOR:
                binding.lblRes1.setText("Altitude");
                binding.lblRes2.setText("Azimute");
                break;
            case STR_EQU:
                binding.lblRes1.setText("Ascensão Reta");
                binding.lblRes2.setText("Declinação");
                break;
            case STR_ECL:
                binding.lblRes1.setText("Longitude Eclíp.");
                binding.lblRes2.setText("Latitude Eclíp.");
                break;
            case STR_GAL:
                binding.lblRes1.setText("Longitude Gal. (L)");
                binding.lblRes2.setText("Latitude Gal. (B)");
                break;
        }
    }

    private void setHints(String h1, String h2, String h3) {
        binding.inputVal1A.setHint(h1);
        binding.inputVal1B.setHint(h2);
        binding.inputVal1C.setHint(h3);
    }

    private void calculate() {
        hideKeyboard();
        try {
            // Converte a coordenada 1 (Val1 pode ser HMS se for Equatorial, senão é DMS)
            double val1Dec;
            if (fromType.equals(STR_EQU)) {
                val1Dec = new HMS(
                        parseIntSafe(binding.inputVal1A.getText().toString()),
                        parseIntSafe(binding.inputVal1B.getText().toString()),
                        parseDoubleSafe(binding.inputVal1C.getText().toString())
                ).getDecFormat();
            } else {
                val1Dec = new DMS(
                        parseIntSafe(binding.inputVal1A.getText().toString()),
                        parseIntSafe(binding.inputVal1B.getText().toString()),
                        parseDoubleSafe(binding.inputVal1C.getText().toString())
                ).getDecFormat();
            }

            // A coordenada 2 é SEMPRE DMS (Declinação, Azimute, Lat Eclíptica ou Lat Galáctica)
            double val2Dec = new DMS(
                    parseIntSafe(binding.inputVal2A.getText().toString()),
                    parseIntSafe(binding.inputVal2B.getText().toString()),
                    parseDoubleSafe(binding.inputVal2C.getText().toString())
            ).getDecFormat();

            double lat = 0, lon = 0;
            if (binding.layoutContext.getVisibility() == View.VISIBLE) {
                lat = Double.parseDouble(binding.inputLat.getText().toString());
                lon = Double.parseDouble(binding.inputLon.getText().toString());
            }

            EquatorialCoordinate workingEqu = new EquatorialCoordinate();

            switch (fromType) {
                case STR_EQU:
                    workingEqu.rightAscension = val1Dec;
                    workingEqu.declination = val2Dec;
                    break;
                case STR_HOR:
                    HorizonCoordinate fromHor = new HorizonCoordinate();
                    fromHor.altitude = val1Dec;
                    fromHor.azimuth = val2Dec;
                    workingEqu = Coordinate.convertHorToEqu(selectedDate, lon, lat, fromHor);
                    break;
                case STR_ECL:
                    EclipticCoordinate fromEcl = new EclipticCoordinate();
                    fromEcl.longitude = val1Dec;
                    fromEcl.latitude = val2Dec;
                    workingEqu = Coordinate.convertEclToEqu(Earth.getEclipticObliquity(selectedDate), fromEcl);
                    break;
                case STR_GAL:
                    GalacticCoordinate fromGal = new GalacticCoordinate();
                    fromGal.L = val1Dec;
                    fromGal.B = val2Dec;
                    workingEqu = Coordinate.convertGalToEqu(fromGal);
                    break;
            }

            switch (toType) {
                case STR_EQU:
                    binding.txtRes1.setText(new HMS(workingEqu.rightAscension).getString(2));
                    binding.txtRes2.setText(new DMS(workingEqu.declination).getString(2));
                    break;
                case STR_HOR:
                    HorizonCoordinate toHor = Coordinate.convertEquToHor(selectedDate, lon, lat, workingEqu);
                    binding.txtRes1.setText(toHor.getAltitudeDMS().getString(2));
                    binding.txtRes2.setText(toHor.getAzimuthDMS().getString(2));
                    break;
                case STR_ECL:
                    EclipticCoordinate toEcl = Coordinate.convertEquToEcl(Earth.getEclipticObliquity(selectedDate), workingEqu);
                    binding.txtRes1.setText(new DMS(toEcl.longitude).getString(2));
                    binding.txtRes2.setText(new DMS(toEcl.latitude).getString(2));
                    break;
                case STR_GAL:
                    GalacticCoordinate toGal = Coordinate.convertEquToGal(workingEqu);
                    binding.txtRes1.setText(new DMS(toGal.L).getString(2));
                    binding.txtRes2.setText(new DMS(toGal.B).getString(2));
                    break;
            }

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

    private void showDateTimePicker() {
        int year = selectedDate.get(Calendar.YEAR);
        int month = selectedDate.get(Calendar.MONTH);
        int day = selectedDate.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePicker = new DatePickerDialog(requireContext(), (view, y, m, d) -> {
            selectedDate.set(Calendar.YEAR, y);
            selectedDate.set(Calendar.MONTH, m);
            selectedDate.set(Calendar.DAY_OF_MONTH, d);

            int hour = selectedDate.get(Calendar.HOUR_OF_DAY);
            int minute = selectedDate.get(Calendar.MINUTE);

            TimePickerDialog timePicker = new TimePickerDialog(requireContext(), (timeView, h, min) -> {
                selectedDate.set(Calendar.HOUR_OF_DAY, h);
                selectedDate.set(Calendar.MINUTE, min);
                updateDateText();
            }, hour, minute, true);
            timePicker.show();

        }, year, month, day);
        datePicker.show();
    }

    private void updateDateText() {
        binding.btnDate.setText(Utility.dateTimeFormat.format(selectedDate.getTime()));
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