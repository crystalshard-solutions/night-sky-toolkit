package com.crystalshard.nightskytoolkit.ui;

import static android.content.Context.MODE_PRIVATE;
import static androidx.core.content.ContextCompat.checkSelfPermission;
import android.content.pm.PackageManager;
import android.Manifest;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.crystalshard.nightskytoolkit.databinding.FragmentSettingsBinding;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

public class SettingsFragment extends Fragment {

    private FragmentSettingsBinding binding;
    private FusedLocationProviderClient fusedLocationProviderClient;

    public Double latitude;
    public Double longitude;


    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentSettingsBinding.inflate(inflater, container, false);
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(requireActivity());
        latitude = (double) requireActivity().getSharedPreferences("app_preferences", requireContext().MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireActivity().getSharedPreferences("app_preferences", requireContext().MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);

        boolean isGPSGranted = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("location_permission_granted", false);
        binding.location.setChecked(isGPSGranted);
        binding.latitudenum.setEnabled(!isGPSGranted);
        binding.longitudenum.setEnabled(!isGPSGranted);

        boolean useDMS = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_dms", true);
        binding.dms.setChecked(useDMS);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.location.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked){
                if (checkSelfPermission(requireActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && checkSelfPermission(requireActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED){
                    Toast.makeText(requireActivity(), "Location access has not been granted. Please navigate to your device settings to re-enable it.", Toast.LENGTH_LONG).show();
                    binding.location.setChecked(false);
                    requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("location_permission_granted", false).apply();
                } else{
                    getLocation();
                    binding.latitudenum.setEnabled(false);
                    binding.longitudenum.setEnabled(false);
                    requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("location_permission_granted", true).apply();
                }
            } else{
                requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("location_permission_granted", false).apply();
                binding.latitudenum.setText("0.0");
                binding.longitudenum.setText("0.0");
                requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putFloat("prefLastKnownLatitude", 0.0F).apply();
                requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putFloat("prefLastKnownLongitude", 0.0F).apply();
                Toast.makeText(requireActivity(), "Location disabled. You can input your own coordinates.", Toast.LENGTH_LONG).show();
                binding.latitudenum.setEnabled(true);
                binding.longitudenum.setEnabled(true);
            }
        });

        binding.dms.setOnCheckedChangeListener(((buttonView, isChecked) -> {
            if (isChecked){
                requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("use_dms", true).apply();
            } else{
                requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("use_dms", false).apply();
            }
        }));
    }

    private void getLocation() {
        if (checkSelfPermission(requireActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && checkSelfPermission(requireActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        fusedLocationProviderClient.getLastLocation().addOnSuccessListener(location -> {
            if (location != null) {
                requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putFloat("prefLastKnownLatitude", (float) location.getLatitude()).apply();
                requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putFloat("prefLastKnownLongitude", (float) location.getLongitude()).apply();
                binding.latitudenum.setText(String.valueOf(location.getLatitude()));
                binding.longitudenum.setText(String.valueOf(location.getLongitude()));
                Toast.makeText(requireActivity(), "Location set.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        double lat = Double.parseDouble(String.valueOf(binding.latitudenum.getText()));
        double lon = Double.parseDouble(String.valueOf(binding.longitudenum.getText()));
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

        requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putFloat("prefLastKnownLatitude", (float) lat).apply();
        requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putFloat("prefLastKnownLongitude", (float) lon).apply();

        binding = null;
    }

}