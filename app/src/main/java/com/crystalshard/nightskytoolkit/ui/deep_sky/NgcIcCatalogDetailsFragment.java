package com.crystalshard.nightskytoolkit.ui.deep_sky;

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
import com.crystalshard.nightskytoolkit.contentprovider.NGCICContentProvider;
import com.crystalshard.nightskytoolkit.data.NGCICDetailsResult;
import com.crystalshard.nightskytoolkit.databinding.FragmentNgcIcCatalogDetailsBinding;
import com.crystalshard.nightskytoolkit.database.NGCICTable;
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

public class NgcIcCatalogDetailsFragment extends Fragment {

    private FragmentNgcIcCatalogDetailsBinding binding;
    private final double DOUBLE_NULL = -99999.0d;

    private String objectId = "";
    private double latitude, longitude, prefTimezone;

    // O objeto de dados mestre que lida com a formatação
    private NGCICDetailsResult ngcObject;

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
        binding = FragmentNgcIcCatalogDetailsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        SharedPreferences prefs = requireActivity().getSharedPreferences("user_info", Context.MODE_PRIVATE);
        objectId = prefs.getString("NGCICID", "");
        latitude = prefs.getFloat("prefLastKnownLatitude", 0.0f);
        longitude = prefs.getFloat("prefLastKnownLongitude", 0.0f);
        prefTimezone = prefs.getFloat("prefTimezone", 0.0f);

