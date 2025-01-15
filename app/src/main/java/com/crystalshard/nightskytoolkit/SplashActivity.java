package com.crystalshard.nightskytoolkit;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.CountDownTimer;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        ActionBar actionBar = getSupportActionBar();
        actionBar.hide();
        requestLocationPermission();
        requestCameraPermission();


    }

    private void requestLocationPermission(){
        ActivityResultLauncher<String[]> requestPermissionsLauncher = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), permissions -> {
                    Boolean fineLocationGranted = permissions.getOrDefault(android.Manifest.permission.ACCESS_FINE_LOCATION, false);
                    Boolean coarseLocationGranted = permissions.getOrDefault(Manifest.permission.ACCESS_COARSE_LOCATION, false);
                    savePermissionState(Boolean.TRUE.equals(fineLocationGranted) || Boolean.TRUE.equals(coarseLocationGranted));
                });
        requestPermissionsLauncher.launch(new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION});
    }

    private void requestCameraPermission() {
        ActivityResultLauncher<String[]> requestPermissionsLauncher = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), permissions -> {
            Boolean cameraGranted = permissions.getOrDefault(android.Manifest.permission.CAMERA, false);
            savePermissionState(Boolean.TRUE.equals(cameraGranted));

            navigateToMain();
        });
        requestPermissionsLauncher.launch(new String[]{Manifest.permission.CAMERA});
    }

    private void savePermissionState(boolean isGranted) {
        SharedPreferences prefs = getSharedPreferences("app_preferences", MODE_PRIVATE);
        if (!prefs.contains("location_permission_granted")){
            getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("location_permission_granted", isGranted).apply();
        } else if (Boolean.FALSE.equals(isGranted)){
            getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("location_permission_granted", false).apply();
        }
        if (!prefs.contains("camera_permission_granted")){
            getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("camera_permission_granted", isGranted).apply();
        } else if (Boolean.FALSE.equals(isGranted)){
            getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putBoolean("camera_permission_granted", false).apply();
        }
    }


    private void navigateToMain(){
        new CountDownTimer(1000, 1000){
            @Override
            public void onTick(long millisUntilFinished) {

            }
            @Override
            public void onFinish() {
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
                finish();
            }
        }.start();
    }

}