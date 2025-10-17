package com.crystalshard.nightskytoolkit;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.CountDownTimer;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private ActivityResultLauncher<String[]> locationPermissionLauncher;
    private ActivityResultLauncher<String[]> cameraPermissionLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }

        // Initialize the launchers first
        setupPermissionLaunchers();

        // Start the permission request chain
        requestLocationPermission();
    }

    /**
     * Sets up the ActivityResultLaunchers for handling permission results.
     * This should be called before the activity is created.
     */
    private void setupPermissionLaunchers() {
        // Launcher for camera permission
        cameraPermissionLauncher = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), permissions -> {
            Boolean cameraGranted = permissions.getOrDefault(android.Manifest.permission.CAMERA, false);
            savePermissionState("camera_permission_granted", Boolean.TRUE.equals(cameraGranted));

            // This is the end of the permission chain, navigate to main.
            navigateToMain();
        });

        // Launcher for location permission
        locationPermissionLauncher = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), permissions -> {
            Boolean fineLocationGranted = permissions.getOrDefault(Manifest.permission.ACCESS_FINE_LOCATION, false);
            Boolean coarseLocationGranted = permissions.getOrDefault(Manifest.permission.ACCESS_COARSE_LOCATION, false);
            savePermissionState("location_permission_granted", Boolean.TRUE.equals(fineLocationGranted) || Boolean.TRUE.equals(coarseLocationGranted));

            // After location permission is handled, request camera permission.
            requestCameraPermission();
        });
    }

    /**
     * Launches the request for location permissions.
     * The result is handled in the callback defined in setupPermissionLaunchers.
     */
    private void requestLocationPermission() {
        locationPermissionLauncher.launch(new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION});
    }

    /**
     * Launches the request for camera permission.
     * The result is handled in the callback defined in setupPermissionLaunchers.
     */
    private void requestCameraPermission() {
        cameraPermissionLauncher.launch(new String[]{Manifest.permission.CAMERA});
    }

    /**
     * Saves the granted status of a specific permission into SharedPreferences.
     * @param permissionKey The key under which to save the permission status.
     * @param isGranted The boolean status of whether the permission was granted.
     */
    private void savePermissionState(String permissionKey, boolean isGranted) {
        SharedPreferences prefs = getSharedPreferences("app_preferences", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        // If the permission is now denied, always update it.
        // If it's not present, save the current state.
        if (!isGranted || !prefs.contains(permissionKey)) {
            editor.putBoolean(permissionKey, isGranted);
        }

        editor.apply();
    }

    /**
     * Navigates to the MainActivity after a short delay.
     * This ensures the splash screen is visible for a minimum amount of time.
     */
    private void navigateToMain() {
        new CountDownTimer(1000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                // Not needed
            }

            @Override
            public void onFinish() {
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
                finish();
            }
        }.start();
    }
}
