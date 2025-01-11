package com.crystalshard.nightskytoolkit.ui;


import static android.content.Context.MODE_PRIVATE;

import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.Manifest;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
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

        boolean isPermissionGranted = requireActivity().getSharedPreferences("app_preferences", requireContext().MODE_PRIVATE).getBoolean("location_permission_granted", false);
        binding.location.setChecked(isPermissionGranted);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.location.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked){
                getLocation();
            } else{
                requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("location_permission_granted", false).apply();
                binding.latitudenum.setText("0.0");
                binding.longitudenum.setText("0.0");
                sharedViewModel.setLatitude(0.0);
                sharedViewModel.setLongitude(0.0);
                Toast.makeText(requireActivity(), "Location disabled.", Toast.LENGTH_SHORT).show();
            }
        });

        binding.dms.setOnCheckedChangeListener(((buttonView, isChecked) -> {
            if (isChecked){
                sharedViewModel.setDms(true);
            } else{
                sharedViewModel.setDms(false);
            }
        }));
    }

    private void getLocation() {
        if (ContextCompat.checkSelfPermission(requireActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ContextCompat.checkSelfPermission(requireActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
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
        binding = null;
    }

}