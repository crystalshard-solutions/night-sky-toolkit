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
import com.crystalshard.nightskytoolkit.contentprovider.BinaryStarsContentProvider;
import com.crystalshard.nightskytoolkit.data.BinaryStarDetailsResult;
import com.crystalshard.nightskytoolkit.database.BinaryStarsTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentBinaryStarsDetailsBinding;
import com.crystalshard.tables.BinaryStars;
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

public class BinaryStarsDetailsFragment extends Fragment {

    private FragmentBinaryStarsDetailsBinding binding;
    private final double DOUBLE_NULL = -99999.0d;

    private String objectId = "";
    private double latitude, longitude, prefTimezone;

    private BinaryStarDetailsResult starObject;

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
        binding = FragmentBinaryStarsDetailsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        SharedPreferences prefs = requireActivity().getSharedPreferences("user_info", Context.MODE_PRIVATE);
        objectId = prefs.getString("BinaryStarID", "");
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
        Uri uri = Uri.parse(BinaryStarsContentProvider.FETCH_URI + objectId);
        String[] projection = {"id", "name", "otherdesignations", "ra", "decl",
                BinaryStarsTable.COLUMN_MAGA, BinaryStarsTable.COLUMN_MAGB, "period", "sma",
                "inclination", "ascendingNode", "eccentricity", BinaryStarsTable.COLUMN_PERIASTRONTIME,
                BinaryStarsTable.COLUMN_PERIASTRONLONG, BinaryStarsTable.COLUMN_GRADE};

        try (Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                starObject = new BinaryStarDetailsResult(
                        String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow("id"))),
                        cursor.getString(cursor.getColumnIndexOrThrow("name")),
                        cursor.getString(cursor.getColumnIndexOrThrow("otherdesignations")),
                        cursor.isNull(cursor.getColumnIndexOrThrow("ra")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("ra")),
                        cursor.isNull(cursor.getColumnIndexOrThrow("decl")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("decl")),
                        cursor.isNull(cursor.getColumnIndexOrThrow(BinaryStarsTable.COLUMN_MAGA)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(BinaryStarsTable.COLUMN_MAGA)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(BinaryStarsTable.COLUMN_MAGB)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(BinaryStarsTable.COLUMN_MAGB)),
                        cursor.isNull(cursor.getColumnIndexOrThrow("period")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("period")),
                        cursor.isNull(cursor.getColumnIndexOrThrow("sma")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("sma")),
                        cursor.isNull(cursor.getColumnIndexOrThrow("inclination")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("inclination")),
                        cursor.isNull(cursor.getColumnIndexOrThrow("ascendingNode")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("ascendingNode")),
                        cursor.isNull(cursor.getColumnIndexOrThrow(BinaryStarsTable.COLUMN_PERIASTRONTIME)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(BinaryStarsTable.COLUMN_PERIASTRONTIME)),
                        cursor.isNull(cursor.getColumnIndexOrThrow("eccentricity")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("eccentricity")),
                        cursor.isNull(cursor.getColumnIndexOrThrow(BinaryStarsTable.COLUMN_PERIASTRONLONG)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(BinaryStarsTable.COLUMN_PERIASTRONLONG)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(BinaryStarsTable.COLUMN_GRADE))
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void populateStaticUi() {
        binding.name.setText(starObject.getName());
        binding.otherDesignations.setText(starObject.getOtherDesignations());

        binding.magA.setText(starObject.getMagnitudeA() != DOUBLE_NULL ? Utility.decimalShortFormat.format(starObject.getMagnitudeA()) : "---");
        binding.magB.setText(starObject.getMagnitudeB() != DOUBLE_NULL ? Utility.decimalShortFormat.format(starObject.getMagnitudeB()) : "---");

        binding.period.setText(starObject.getPeriod() != DOUBLE_NULL ? Utility.decimalLongFormat.format(starObject.getPeriod()) + " anos" : "---");
        binding.sma.setText(starObject.getSemiMajorAxis() != DOUBLE_NULL ? Utility.decimalLongFormat.format(starObject.getSemiMajorAxis()) + "'" : "---");
        binding.inclination.setText(starObject.getInclination() != DOUBLE_NULL ? Utility.decimalLongFormat.format(starObject.getInclination()) + "°" : "---");
        binding.eccentricity.setText(starObject.getEccentricity() != DOUBLE_NULL ? Utility.decimalLongFormat.format(starObject.getEccentricity()) : "---");
        binding.periastronDate.setText(starObject.getPeriastronDate() != DOUBLE_NULL ? Utility.decimalLongFormat.format(starObject.getPeriastronDate()) : "---");
        binding.periastronLong.setText(starObject.getPeriastronLong() != DOUBLE_NULL ? Utility.decimalLongFormat.format(starObject.getPeriastronLong()) + "°" : "---");
        binding.ascendingNode.setText(starObject.getAscendingNode() != DOUBLE_NULL ? Utility.decimalLongFormat.format(starObject.getAscendingNode()) + "°" : "---");

        binding.grade.setText(String.valueOf(starObject.getGrade()));

        // Cálculos de Separação e Ângulo Baseado no Ano Atual
        Calendar utcTime = DateTime.getUTCTime(new GregorianCalendar());
        double decimalYear = DateTime.getDecimalYear(utcTime);

        if (starObject.getPeriastronDate() != DOUBLE_NULL && starObject.getPeriod() != DOUBLE_NULL) {
            double separation = BinaryStars.getApparentSeparation(decimalYear, starObject.getPeriastronDate(), starObject.getPeriod(), starObject.getSemiMajorAxis(), starObject.getEccentricity(), starObject.getInclination(), starObject.getAscendingNode(), starObject.getPeriastronLong());
            binding.separation.setText(Utility.decimalShortFormat.format(separation) + "'");

            double posAngle = BinaryStars.getApparentAngle(decimalYear, starObject.getPeriastronDate(), starObject.getPeriod(), starObject.getSemiMajorAxis(), starObject.getEccentricity(), starObject.getInclination(), starObject.getAscendingNode(), starObject.getPeriastronLong());
            binding.posAngle.setText(new DMS(posAngle).getString(0));
        } else {
            binding.separation.setText("---");
            binding.posAngle.setText("---");
        }

        if (starObject.getRA() != DOUBLE_NULL && starObject.getDeclination() != DOUBLE_NULL) {
            binding.rightAscension.setText(new HMS(starObject.getRA()).getString(0));
            binding.declination.setText(new DMS(starObject.getDeclination()).getString(0));
        }

        calculateObservationWindow(utcTime);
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

    private void calculateObservationWindow(Calendar utcTime) {
        if (starObject.getRA() == DOUBLE_NULL || starObject.getDeclination() == DOUBLE_NULL) return;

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