package com.crystalshard.nightskytoolkit;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.Menu;
import android.Manifest;
import com.crystalshard.nightskytoolkit.database.ZonesTable;
import com.crystalshard.nightskytoolkit.ui.HelpDialogFragment;
import com.crystalshard.nightskytoolkit.ui.SettingsFragment;
import com.crystalshard.nightskytoolkit.ui.astrophotography.AstrophotographyFragment;
import com.crystalshard.nightskytoolkit.ui.coordinates.CoordinatesFragment;
import com.crystalshard.nightskytoolkit.ui.deep_sky.DeepSkyFragment;
import com.crystalshard.nightskytoolkit.ui.earth_and_moon.EarthandMoonFragment;
import com.crystalshard.nightskytoolkit.ui.general.AstronomicalTimeFragment;
import com.crystalshard.nightskytoolkit.ui.general.ClinometerCompassFragment;
import com.crystalshard.nightskytoolkit.ui.general.GeneralFragment;
import com.crystalshard.nightskytoolkit.ui.general.UpcomingEventsFragment;
import com.crystalshard.nightskytoolkit.ui.general.WhatsUpNowFragment;
import com.crystalshard.nightskytoolkit.ui.general.WhatsUpTonightFragment;
import com.crystalshard.nightskytoolkit.ui.observation_log.ObservationLogFragment;
import com.crystalshard.nightskytoolkit.ui.references.ReferencesFragment;
import com.crystalshard.nightskytoolkit.ui.solar_system.SolarSystemFragment;
import com.crystalshard.nightskytoolkit.ui.stars.StarsFragment;
import com.crystalshard.nightskytoolkit.ui.telescope.TelescopeFragment;
import com.crystalshard.utils.Utility;
import com.google.android.material.navigation.NavigationView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.crystalshard.nightskytoolkit.databinding.ActivityMainBinding;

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
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.appBarMain.toolbar);

        DrawerLayout drawer = binding.drawerLayout;
        NavigationView navigationView = binding.navView;
        // Passing each menu ID as a set of Ids because each menu should be considered as top level destinations.
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_general,
                R.id.nav_earth_and_moon,
                R.id.nav_solar_system,
                R.id.nav_stars,
                R.id.nav_deep_sky,
                R.id.nav_coordinates,
                R.id.nav_telescope,
                R.id.nav_astrophotography,
                R.id.nav_observation_log,
                R.id.nav_references).setOpenableLayout(drawer).build();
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
        Fragment currentFragment = getCurrentFragment();
        if(!(currentFragment instanceof SettingsFragment)){
            if(id == R.id.action_settings){
                NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
                navController.navigate(R.id.nav_settings);
                return true;
            }
        }
        if(id == R.id.action_help){
            showHelpDialogForCurrentFragment();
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
                getSharedPreferences("user_info", MODE_PRIVATE).edit().putFloat("prefLastKnownLatitude", (float) location.getLatitude()).apply();
                getSharedPreferences("user_info", MODE_PRIVATE).edit().putFloat("prefLastKnownLongitude", (float) location.getLongitude()).apply();
                TimeZone userTimeZone = TimeZone.getDefault();
                String displayName = userTimeZone.getDisplayName(Locale.getDefault());

                for(String fuso : zones){
                    if(Utility.hasCommonWord(fuso, displayName)){
                        getSharedPreferences("user_info", MODE_PRIVATE).edit().putString("timezone", fuso).apply();
                        break;
                    }
                }
            }
        });

    }

    private Fragment getCurrentFragment(){
        Fragment navHostFragment = getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_content_main);
        Fragment currentFragment = null;
        if (navHostFragment != null) {
            FragmentManager childFragmentManager = navHostFragment.getChildFragmentManager();
            List<Fragment> fragments = childFragmentManager.getFragments();
            for (Fragment fragment : fragments) {
                if (fragment.isVisible()) {
                    currentFragment = fragment;
                    break;
                }
            }
        }
        return currentFragment;
    }

    private void showHelpDialogForCurrentFragment() {
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment != null) {
            DialogFragment dialogFragment;
            if (currentFragment instanceof GeneralFragment) {
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.menu_general), getString(R.string.help_general)});
            } else if (currentFragment instanceof UpcomingEventsFragment) {
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.submenu_upcoming_events), getString(R.string.help_upcoming_events)});
            } else if (currentFragment instanceof WhatsUpNowFragment) {
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.submenu_whats_up_now), getString(R.string.help_whats_up_now)});
            } else if(currentFragment instanceof WhatsUpTonightFragment){
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.submenu_whats_up_tonight), getString(R.string.help_whats_up_tonight)});
            } else if(currentFragment instanceof AstronomicalTimeFragment){
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.submenu_astronomical_time), getString(R.string.help_astronomical_time)});
            } else if(currentFragment instanceof ClinometerCompassFragment){
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.submenu_compass), getString(R.string.help_clinometer_compass)});
            } else if(currentFragment instanceof EarthandMoonFragment){
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.menu_earth_and_moon), getString(R.string.help_earth_and_moon)});
            } else if(currentFragment instanceof SolarSystemFragment){
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.menu_solar_system), getString(R.string.help_solar_system)});
            } else if(currentFragment instanceof StarsFragment){
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.menu_stars), getString(R.string.help_stars)});
            } else if(currentFragment instanceof DeepSkyFragment){
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.menu_deep_sky), getString(R.string.help_deep_sky)});
            } else if(currentFragment instanceof CoordinatesFragment){
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.menu_coordinates), getString(R.string.help_coordinates)});
            } else if(currentFragment instanceof TelescopeFragment){
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.menu_telescope), getString(R.string.help_telescope)});
            } else if(currentFragment instanceof AstrophotographyFragment){
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.menu_astrophotography), getString(R.string.help_astrophotography)});
            } else if(currentFragment instanceof ObservationLogFragment){
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.menu_observation_log), getString(R.string.help_observation_log)});
            } else if(currentFragment instanceof ReferencesFragment){
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.menu_references), getString(R.string.help_references)});
            } else if(currentFragment instanceof SettingsFragment){
                dialogFragment = HelpDialogFragment.newInstance(new String[] {getString(R.string.action_settings), getString(R.string.help_settings)});
            } else {
                dialogFragment = HelpDialogFragment.newInstance(new String[] {"Help", "Not implemented yet"});
            }
            dialogFragment.show(getSupportFragmentManager(), "helpDialog");
        }
    }


}