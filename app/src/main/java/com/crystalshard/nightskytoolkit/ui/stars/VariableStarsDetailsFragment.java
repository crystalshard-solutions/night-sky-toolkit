package com.crystalshard.nightskytoolkit.ui.stars;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.VariableStarsContentProvider;
import com.crystalshard.nightskytoolkit.data.VariableStarDetailsResult;
import com.crystalshard.nightskytoolkit.database.VariableStarsTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentVariableStarsDetailsBinding;
import com.crystalshard.tables.Coordinate;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.EquatorialCoordinate;
import com.crystalshard.tables.General;
import com.crystalshard.tables.HMS;
import com.crystalshard.tables.HorizonCoordinate;
import com.crystalshard.utils.Utility;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class VariableStarsDetailsFragment extends Fragment {

    private FragmentVariableStarsDetailsBinding binding;
    private final double DOUBLE_NULL = -99999.0d;

    private String objectId = "";
    private double latitude, longitude, prefTimezone;

    private VariableStarDetailsResult starObject;

    private final Handler updateHandler = new Handler(Looper.getMainLooper());
    private final Runnable updateTimer = new Runnable() {
        @Override
        public void run() {
            updateRealTimeData();
            updateHandler.postDelayed(this, 1000L);
        }
    };

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentVariableStarsDetailsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        SharedPreferences prefs = requireActivity().getSharedPreferences("user_info", Context.MODE_PRIVATE);
        objectId = prefs.getString("VariableStarID", "");
        latitude = prefs.getFloat("prefLastKnownLatitude", 0.0f);
        longitude = prefs.getFloat("prefLastKnownLongitude", 0.0f);
        prefTimezone = prefs.getFloat("prefTimezone", 0.0f);

        if (!objectId.isEmpty()) {
            fetchObjectData();
            if (starObject != null) {
                populateStaticUi();
            }
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (starObject != null) {
            updateHandler.post(updateTimer);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        updateHandler.removeCallbacks(updateTimer);
    }

    private void fetchObjectData() {
        Uri uri = Uri.parse(VariableStarsContentProvider.FETCH_URI + objectId);
        String[] projection = {"id", "name", "ra", "decl",
                VariableStarsTable.COLUMN_MAGMAX, VariableStarsTable.COLUMN_MAGMIN1, VariableStarsTable.COLUMN_MAGMIN2,
                "period", VariableStarsTable.COLUMN_EPOCHMAX, VariableStarsTable.COLUMN_OUTBURSTYEAR,
                VariableStarsTable.COLUMN_PHOTOMETRICSYSTEM, VariableStarsTable.COLUMN_RISINGTIME,
                VariableStarsTable.COLUMN_SPECTRALTYPE, VariableStarsTable.COLUMN_VARIABLETYPE};

        try (Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                starObject = new VariableStarDetailsResult(
                        String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow("id"))),
                        cursor.getString(cursor.getColumnIndexOrThrow("name")),
                        cursor.isNull(cursor.getColumnIndexOrThrow("ra")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("ra")),
                        cursor.isNull(cursor.getColumnIndexOrThrow("decl")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("decl")),
                        cursor.getString(cursor.getColumnIndexOrThrow(VariableStarsTable.COLUMN_MAGMAX)),
                        cursor.getString(cursor.getColumnIndexOrThrow(VariableStarsTable.COLUMN_MAGMIN1)),
                        cursor.getString(cursor.getColumnIndexOrThrow(VariableStarsTable.COLUMN_MAGMIN2)),
                        cursor.getString(cursor.getColumnIndexOrThrow("period")),
                        cursor.getString(cursor.getColumnIndexOrThrow(VariableStarsTable.COLUMN_VARIABLETYPE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(VariableStarsTable.COLUMN_SPECTRALTYPE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(VariableStarsTable.COLUMN_EPOCHMAX)),
                        cursor.getString(cursor.getColumnIndexOrThrow(VariableStarsTable.COLUMN_OUTBURSTYEAR)),
                        cursor.getString(cursor.getColumnIndexOrThrow(VariableStarsTable.COLUMN_RISINGTIME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(VariableStarsTable.COLUMN_PHOTOMETRICSYSTEM))
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void populateStaticUi() {
        binding.name.setText(starObject.getName());

        String subtitle = starObject.getVariableType();
        String varClass = starObject.getVariableClass();
        if (varClass != null && !varClass.isEmpty() && !varClass.equals("Unknown")) {
            subtitle += " • " + varClass;
        }
        binding.type.setText(subtitle);

        binding.magnitude.setText(starObject.getCombinedMagnitude());

        String period = starObject.getPeriod();
        binding.period.setText(period.isEmpty() ? "---" : period + " dias");

        binding.photometricSystem.setText(starObject.getPhotometricSystem().isEmpty() ? "---" : starObject.getPhotometricSystem());
        binding.spectralType.setText(starObject.getSpectralType().isEmpty() ? "---" : starObject.getSpectralType());

        String risingTime = starObject.getRisingTime();
        binding.risingTime.setText(risingTime.isEmpty() ? "---" : risingTime + "%");

        String outburst = starObject.getOutburstYear();
        if (!outburst.isEmpty()) {
            binding.layoutOutburst.setVisibility(View.VISIBLE);
            binding.outburstYear.setText(outburst);
        }

        // Lógica de Epoch (Data Juliana para Calendário Gregroriano)
        String epochStr = starObject.getEpochMax();
        if (!epochStr.isEmpty()) {
            try {
                double jd = Double.parseDouble(epochStr);
                Calendar epoch = DateTime.getDateFromJD(jd);
                binding.epochMax.setText(Utility.dateTimeFormat.format(epoch.getTime()));
            } catch (Exception e) {
                binding.epochMax.setText("---");
            }
        } else {
            binding.epochMax.setText("---");
        }

        if (starObject.getRA() != DOUBLE_NULL && starObject.getDeclination() != DOUBLE_NULL) {
            binding.rightAscension.setText(new HMS(starObject.getRA()).getString(0));
            binding.declination.setText(new DMS(starObject.getDeclination()).getString(0));
        }

        calculateObservationWindow();
    }

    private void updateRealTimeData() {
        if (starObject.getRA() == DOUBLE_NULL || starObject.getDeclination() == DOUBLE_NULL) return;

        Calendar now = new GregorianCalendar();
        Calendar utcTime = DateTime.getUTCTime(now);

        EquatorialCoordinate equPos = new EquatorialCoordinate(starObject.getRA(), starObject.getDeclination());
        HorizonCoordinate horPos = Coordinate.convertEquToHor(utcTime, longitude, latitude, equPos);

        binding.currentAlt.setText(horPos.getAltitudeDMS().getString(2));
        binding.currentAzi.setText(horPos.getAzimuthDMS().getString(2));

        String timeStr = Utility.dateTimeFormat.format(now.getTime());
        binding.location.setText(String.format("Lat: %.2f | Lon: %.2f\n%s", latitude, longitude, timeStr));
    }

    private void calculateObservationWindow() {
        if (starObject.getRA() == DOUBLE_NULL || starObject.getDeclination() == DOUBLE_NULL) return;

        Calendar utcTime = DateTime.getUTCTime(new GregorianCalendar());
        Calendar eventDate = DateTime.getDatePart(utcTime);
        EquatorialCoordinate equCoord = new EquatorialCoordinate(starObject.getRA(), starObject.getDeclination());

        // Rise
        String riseStr = General.calcRising(eventDate, prefTimezone, longitude, latitude, equCoord, equCoord, equCoord, -0.5667d);
        Calendar riseTime = DateTime.getUTCTimeFromString(eventDate, riseStr, prefTimezone);
        if (riseTime != null) {
            HorizonCoordinate hor = Coordinate.convertEquToHor(riseTime, longitude, latitude, equCoord);
            binding.rise.setText(riseStr + "\n(" + hor.getAzimuthDMS().getString(2) + ")");
        } else {
            binding.rise.setText("---");
        }

        // Transit
        String transitStr = General.calcTransit(eventDate, prefTimezone, longitude, latitude, equCoord, equCoord, equCoord);
        Calendar transitTime = DateTime.getUTCTimeFromString(eventDate, transitStr, prefTimezone);
        if (transitTime != null) {
            HorizonCoordinate hor = Coordinate.convertEquToHor(transitTime, longitude, latitude, equCoord);
            binding.transit.setText(transitStr + "\n(" + hor.getAltitudeDMS().getString(2) + ")");
        } else {
            binding.transit.setText("---");
        }

        // Set
        String setStr = General.calcSetting(eventDate, prefTimezone, longitude, latitude, equCoord, equCoord, equCoord, -0.5667d);
        Calendar setTime = DateTime.getUTCTimeFromString(eventDate, setStr, prefTimezone);
        if (setTime != null) {
            HorizonCoordinate hor = Coordinate.convertEquToHor(setTime, longitude, latitude, equCoord);
            binding.set.setText(setStr + "\n(" + hor.getAzimuthDMS().getString(2) + ")");
        } else {
            binding.set.setText("---");
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}