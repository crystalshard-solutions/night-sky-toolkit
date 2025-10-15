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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Set the user interface layout for this activity
        setContentView(R.layout.activity_splash);
        // Get a reference to the action bar
        ActionBar actionBar = getSupportActionBar();
        // Hide the action bar for a full-screen splash experience
        if (actionBar != null) {
            actionBar.hide();
        }
        // Asynchronously request location permissions from the user
        requestLocationPermission();
        // Asynchronously request camera permission from the user
        requestCameraPermission();

    }

    /**
     * Handles the request for location permissions (both fine and coarse).
     * The result is handled in a callback.
     */
    private void requestLocationPermission(){
        // Register a callback for the permission request result
        ActivityResultLauncher<String[]> requestPermissionsLauncher = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), permissions -> {
            // Check if fine location permission was granted
            Boolean fineLocationGranted = permissions.getOrDefault(android.Manifest.permission.ACCESS_FINE_LOCATION, false);
            // Check if coarse location permission was granted
            Boolean coarseLocationGranted = permissions.getOrDefault(Manifest.permission.ACCESS_COARSE_LOCATION, false);
            // Save the state; permission is considered granted if either fine or coarse is given
            savePermissionState(Boolean.TRUE.equals(fineLocationGranted) || Boolean.TRUE.equals(coarseLocationGranted));
        });
        // Launch the permission request dialog to the user
        requestPermissionsLauncher.launch(new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION});
    }

    /**
     * Handles the request for camera permission. The result is handled in a callback.
     * After handling, it proceeds to navigate to the main part of the app.
     */
    private void requestCameraPermission() {
        // Register a callback for the camera permission request result
        ActivityResultLauncher<String[]> requestPermissionsLauncher = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), permissions -> {
            // Check if camera permission was granted
            Boolean cameraGranted = permissions.getOrDefault(android.Manifest.permission.CAMERA, false);
            // Save the result of the camera permission request
            savePermissionState(Boolean.TRUE.equals(cameraGranted));

            // After the user has responded to the permission dialog, navigate to the MainActivity
            navigateToMain();
        });
        // Launch the permission request dialog for the camera
        requestPermissionsLauncher.launch(new String[]{Manifest.permission.CAMERA});
    }

    /**
     * Saves the granted status of permissions into SharedPreferences.
     * @param isGranted The boolean status of whether the permission was granted.
     */
    private void savePermissionState(boolean isGranted) {
        // Access the app's private shared preferences
        SharedPreferences prefs = getSharedPreferences("app_preferences", MODE_PRIVATE);
        // Handle saving state for location permission
        if (!prefs.contains("location_permission_granted")){
            // If no value is stored yet, save the current grant state
            getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("location_permission_granted", isGranted).apply();
        } else if (Boolean.FALSE.equals(isGranted)){
            // If permission was previously granted but is now denied, update the state to false
            getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("location_permission_granted", false).apply();
        }
        // Handle saving state for camera permission
        if (!prefs.contains("camera_permission_granted")){
            // If no value is stored yet, save the current grant state
            getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("camera_permission_granted", isGranted).apply();
        } else if (Boolean.FALSE.equals(isGranted)){
            // If permission was previously granted but is now denied, update the state to false
            getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("camera_permission_granted", false).apply();
        }
    }


    /**
     * Navigates to the MainActivity after a short delay.
     * This ensures the splash screen is visible for a minimum amount of time.
     */
    private void navigateToMain(){
        // Start a countdown timer for 1000 milliseconds (1 second)
        new CountDownTimer(1000, 1000){
            @Override
            public void onTick(long millisUntilFinished) {
                // This method is called at regular intervals, but we don't need it here.
            }
            @Override
            public void onFinish() {
                // When the timer finishes, create an intent to start MainActivity
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
                // Finish the SplashActivity so the user cannot navigate back to it
                finish();
            }
        }.start(); // Start the timer
    }

}
