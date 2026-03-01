package com.crystalshard.nightskytoolkit.ui.deep_sky;
import static android.content.Context.MODE_PRIVATE;
import android.Manifest;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.MessierContentProvider;
import com.crystalshard.nightskytoolkit.data.MessierDetailsResult;
import com.crystalshard.nightskytoolkit.database.MessierTable;
import com.crystalshard.nightskytoolkit.database.ZonesTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentMessierDetailsBinding;
import com.crystalshard.tables.Coordinate;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.EquatorialCoordinate;
import com.crystalshard.tables.General;
import com.crystalshard.tables.HMS;
import com.crystalshard.tables.HorizonCoordinate;
import com.crystalshard.utils.Utility;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class MessierDetailsFragment extends Fragment {

    public MessierDetailsFragment() {}
    private FragmentMessierDetailsBinding binding;
    Handler handler = new Handler(Looper.getMainLooper());
    boolean suspendUpdate = false;
    Double latitude, longitude;
    boolean useDMS;
    boolean useMetric;
    private static final String[] zones = ZonesTable.ZONES;
    double prefTimezone = 0.0d;
    private FusedLocationProviderClient fusedLocationProviderClient;
    boolean useCurrentLocation = false;
    String messierId;
    private MessierDetailsResult MessierObject = null;
    private Uri MessierFetchUri;
    private double DOUBLE_NULL = -99999.0d;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentMessierDetailsBinding.inflate(inflater, container, false);
        messierId = requireContext().getSharedPreferences("messier_info", MODE_PRIVATE).getString("id", "");
        MessierFetchUri = Uri.parse(MessierContentProvider.FETCH_URI + messierId);
        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        suspendUpdate = false;
        useCurrentLocation = requireContext().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("location_permission_granted", false);
        useDMS = requireContext().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_dms", true);
        useMetric = requireContext().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_metric", true);
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(requireContext());

        handler.postDelayed(runnable, 500);

    }

    private final Runnable runnable = new Runnable() {
        public void run() {
            if (!suspendUpdate) {
                updateDisplay(MessierFetchUri);
            }
            handler.postDelayed(this, 100);
        }
    };

    private void updateDisplay(Uri FetchUri) {
        Calendar currentTime = new GregorianCalendar();
        updateLocation(currentTime);
        Calendar utcTime = DateTime.getUTCFromZoneTime(currentTime, prefTimezone);

        String[] projection = {MessierTable.COLUMN_ID, MessierTable.COLUMN_NAME, MessierTable.COLUMN_OTHERDESIGNATIONS, MessierTable.COLUMN_TYPE, MessierTable.COLUMN_RA, MessierTable.COLUMN_DECLINATION, MessierTable.COLUMN_MAG, MessierTable.COLUMN_DISTANCE, MessierTable.COLUMN_DIAMETERTEXT, MessierTable.COLUMN_CONSTELLATION, MessierTable.COLUMN_POSITIONANGLE, MessierTable.COLUMN_LARGEDIAM, MessierTable.COLUMN_SMALLDIAM};
        Cursor cursor = requireActivity().getContentResolver().query(FetchUri, projection, null, null, null);
        if (cursor != null) {
            cursor.moveToFirst();
            MessierObject = new MessierDetailsResult(String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_ID))), cursor.getString(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_NAME)), cursor.getString(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_OTHERDESIGNATIONS)), cursor.isNull(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_RA)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_RA)), cursor.isNull(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_DECLINATION)) ? this.DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_DECLINATION)), cursor.getString(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_DIAMETERTEXT)), cursor.isNull(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_LARGEDIAM)) ? this.DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_LARGEDIAM)), cursor.isNull(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_SMALLDIAM)) ? this.DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_SMALLDIAM)), cursor.isNull(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_POSITIONANGLE)) ? this.DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_POSITIONANGLE)), cursor.getString(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_TYPE)), cursor.getString(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_DISTANCE)), cursor.isNull(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_MAG)) ? this.DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_MAG)), cursor.getString(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_CONSTELLATION)));
            cursor.close();
        }

        binding.name.setText(MessierObject.getName());
        binding.otherNames.setText(MessierObject.getOtherDesignations());
        binding.constellation.setText(MessierObject.getConstellation());
        binding.type.setText(MessierObject.getType());
        binding.image.setImageResource(getResources().getIdentifier("m" + messierId, "drawable", requireContext().getPackageName()));

        if (MessierObject.getLargeDiameter() == DOUBLE_NULL) {
            binding.diameter.setText(getResources().getString(R.string.unknown));
        } else if (MessierObject.getSmallDiameter() != DOUBLE_NULL && MessierObject.getSmallDiameter() != 0.0d) {
            binding.diameter.setText(Utility.decimalShortFormat.format(MessierObject.getLargeDiameter()) + "'x" + Utility.decimalShortFormat.format(MessierObject.getSmallDiameter()) + "'");
        } else {
            binding.diameter.setText(Utility.decimalShortFormat.format(MessierObject.getLargeDiameter()) + "'");
        }
        if (MessierObject.getMag() != DOUBLE_NULL) {
            binding.magnitude.setText(Utility.decimalShortFormat.format(this.MessierObject.getMag()));
        }
        if (!MessierObject.getDistance().isEmpty()) {
            binding.distance.setText(MessierObject.getDistance() + " ly");
        } else {
            binding.distance.setText(getResources().getString(R.string.unknown));
        }
        EquatorialCoordinate equCoord = new EquatorialCoordinate();
        equCoord.rightAscension = MessierObject.getRA();
        equCoord.declination = MessierObject.getDeclination();
        Calendar eventDate = DateTime.getDatePart(utcTime);
        String rise = General.calcRising(eventDate, prefTimezone, longitude, latitude, equCoord, equCoord, equCoord, -0.5667d);
        Calendar riseTime = DateTime.getUTCTimeFromString(eventDate, rise, prefTimezone);
        if (riseTime != null) {
            HorizonCoordinate riseCoordinates = Coordinate.convertEquToHor(riseTime, longitude, latitude, equCoord);
            if (useDMS) {
                rise = rise + "\n(" + getResources().getString(R.string.azim) + ": " + riseCoordinates.getAzimuthDMS().getString(2) + ")";
            } else {
                rise = rise + "\n(" + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(riseCoordinates.azimuth) + "°)";
            }
        }
        binding.rise.setText(rise);
        String transit = General.calcTransit(eventDate, prefTimezone, longitude, latitude, equCoord, equCoord, equCoord);
        Calendar transitTime = DateTime.getUTCTimeFromString(eventDate, transit, prefTimezone);
        if (transitTime != null) {
            HorizonCoordinate transitCoordinates = Coordinate.convertEquToHor(transitTime, longitude, latitude, equCoord);
            if (useDMS) {
                transit = transit + "\n(" + getResources().getString(R.string.alt) + ": " + transitCoordinates.getAltitudeDMS().getString(2) + ")";
            } else {
                transit = transit + "\n(" + getResources().getString(R.string.alt) + ": " + Utility.decimalLongFormat.format(transitCoordinates.altitude) + "°)";
            }
        }
        binding.transit.setText(transit);
        String set = General.calcSetting(eventDate, prefTimezone, longitude, latitude, equCoord, equCoord, equCoord, -0.5667d);
        Calendar setTime = DateTime.getUTCTimeFromString(eventDate, set, prefTimezone);
        if (setTime != null) {
            HorizonCoordinate planetSetCoordinates = Coordinate.convertEquToHor(setTime, longitude, latitude, equCoord);
            if (useDMS) {
                set = set + "\n(" + getResources().getString(R.string.azim) + ": " + planetSetCoordinates.getAzimuthDMS().getString(2) + ")";
            } else {
                set = set + "\n(" + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(planetSetCoordinates.azimuth) + "°)";
            }
        }
        binding.set.setText(set);

        if (MessierObject != null) {
            EquatorialCoordinate equPos = new EquatorialCoordinate();
            equPos.rightAscension = MessierObject.getRA();
            equPos.declination = MessierObject.getDeclination();
            HorizonCoordinate horPos = Coordinate.convertEquToHor(utcTime, longitude, latitude, equPos);
            if (useDMS) {
                binding.currentAlt.setText(horPos.getAltitudeDMS().getString(2));
                binding.currentAzi.setText(horPos.getAzimuthDMS().getString(2));
                binding.ra.setText(new HMS(this.MessierObject.getRA()).getString(0));
                binding.de.setText(new DMS(this.MessierObject.getDeclination()).getString(0));
            } else {
                binding.currentAlt.setText(Utility.decimalLongFormat.format(horPos.altitude) + "°");
                binding.currentAzi.setText(Utility.decimalLongFormat.format(horPos.azimuth) + "°");
                binding.ra.setText(Utility.decimalLongFormat.format(this.MessierObject.getRA()) + "h");
                binding.de.setText(Utility.decimalLongFormat.format(this.MessierObject.getDeclination()) + "°");
            }
        }

        // Info field
        int latint = (int) (latitude * 1000);
        float lat = (float) latint / 1000;
        int lonint = (int) (longitude * 1000);
        float lon = (float) lonint / 1000;
        Calendar currentDate = DateTime.getCurrentTimefromUTC(utcTime);
        binding.location.setText("Latitude: " + lat + ", Longitude: " + lon + "\n" + Utility.dateTimeFormatZoned.format(currentDate.getTime()));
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
        latitude = (double) requireContext().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireContext().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);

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