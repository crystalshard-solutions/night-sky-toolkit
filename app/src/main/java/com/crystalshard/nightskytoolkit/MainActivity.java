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
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.crystalshard.nightskytoolkit.database.ZonesTable;
import com.crystalshard.nightskytoolkit.databinding.ActivityMainBinding;
import com.crystalshard.nightskytoolkit.ui.HelpDialogFragment;
import com.crystalshard.nightskytoolkit.ui.SettingsFragment;
import com.crystalshard.nightskytoolkit.ui.general.*;
import com.crystalshard.nightskytoolkit.ui.home.ConceptsFragment;
import com.crystalshard.nightskytoolkit.ui.home.HomeFragment;
import com.crystalshard.nightskytoolkit.ui.home.ToolsFragment;
import com.crystalshard.utils.Utility;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import java.util.Locale;
import java.util.TimeZone;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration;
    private ActivityMainBinding binding;
    private FusedLocationProviderClient fusedLocationProviderClient;
    private static final String[] zones = ZonesTable.ZONES;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main);
        NavController navController = navHostFragment.getNavController();

        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home, R.id.nav_tools, R.id.nav_exploring, R.id.nav_definitions)
                .build();

        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);

        // Mantém a sincronia visual da barra inferior
        NavigationUI.setupWithNavController(binding.bottomNavigation, navController);

        // Substitui o comportamento padrão de navegação para limpar a pilha (Back Stack)
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            NavOptions options = new NavOptions.Builder()
                    .setLaunchSingleTop(true)
                    .setRestoreState(false) // Desliga a memória da aba
                    .setPopUpTo(navController.getGraph().getStartDestinationId(), false)
                    .build();

            navController.navigate(item.getItemId(), null, options);
            return true;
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
        if (currentFragment instanceof HomeFragment) {
            helpContent = new String[]{getString(R.string.menu_home), getString(R.string.help_whats_up_now)};
        } else if (currentFragment instanceof ToolsFragment) {
            helpContent = new String[]{getString(R.string.menu_tools), getString(R.string.help_whats_up_now)};
        } else if (currentFragment instanceof WhatsUpTonightFragment) {
            helpContent = new String[]{getString(R.string.menu_exploring), getString(R.string.help_upcoming_events)};
        } else if (currentFragment instanceof SettingsFragment) {
            helpContent = new String[]{getString(R.string.action_settings), getString(R.string.help_settings)};
        } else if (currentFragment instanceof ConceptsFragment) {
            helpContent = new String[]{getString(R.string.menu_concepts), getString(R.string.help_concepts)};
        } else {
            helpContent = new String[]{"Ajuda", "Instruções para esta tela em breve."};
        }

        HelpDialogFragment.newInstance(helpContent).show(getSupportFragmentManager(), "helpDialog");
    }
}