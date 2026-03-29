package com.crystalshard.nightskytoolkit.ui.general;

import static android.content.Context.MODE_PRIVATE;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.crystalshard.nightskytoolkit.database.ZonesTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentVisualLimitingMagnitudeBinding;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.VisualLimitingMagnitude;
import com.crystalshard.units.Length;
import com.crystalshard.units.Temperature;
import com.crystalshard.tables.VisualLimitingMagnitudeData;
import android.widget.ArrayAdapter;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.utils.Utility;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class VisualLimitingMagnitudeFragment extends Fragment {

    public VisualLimitingMagnitudeFragment() {}
    private FragmentVisualLimitingMagnitudeBinding binding;
    Double latitude, longitude;
    Calendar currentDate = new GregorianCalendar();
    Double timezone = 0.0d;
    boolean useDMS;
    boolean useMetric;
    private static final String[] zones = ZonesTable.ZONES;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentVisualLimitingMagnitudeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        useDMS = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_dms", true);
        useMetric = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_metric", true);
        latitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);
        if (!useMetric) {
            binding.elevationUnit.setText("ft");
            binding.temperatureUnit.setText("ºF");
            binding.temperature.setText("70");
        } else{
            binding.temperatureUnit.setText("ºC");
            binding.elevationUnit.setText("m");
            binding.temperature.setText("20");
        }
        String timezoneIdfull = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getString("timezone", zones[28]); // 28 means UTC
        int index = timezoneIdfull.indexOf(',');
        String timezoneId = timezoneIdfull.substring(0, index);
        try {
            timezone = DateTime.getTimezone(timezoneId, currentDate.getTime());
        } catch (Exception ignored) {}

        binding.dateBtn.setText(Utility.dateTimeFormat.format(currentDate.getTime()));
        binding.dateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDateTimePickerDialog();
            }
        });

        binding.now.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentDate = new GregorianCalendar();
                binding.dateBtn.setText(Utility.dateTimeFormat.format(currentDate.getTime()));
            }
        });

        String[] experience = new String[] {getString(R.string.no_observation_experience), getString(R.string.very_little_experience), getString(R.string.little_experience), getString(R.string.some_experience), getString(R.string.below_average_experience), getString(R.string.average_experience), getString(R.string.above_average_experience), getString(R.string.very_experienced), getString(R.string.highly_experienced), getString(R.string.very_highly_experienced), getString(R.string.exceptionally_experienced)};
        ArrayAdapter<String> sadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, experience);
        sadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.observerExperience.setAdapter(sadapter);

        binding.calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate();
            }
        });
    }

    public void calculate() {
        double elevation = 0.0d;
        double temperature = 20.0d;
        double humidity = 40.0d;
        double snellenRatio = 1.0d;
        int observerAge = 20;
        int observerExperience = 0;
        double targetAltitude = 45.0d;
        double targetAzimuth = 180.0d;
        try {
            elevation = Double.parseDouble(binding.elevation.getText().toString());
            temperature = Double.parseDouble(binding.temperature.getText().toString());
            if (!useMetric) {
                elevation = Length.FeetToMeters(elevation);
                temperature = Temperature.FahrenheitToCelcius(temperature);
            }
            humidity = Double.parseDouble(binding.humidity.getText().toString());
            snellenRatio = Double.parseDouble(binding.snellenRatio.getText().toString());
            observerAge = Integer.parseInt(binding.observerAge.getText().toString());
            targetAltitude = Double.parseDouble(binding.targetAltitude.getText().toString());
            targetAzimuth = Double.parseDouble(binding.targetAzimuth.getText().toString());
            if (targetAltitude > 90.0){
                targetAltitude = 90.0;
                binding.targetAltitude.setText("90");
            } else if (targetAltitude  < 0.0){
                targetAltitude = 0.0;
                binding.targetAltitude.setText("0");
            }
            if (targetAzimuth > 360.0 || targetAzimuth < 0.0){
                targetAzimuth = 0.0;
                binding.targetAzimuth.setText("0");
            }
            observerExperience = (int) binding.observerExperience.getSelectedItemId();
        } catch (Exception e) {
            if(binding.elevation.getText().toString().trim().isEmpty()){
                binding.elevation.setText("0");
            } else if(binding.temperature.getText().toString().trim().isEmpty()){
                if(!useMetric){
                    binding.temperature.setText("70");
                } else{
                    binding.temperature.setText("20");
                }
            } else if(binding.humidity.getText().toString().trim().isEmpty()){
                binding.humidity.setText("0");
            } else if(binding.snellenRatio.getText().toString().trim().isEmpty()){
                binding.snellenRatio.setText("1");
            } else if(binding.observerAge.getText().toString().trim().isEmpty()){
                binding.observerAge.setText("20");
            } else if(binding.targetAltitude.getText().toString().trim().isEmpty()){
                binding.targetAltitude.setText("45");
            } else if(binding.targetAzimuth.getText().toString().trim().isEmpty()){
                binding.targetAzimuth.setText("180");
            }
        } finally {
            VisualLimitingMagnitudeData data = VisualLimitingMagnitude.getVisualLimitingMagnitude(this.longitude, this.latitude, elevation, this.timezone, DateTime.getUTCFromZoneTime(this.currentDate, this.timezone), snellenRatio, temperature, humidity, observerAge, observerExperience, targetAltitude, targetAzimuth);
            binding.limitingMagnitudeResult.setText(Utility.decimalLongFormat.format(data.limitingMagnitude)+ " +/- " + Utility.decimalLongFormat.format(data.magnitudeError));
            binding.totalSkyBrightnessResult.setText(Utility.decimalLongFormat.format(data.totalSkyBrightness) + " " + getResources().getString(R.string.nanolamberts) + "\n" + Utility.decimalLongFormat.format(data.totalSkyMagnitudePerArcsec) + " " + getResources().getString(R.string.vmagperarcsec));
            if (data.lunarSkyBrightness == VisualLimitingMagnitude.UNDEFINEDMAGNITUDE) {
                binding.lunarSkyBrightnessResult.setText("---\n---");
            } else {
                binding.lunarSkyBrightnessResult.setText(Utility.decimalLongFormat.format(data.lunarSkyBrightness) + " " + getResources().getString(R.string.nanolamberts) + "\n" + Utility.decimalLongFormat.format(data.lunarSkyMagnitudePerArcsec) + " " + getResources().getString(R.string.vmagperarcsec));
            }
            binding.extinctionCoefficientResult.setText(Utility.decimalLongFormat.format(data.extinctionCoeffient[2]) + getResources().getString(R.string.vmag_per_airmass));
            binding.extinctionResult.setText(Utility.decimalLongFormat.format(data.extinctionMagnitude[2]) + getResources().getString(R.string.vmag));
            if (data.sunHorPos.altitude < 0.0d) {
                binding.sunResult.setText("---\n---\n---\n---");
            } else if (this.useDMS) {
                binding.sunResult.setText(getResources().getString(R.string.alt) + ": " + data.sunHorPos.getAltitudeDMS().getString(2) + "\n" + getResources().getString(R.string.azim) + ": " + data.sunHorPos.getAzimuthDMS().getString(2) + "\n" + getResources().getString(R.string.elon) + ": " + new DMS(data.sunElongation).getString(2) + "\n" + getResources().getString(R.string.vmag) + ": " + Utility.decimalLongFormat.format(data.sunMagnitude));
            } else {
                binding.sunResult.setText(getResources().getString(R.string.alt) + ": " + Utility.decimalLongFormat.format(data.sunHorPos.altitude) + "°\n" + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(data.sunHorPos.azimuth) + "°\n" + getResources().getString(R.string.elon) + ": " + Utility.decimalLongFormat.format(data.sunElongation) + "°\n" + getResources().getString(R.string.vmag) + ": " + Utility.decimalLongFormat.format(data.sunMagnitude));
            }
            if (data.moonHorPos.altitude < 0.0d) {
                binding.moonResult.setText("---\n---\n---\n---\n---");
            } else if (this.useDMS) {
                binding.moonResult.setText(getResources().getString(R.string.alt) + ": " + data.moonHorPos.getAltitudeDMS().getString(2) + "\n" + getResources().getString(R.string.azim) + ": " + data.moonHorPos.getAzimuthDMS().getString(2) + "\n" + getResources().getString(R.string.phase) + ": " + Utility.decimalLongFormat.format(data.moonPhase * 100.0d) + "%\n" + getResources().getString(R.string.elon) + ": " + new DMS(data.moonElongation).getString(2) + "\n" + getResources().getString(R.string.vmag) + ": " + Utility.decimalLongFormat.format(data.moonMagnitude));
            } else {
                binding.moonResult.setText(getResources().getString(R.string.alt) + ": " + Utility.decimalLongFormat.format(data.moonHorPos.altitude) + "°\n" + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(data.moonHorPos.azimuth) + "°\n" + getResources().getString(R.string.phase) + ": " + Utility.decimalLongFormat.format(data.moonPhase * 100.0d) + "%\n" + getResources().getString(R.string.elon) + ": " + Utility.decimalLongFormat.format(data.moonElongation) + "°\n" + getResources().getString(R.string.vmag) + ": " + Utility.decimalLongFormat.format(data.moonMagnitude));
            }
        }

    }

    private void showDateTimePickerDialog() {
        // Get current date and time components
        binding.line.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.red));
        currentDate = DateTime.getUTCTime(currentDate);
        int year = currentDate.get(Calendar.YEAR);
        int month = currentDate.get(Calendar.MONTH);
        int day = currentDate.get(Calendar.DAY_OF_MONTH);
        int hour = currentDate.get(Calendar.HOUR_OF_DAY);
        int minute = currentDate.get(Calendar.MINUTE);

        // Create DatePickerDialog
        DatePickerDialog datePickerDialog = new DatePickerDialog(requireActivity(), (view, year1, month1, dayOfMonth) -> {
            // Update utcDate with selected date
            currentDate.set(Calendar.YEAR, year1);
            currentDate.set(Calendar.MONTH, month1);
            currentDate.set(Calendar.DAY_OF_MONTH, dayOfMonth);

            // Show TimePickerDialog after DatePickerDialog
            TimePickerDialog timePickerDialog = new TimePickerDialog(requireActivity(), (view1, hourOfDay, minute1) -> {
                // Update utcDate with selected time
                currentDate.set(Calendar.HOUR_OF_DAY, hourOfDay);
                currentDate.set(Calendar.MINUTE, minute1);

                binding.dateBtn.setText(Utility.dateTimeFormat.format(currentDate.getTime()));
                binding.line.setBackgroundColor(Color.parseColor(String.valueOf(R.color.black)));

            }, hour, minute, true);

            timePickerDialog.show();
        }, year, month, day);

        datePickerDialog.show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

        binding = null;
    }
}