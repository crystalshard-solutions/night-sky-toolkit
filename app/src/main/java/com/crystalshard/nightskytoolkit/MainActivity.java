package com.crystalshard.nightskytoolkit;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.Menu;
import android.Manifest;
import com.crystalshard.nightskytoolkit.database.ZonesTable;
import com.crystalshard.utils.Utility;
import com.google.android.material.navigation.NavigationView;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.crystalshard.nightskytoolkit.databinding.ActivityMainBinding;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.TimeZone;

public class MainActivity extends AppCompatActivity {
    private AppBarConfiguration mAppBarConfiguration;
    private ActivityMainBinding binding;
    private FusedLocationProviderClient fusedLocationProviderClient;
    private static final String[] zones = ZonesTable.ZONES;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.appBarMain.toolbar);

        DrawerLayout drawer = binding.drawerLayout;
        NavigationView navigationView = binding.navView;
        // Passing each menu ID as a set of Ids because each menu should be considered as top level destinations.
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_general, R.id.nav_earth_and_moon, R.id.nav_solar_system)
                .setOpenableLayout(drawer)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);

        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this);

        boolean isGPSPermissionGranted = getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("location_permission_granted", false);
        if(isGPSPermissionGranted){
            getLocation();
        }

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main_activity, menu);
        return true;
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item){
        int id = item.getItemId();
        if(id == R.id.action_settings){
            NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
            navController.navigate(R.id.nav_settings);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void getLocation(){
        if(ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED){
            return;
        }
        fusedLocationProviderClient.getLastLocation().addOnSuccessListener(location -> {
            if(location != null){
                getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putFloat("prefLastKnownLatitude", (float) location.getLatitude()).apply();
                getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putFloat("prefLastKnownLongitude", (float) location.getLongitude()).apply();
                TimeZone userTimeZone = TimeZone.getDefault();
                String displayName = userTimeZone.getDisplayName(Locale.getDefault());

                for(String fuso : zones){
                    if(Utility.hasCommonWord(fuso, displayName)){
                        getSharedPreferences("app_preferences", MODE_PRIVATE).edit().putString("timezone", fuso).apply();
                        Log.d("Fuso", fuso);
                        break;
                    }
                }
            }
        });

    }

}