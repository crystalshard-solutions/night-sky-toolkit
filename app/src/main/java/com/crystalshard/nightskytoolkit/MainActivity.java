package com.crystalshard.nightskytoolkit;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.crystalshard.nightskytoolkit.database.ZonesTable;
import com.crystalshard.nightskytoolkit.databinding.ActivityMainBinding;
import com.crystalshard.nightskytoolkit.ui.HelpDialogFragment;
import com.crystalshard.nightskytoolkit.ui.SettingsFragment;
import com.crystalshard.nightskytoolkit.ui.astrophotography.AstrophotographyFragment;
import com.crystalshard.nightskytoolkit.ui.coordinates.CoordinatesFragment;
import com.crystalshard.nightskytoolkit.ui.deep_sky.DeepSkyFragment;
import com.crystalshard.nightskytoolkit.ui.earth_and_moon.EarthandMoonFragment;
import com.crystalshard.nightskytoolkit.ui.general.*;
import com.crystalshard.nightskytoolkit.ui.observation_log.ObservationLogFragment;
import com.crystalshard.nightskytoolkit.ui.references.ReferencesFragment;
import com.crystalshard.nightskytoolkit.ui.solar_system.SolarSystemFragment;
import com.crystalshard.nightskytoolkit.ui.stars.StarsFragment;
import com.crystalshard.nightskytoolkit.ui.telescope.TelescopeFragment;
import com.crystalshard.utils.Utility;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration;
    private ActivityMainBinding binding;
    private FusedLocationProviderClient fusedLocationProviderClient;
    private static final String[] zones = ZonesTable.ZONES;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Força o modo noturno para manter a UX de astronomia
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Toolbar
        setSupportActionBar(binding.toolbar);

        // Navigation Controller
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main);
        NavController navController = navHostFragment.getNavController();

        // Definimos quais destinos NÃO mostram a seta de voltar (os da BottomNav)
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home, R.id.nav_tools, R.id.nav_catalog, R.id.nav_log)
                .build();

        // Configura a Toolbar e a BottomNavigationView com o NavController
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(binding.bottomNavigation, navController);

        // Lógica do FAB (Exemplo: Abre a bússola/clinômetro)
        binding.fabQuickTools.setOnClickListener(v -> {
            navController.navigate(R.id.nav_clinometer);
        });

        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this);
        checkLocationPermission();
    }

    private void checkLocationPermission() {
        boolean isGPSPermissionGranted = getSharedPreferences("app_preferences", MODE_PRIVATE)
                .getBoolean("location_permission_granted", false);
        if (isGPSPermissionGranted) {
            getLocation();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_activity, menu);
        return true;
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = ((NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main)).getNavController();
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        NavController navController = ((NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main)).getNavController();

        if (id == R.id.action_settings) {
            navController.navigate(R.id.nav_settings);
            return true;
        }
        if (id == R.id.action_help) {
            showHelpDialogForCurrentFragment();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void getLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        fusedLocationProviderClient.getLastLocation().addOnSuccessListener(location -> {
            if (location != null) {
                getSharedPreferences("user_info", MODE_PRIVATE).edit()
                        .putFloat("prefLastKnownLatitude", (float) location.getLatitude())
                        .putFloat("prefLastKnownLongitude", (float) location.getLongitude())
                        .apply();

                updateTimezone(TimeZone.getDefault().getDisplayName(Locale.getDefault()));
            }
        });
    }

    private void updateTimezone(String displayName) {
        for (String fuso : zones) {
            if (Utility.hasCommonWord(fuso, displayName)) {
                getSharedPreferences("user_info", MODE_PRIVATE).edit().putString("timezone", fuso).apply();
                break;
            }
        }
    }

    private Fragment getCurrentFragment() {
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main);
        return navHostFragment != null ? navHostFragment.getChildFragmentManager().getFragments().get(0) : null;
    }

    private void showHelpDialogForCurrentFragment() {
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment == null) return;

        String[] helpContent;
        if (currentFragment instanceof GeneralFragment) {
            helpContent = new String[]{getString(R.string.menu_general), getString(R.string.help_general)};
        } else if (currentFragment instanceof WhatsUpNowFragment) {
            helpContent = new String[]{getString(R.string.submenu_whats_up_now), getString(R.string.help_whats_up_now)};
        } else if (currentFragment instanceof WhatsUpTonightFragment) {
            helpContent = new String[]{getString(R.string.submenu_whats_up_tonight), getString(R.string.help_whats_up_tonight)};
        } else {
            helpContent = new String[]{"Ajuda", "Instruções para esta tela em breve."};
        }

        HelpDialogFragment.newInstance(helpContent).show(getSupportFragmentManager(), "helpDialog");
    }
}