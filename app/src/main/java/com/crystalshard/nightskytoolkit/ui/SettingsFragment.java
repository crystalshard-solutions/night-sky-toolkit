package com.crystalshard.nightskytoolkit.ui;

import static android.content.Context.MODE_PRIVATE;
import static androidx.core.content.ContextCompat.checkSelfPermission;
import android.content.pm.PackageManager;
import android.Manifest;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.database.ZonesTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentSettingsBinding;
import com.crystalshard.utils.Utility;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import java.util.Arrays;
import java.util.Locale;
import java.util.TimeZone;

public class SettingsFragment extends Fragment {

    public SettingsFragment(){

    }
    private FragmentSettingsBinding binding;
    private FusedLocationProviderClient fusedLocationProviderClient;

    public Double latitude;
    public Double longitude;

    private static final String[] language_options = {"Default", "English", "Português"};
    private static final String[] language_codes = {"default", "en", "br"};

    private static final String[] zones = ZonesTable.ZONES;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentSettingsBinding.inflate(inflater, container, false);
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(requireActivity());
        latitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);

        boolean isGPSGranted = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("location_permission_granted", false);
        binding.location.setChecked(isGPSGranted);
        binding.latitudenum.setEnabled(!isGPSGranted);
        binding.longitudenum.setEnabled(!isGPSGranted);
        binding.latitudenum.setText(String.valueOf(latitude));
        binding.longitudenum.setText(String.valueOf(longitude));

        boolean useDMS = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_dms", true);
        binding.dms.setChecked(useDMS);

        boolean useMetric = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_metric", true);
        binding.metric.setChecked(useMetric);

        ArrayAdapter<String> sadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, zones);
        sadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.timezonenum.setAdapter(sadapter);
        String initial_zone = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getString("timezone", zones[28]); // 28 means UTC
        binding.timezonenum.setSelection(Arrays.asList(zones).indexOf(initial_zone));
        binding.timezonenum.setEnabled(!isGPSGranted);

        ArrayAdapter<String> langAdapter = new ArrayAdapter<>(requireActivity(), R.layout.spinner_item, language_options);
        langAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.languageSpinner.setAdapter(langAdapter);

        String currentLang = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE)
                .getString("language_code", "default");
        binding.languageSpinner.setSelection(Arrays.asList(language_codes).indexOf(currentLang));

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.location.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                if (checkSelfPermission(requireActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && checkSelfPermission(requireActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                    Toast.makeText(requireActivity(), getString(R.string.location_not_granted), Toast.LENGTH_LONG).show();
                    binding.location.setChecked(false);
                    requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("location_permission_granted", false).apply();
                } else {
                    getLocation();
                    binding.latitudenum.setEnabled(false);
                    binding.longitudenum.setEnabled(false);
                    binding.timezonenum.setEnabled(false);
                    requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("location_permission_granted", true).apply();
                }
            } else {
                requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("location_permission_granted", false).apply();
                binding.latitudenum.setText("0.0");
                binding.longitudenum.setText("0.0");
                requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).edit().putFloat("prefLastKnownLatitude", 0.0F).apply();
                requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).edit().putFloat("prefLastKnownLongitude", 0.0F).apply();
                Toast.makeText(requireActivity(), getString(R.string.location_disabled), Toast.LENGTH_LONG).show();
                binding.latitudenum.setEnabled(true);
                binding.longitudenum.setEnabled(true);
                binding.timezonenum.setEnabled(true);
            }
        });

        binding.dms.setOnCheckedChangeListener(((buttonView, isChecked) -> {
            if (isChecked) {
                requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("use_dms", true).apply();
            } else {
                requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("use_dms", false).apply();
            }
        }));

        binding.timezonenum.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).edit().putString("timezone", zones[position]).apply();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        binding.metric.setOnCheckedChangeListener(((buttonView, isChecked) -> {
            if (isChecked) {
                requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("use_metric", true).apply();
            } else {
                requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("use_metric", false).apply();
            }
        }));

        binding.languageSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedCode = language_codes[position];
                String savedCode = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE)
                        .getString("language_code", "default");

                if (!selectedCode.equals(savedCode)) {
                    applyLanguage(selectedCode);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

    }

    private void applyLanguage(String langCode) {
        requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE)
                .edit().putString("language_code", langCode).apply();

        if (langCode.equals("default")) {
            // Volta para o idioma do sistema
            androidx.appcompat.app.AppCompatDelegate.setApplicationLocales(
                    androidx.core.os.LocaleListCompat.getEmptyLocaleList());
        } else {
            // Força o idioma escolhido
            androidx.appcompat.app.AppCompatDelegate.setApplicationLocales(
                    androidx.core.os.LocaleListCompat.forLanguageTags(langCode));
        }
    }

    private void getLocation() {
        if (checkSelfPermission(requireActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && checkSelfPermission(requireActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        fusedLocationProviderClient.getLastLocation().addOnSuccessListener(location -> {
            if (location != null) {
                requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).edit().putFloat("prefLastKnownLatitude", (float) location.getLatitude()).apply();
                requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).edit().putFloat("prefLastKnownLongitude", (float) location.getLongitude()).apply();
                binding.latitudenum.setText(String.valueOf(location.getLatitude()));
                binding.longitudenum.setText(String.valueOf(location.getLongitude()));
                Toast.makeText(requireActivity(), "Location set.", Toast.LENGTH_SHORT).show();
            }
        });
        TimeZone userTimeZone = TimeZone.getDefault();
        String displayName = userTimeZone.getDisplayName(Locale.getDefault());

        for(String fuso : zones) {
            if (Utility.hasCommonWord(fuso, displayName)) {
                requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).edit().putString("timezone", fuso).apply();
                binding.timezonenum.setSelection(Arrays.asList(zones).indexOf(fuso));
                break;
            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        double lat = 0.0;
        double lon = 0.0;
        if(!binding.latitudenum.getText().toString().trim().isEmpty()){
            lat = Double.parseDouble(String.valueOf(binding.latitudenum.getText()));
        }
        if(!binding.longitudenum.getText().toString().trim().isEmpty()){
            lon = Double.parseDouble(String.valueOf(binding.longitudenum.getText()));
        }
        if (lat > 90.0){
            lat = 90.0;
        } else if (lat  < -90.0){
            lat = -90.0;
        }
        if (lon > 180.0){
            lon = 180.0;
        } else if (lon  < -180.0){
            lon = -180.0;
        }

        requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).edit().putFloat("prefLastKnownLatitude", (float) lat).apply();
        requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).edit().putFloat("prefLastKnownLongitude", (float) lon).apply();

        binding = null;
    }

}