        if (!objectId.isEmpty()) {
            fetchObjectData();
            if (ngcObject != null) {
                populateStaticUi();
            }
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (ngcObject != null) {
            updateHandler.post(updateTimer);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        updateHandler.removeCallbacks(updateTimer);
    }

    private void fetchObjectData() {
        Uri uri = Uri.parse(NGCICContentProvider.FETCH_URI + objectId);
        String[] projection = {"id", "name", "otherdesignations", "constellation", "ra", "decl",
                NGCICTable.COLUMN_BMAG, NGCICTable.COLUMN_VMAG, NGCICTable.COLUMN_BV,
                "largediam", "smalldiam", NGCICTable.COLUMN_SURFACEBRIGHTNESS,
                "positionangle", NGCICTable.COLUMN_REDSHIFT, NGCICTable.COLUMN_REDSHIFTDISTANCE, "type"};

        try (Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                ngcObject = new NGCICDetailsResult(
                        String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow("id"))),
                        cursor.getString(cursor.getColumnIndexOrThrow("name")),
                        cursor.getString(cursor.getColumnIndexOrThrow("otherdesignations")),
                        cursor.isNull(cursor.getColumnIndexOrThrow("ra")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("ra")),
                        cursor.isNull(cursor.getColumnIndexOrThrow("decl")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("decl")),
                        cursor.isNull(cursor.getColumnIndexOrThrow(NGCICTable.COLUMN_SURFACEBRIGHTNESS)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NGCICTable.COLUMN_SURFACEBRIGHTNESS)),
                        cursor.isNull(cursor.getColumnIndexOrThrow("largediam")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("largediam")),
                        cursor.isNull(cursor.getColumnIndexOrThrow("smalldiam")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("smalldiam")),
                        cursor.isNull(cursor.getColumnIndexOrThrow("positionangle")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("positionangle")),
                        cursor.getString(cursor.getColumnIndexOrThrow("type")),
                        cursor.getString(cursor.getColumnIndexOrThrow("constellation")),
                        cursor.isNull(cursor.getColumnIndexOrThrow(NGCICTable.COLUMN_REDSHIFT)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NGCICTable.COLUMN_REDSHIFT)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(NGCICTable.COLUMN_REDSHIFTDISTANCE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NGCICTable.COLUMN_REDSHIFTDISTANCE)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(NGCICTable.COLUMN_BMAG)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NGCICTable.COLUMN_BMAG)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(NGCICTable.COLUMN_VMAG)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NGCICTable.COLUMN_VMAG)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(NGCICTable.COLUMN_BV)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NGCICTable.COLUMN_BV))
                );
            }
        }
    }

    private void populateStaticUi() {
        // Aproveitando a formatação interna da classe
        binding.name.setText(ngcObject.getName());

        String subtitle = ngcObject.getTypeDescription(requireContext());
        String others = ngcObject.getOtherDesignations();
        if (others != null && !others.isEmpty()) subtitle += " • " + others;
        binding.type.setText(subtitle);

        binding.constellation.setText(ngcObject.getConstellation() != null ? ngcObject.getConstellation() : "---");

        binding.magV.setText(ngcObject.getVMag() != DOUBLE_NULL ? Utility.decimalShortFormat.format(ngcObject.getVMag()) : "---");
        binding.magB.setText(ngcObject.getBMag() != DOUBLE_NULL ? Utility.decimalShortFormat.format(ngcObject.getBMag()) : "---");
        binding.magBV.setText(ngcObject.getBV() != DOUBLE_NULL ? Utility.decimalShortFormat.format(ngcObject.getBV()) : "---");
        binding.surfaceBrightness.setText(ngcObject.getSurfaceBrightness() != DOUBLE_NULL ? Utility.decimalShortFormat.format(ngcObject.getSurfaceBrightness()) + " mag/arcsec²" : "---");

        if (ngcObject.getLargeDiameter() == DOUBLE_NULL) {
            binding.diameter.setText("---");
        } else if (ngcObject.getSmallDiameter() != DOUBLE_NULL) {
            binding.diameter.setText(Utility.decimalShortFormat.format(ngcObject.getLargeDiameter()) + "' x " + Utility.decimalShortFormat.format(ngcObject.getSmallDiameter()) + "'");
        } else {
            binding.diameter.setText(Utility.decimalShortFormat.format(ngcObject.getLargeDiameter()) + "'");
        }

        binding.redshift.setText(ngcObject.getRedshift() != DOUBLE_NULL ? Utility.decimalShortFormat.format(ngcObject.getRedshift()) : "---");
        binding.distanceMpc.setText(ngcObject.getRedshiftDistance() != DOUBLE_NULL ? Utility.decimalShortFormat.format(ngcObject.getRedshiftDistance()) : "---");

        if (ngcObject.getRA() != DOUBLE_NULL && ngcObject.getDeclination() != DOUBLE_NULL) {
            binding.rightAscension.setText(new HMS(ngcObject.getRA()).getString(0));
            binding.declination.setText(new DMS(ngcObject.getDeclination()).getString(0));
        }

        calculateObservationWindow();
    }

    private void updateRealTimeData() {
        if (ngcObject.getRA() == DOUBLE_NULL || ngcObject.getDeclination() == DOUBLE_NULL) return;

        Calendar now = new GregorianCalendar();
        Calendar utcTime = DateTime.getUTCTime(now);

        EquatorialCoordinate equPos = new EquatorialCoordinate(ngcObject.getRA(), ngcObject.getDeclination());
        HorizonCoordinate horPos = Coordinate.convertEquToHor(utcTime, longitude, latitude, equPos);

        binding.currentAlt.setText(horPos.getAltitudeDMS().getString(2));
        binding.currentAzi.setText(horPos.getAzimuthDMS().getString(2));

        String timeStr = Utility.dateTimeFormat.format(now.getTime());
        binding.location.setText(String.format("Lat: %.2f | Lon: %.2f\n%s", latitude, longitude, timeStr));
    }

    private void calculateObservationWindow() {
        if (ngcObject.getRA() == DOUBLE_NULL || ngcObject.getDeclination() == DOUBLE_NULL) return;

        Calendar utcTime = DateTime.getUTCTime(new GregorianCalendar());
        Calendar eventDate = DateTime.getDatePart(utcTime);
        EquatorialCoordinate equCoord = new EquatorialCoordinate(ngcObject.getRA(), ngcObject.getDeclination());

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