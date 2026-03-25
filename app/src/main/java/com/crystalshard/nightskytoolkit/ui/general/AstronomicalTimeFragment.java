package com.crystalshard.nightskytoolkit.ui.general;

import static android.content.Context.MODE_PRIVATE;
import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import com.crystalshard.nightskytoolkit.database.ZonesTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentAstronomicalTimeBinding;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.Moon;
import com.crystalshard.tables.SunriseSunset;
import com.crystalshard.utils.Utility;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class AstronomicalTimeFragment extends Fragment {

    public AstronomicalTimeFragment(){}
    private FragmentAstronomicalTimeBinding binding;
    boolean suspendUpdate = false;
    Handler handler = new Handler(Looper.getMainLooper());
    Double latitude, longitude;
    boolean useDMS;
    private static final String[] zones = ZonesTable.ZONES;
    double prefTimezone = 0.0d;
    private FusedLocationProviderClient fusedLocationProviderClient;
    boolean useCurrentLocation = false;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAstronomicalTimeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        suspendUpdate = false;
        useCurrentLocation = requireContext().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("location_permission_granted", false);
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(requireContext());
        latitude = (double) requireContext().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireContext().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);
        updateDisplay();
        handler.postDelayed(runnable, 500);

    }

    private final Runnable runnable = new Runnable() {
        public void run() {
            if (!suspendUpdate) {
                updateDisplay();
            }
            handler.postDelayed(this, 100);
        }
    };

    private void updateDisplay() {
        Calendar currentTime = new GregorianCalendar();
        Calendar utcTime = DateTime.getUTCTime(currentTime);
        updateLocation(currentTime);
        binding.noonTextview.setText(SunriseSunset.getNoon(currentTime, prefTimezone, longitude, latitude));
        binding.sunsetTextview.setText(SunriseSunset.getSunset(currentTime, prefTimezone, longitude, latitude));
        binding.sunriseTextview.setText(SunriseSunset.getSunrise(currentTime, prefTimezone, longitude, latitude));
        binding.civilTwilightStartTextview.setText(SunriseSunset.getCivilTwilightStart(currentTime, prefTimezone, longitude, latitude));
        binding.civilTwilightEndTextview.setText(SunriseSunset.getCivilTwilightEnd(currentTime, prefTimezone, longitude, latitude));
        binding.nauticalTwilightStartTextview.setText(SunriseSunset.getNauticalTwilightStart(currentTime, prefTimezone, longitude, latitude));
        binding.nauticalTwilightEndTextview.setText(SunriseSunset.getNauticalTwilightEnd(currentTime, prefTimezone, longitude, latitude));
        binding.astronomicalTwilightStartTextview.setText(SunriseSunset.getAstronomicalTwilightStart(currentTime, prefTimezone, longitude, latitude));
        binding.astronomicalTwilightEndTextview.setText(SunriseSunset.getAstronomicalTwilightEnd(currentTime, prefTimezone, longitude, latitude));
        binding.moonriseTextview.setText(Moon.getMoonrise(utcTime, prefTimezone, longitude, latitude));
        binding.moonsetTextview.setText(Moon.getMoonset(utcTime, prefTimezone, longitude, latitude));
        binding.moonphaseTextview.setText((int) Math.round(Moon.getMoonPhase(utcTime) * 100.0d) + "% " + Moon.getMoonStage(requireContext(), Moon.getMoonAge(utcTime)));
        binding.currentdateTextview.setText(Utility.dateTimeFormatShort.format(currentTime.getTime()));
        binding.localtimeTextview.setText(Utility.timeFormat.format(DateTime.getZoneTime(utcTime, prefTimezone).getTime()));
        binding.utctimeTextview.setText(Utility.timeFormat.format(utcTime.getTime()));
        binding.localmeantimeTextview.setText(Utility.timeFormat.format(DateTime.getLMTFromUT(utcTime, longitude).getTime()));
        binding.localapparenttimeTextview.setText(Utility.timeFormat.format(DateTime.getApparentLocalTime(utcTime, longitude).getTime()));
        binding.juliandateTextview.setText(Utility.decimalLongFixedFormat.format(DateTime.getJulianDay(utcTime)));
        binding.modifiedjuliandateTextview.setText(Utility.decimalLongFixedFormat.format(DateTime.getModifiedJulianDay(utcTime)));
        binding.localmeansiderealtimeTextview.setText(Utility.timeFormat.format(DateTime.getMeanLSTFromUT(utcTime, longitude).getTime()));
        binding.greenwichmeansiderealtimeTextview.setText(Utility.timeFormat.format(DateTime.getMeanGSTFromUT(utcTime).getTime()));
        binding.eotTextview.setText(DateTime.getFormattedEquationOfTime(utcTime));
        if (useDMS) {
            binding.latitudeTextview.setText(new DMS(latitude).getString(2));
            binding.longitudeTextview.setText(new DMS(longitude).getString(2));
        } else{
            binding.latitudeTextview.setText(Utility.decimalLongFormat.format(latitude));
            binding.longitudeTextview.setText(Utility.decimalLongFormat.format(longitude));
        }

    }

    private void updateLocation(Calendar currentTime) {
        if (useCurrentLocation) {
            if (ActivityCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                return;
            }

            fusedLocationProviderClient.getLastLocation().addOnSuccessListener(location -> {
                // FIX: Check if the fragment is still alive before using Context
                if (!isAdded() || getContext() == null) {
                    return;
                }

                if (location != null) {
                    // Use getContext() or requireContext() is now safe
                    requireContext().getSharedPreferences("user_info", MODE_PRIVATE).edit().putFloat("prefLastKnownLatitude", (float) location.getLatitude()).apply();
                    requireContext().getSharedPreferences("user_info", MODE_PRIVATE).edit().putFloat("prefLastKnownLongitude", (float) location.getLongitude()).apply();

                    TimeZone userTimeZone = TimeZone.getDefault();
                    String displayName = userTimeZone.getDisplayName(Locale.getDefault());
                    for (String fuso : zones) {
                        if (Utility.hasCommonWord(fuso, displayName)) {
                            requireContext().getSharedPreferences("user_info", MODE_PRIVATE).edit().putString("timezone", fuso).apply();
                            break;
                        }
                    }
                }
            });
        }

        // Note: Ideally, move these reads outside this method or ensure they don't depend on the async result above immediately.
        // Currently, these lines run *before* the async callback finishes, which might be intended (using cached values),
        // but just be aware of the race condition.
        //latitude = (double) requireContext().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        //longitude = (double) requireContext().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);

        prefTimezone = DateTime.getTimezone(currentTime);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        suspendUpdate = true;
        handler.removeCallbacks(runnable);
        binding = null;
    }



}