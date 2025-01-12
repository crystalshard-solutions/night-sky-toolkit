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
import androidx.lifecycle.ViewModelProvider;
import com.crystalshard.nightskytoolkit.SharedViewModel;
import com.crystalshard.nightskytoolkit.databinding.FragmentSettingsBinding;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

public class SettingsFragment extends Fragment {

    private FragmentSettingsBinding binding;
    private SharedViewModel sharedViewModel;
    private FusedLocationProviderClient fusedLocationProviderClient;

    public Double latitude;
    public Double longitude;


    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentSettingsBinding.inflate(inflater, container, false);
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(requireActivity());
        sharedViewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);
        latitude = sharedViewModel.getLatitude();
        longitude = sharedViewModel.getLongitude();
        if(latitude != null && longitude != null){
            binding.latitudenum.setText(String.valueOf(latitude));
            binding.longitudenum.setText(String.valueOf(longitude));
        } else{
            binding.latitudenum.setText("null");
            binding.longitudenum.setText("null");
        }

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
                sharedViewModel.setLatitude(0.0);
                sharedViewModel.setLongitude(0.0);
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
                sharedViewModel.setLatitude(location.getLatitude());
                sharedViewModel.setLongitude(location.getLongitude());
                binding.latitudenum.setText(String.valueOf(sharedViewModel.getLatitude()));
                binding.longitudenum.setText(String.valueOf(sharedViewModel.getLongitude()));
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
        sharedViewModel.setLatitude(lat);
        sharedViewModel.setLongitude(lon);
        binding = null;
    }

}