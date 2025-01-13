package com.crystalshard.nightskytoolkit.ui.general;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.MessierContentProvider;
import com.crystalshard.nightskytoolkit.data.WhatsUpResult;
import com.crystalshard.nightskytoolkit.database.MessierTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentWhatsUpNowBinding;
import com.crystalshard.tables.Coordinate;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.EclipseData;
import com.crystalshard.tables.Eclipses;
import com.crystalshard.tables.EquatorialCoordinate;
import com.crystalshard.tables.HorizonCoordinate;
import com.crystalshard.tables.Moon;
import com.crystalshard.tables.PlanetConstants;
import com.crystalshard.tables.PlanetEnum;
import com.crystalshard.tables.Planets;
import com.crystalshard.tables.Sun;
import com.crystalshard.utils.Utility;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;

public class WhatsUpNowFragment extends Fragment {

    private FragmentWhatsUpNowBinding binding;
    private double DOUBLE_NULL = -99999.0d;
    PlanetConstants planetConstants = new PlanetConstants();
    Double latitude, longitude;
    boolean useDMS;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentWhatsUpNowBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        double mag;
        String messierString;
        String planetString;
        String moonString;
        GregorianCalendar currentTime = new GregorianCalendar();
        Calendar utcDate = DateTime.getUTCTime(currentTime);

        latitude = (double) requireActivity().getSharedPreferences("app_preferences", requireContext().MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireActivity().getSharedPreferences("app_preferences", requireContext().MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);
        useDMS = requireActivity().getSharedPreferences("app_preferences", requireContext().MODE_PRIVATE).getBoolean("use_dms", true);

        ArrayList<WhatsUpResult> eventList = new ArrayList<>();

        HorizonCoordinate sunHorPos = Coordinate.convertEquToHor(utcDate, longitude, latitude, Sun.getApparentSunPos(utcDate));
        if (sunHorPos.altitude > 0.0d) {
            if (useDMS) {
                eventList.add(new WhatsUpResult(getResources().getString(R.string.sun) + "<br/>" + getResources().getString(R.string.alt) + ": " + sunHorPos.getAltitudeDMS().getString(2) + " " + getResources().getString(R.string.azim) + ": " + sunHorPos.getAzimuthDMS().getString(2), "Ephemerides-" + getResources().getString(R.string.sun)));
            } else {
                eventList.add(new WhatsUpResult(getResources().getString(R.string.sun) + "<br/>" + getResources().getString(R.string.alt) + ": " + Utility.decimalLongFormat.format(sunHorPos.altitude) + "° " + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(sunHorPos.azimuth) + "°", "Ephemerides-" + getResources().getString(R.string.sun)));
            }
        }
        HorizonCoordinate moonHorPos = Coordinate.convertEquToHor(utcDate, longitude, latitude, Moon.getApparentMoonPos(utcDate));
        double moonPhase = Moon.getMoonPhase(utcDate);
        String moonPhaseText = Moon.getMoonStage(getActivity().getApplicationContext(), Moon.getMoonAge(utcDate));
        if (moonHorPos.altitude > 0.0d) {
            String moonString2 = getResources().getString(R.string.moon) + "<br/>" + getResources().getString(R.string.phase) + ": " + Utility.decimalShortFormat.format(100.0d * moonPhase) + "% " + moonPhaseText;
            if (useDMS) {
                moonString = moonString2 + "<br/>" + getResources().getString(R.string.alt) + ": " + moonHorPos.getAltitudeDMS().getString(2) + " " + getResources().getString(R.string.azim) + ": " + moonHorPos.getAzimuthDMS().getString(2);
            } else {
                moonString = moonString2 + "<br/>" + getResources().getString(R.string.alt) + ": " + Utility.decimalLongFormat.format(moonHorPos.altitude) + "° " + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(moonHorPos.azimuth) + "°";
            }
            eventList.add(new WhatsUpResult(moonString, "Ephemerides-" + getResources().getString(R.string.moon)));
        }
        for (int i = 0; i < 8; i++) {
            if (i != 2) {
                HorizonCoordinate planetHorPos = Coordinate.convertEquToHor(utcDate, longitude, latitude, Planets.getApparentEquPos(utcDate, PlanetEnum.values()[i]));
                double planetMag = Planets.getMagnitude(utcDate, PlanetEnum.values()[i]);
                if (planetHorPos.altitude > 0.0d) {
                    String planetString2 = getResources().getString(this.planetConstants.planets[i].name) + "<br/>" + getResources().getString(R.string.mag) + ": " + Utility.decimalShortFormat.format(planetMag);
                    if (useDMS) {
                        planetString = planetString2 + "<br/>" + getResources().getString(R.string.alt) + ": " + planetHorPos.getAltitudeDMS().getString(2) + " " + getResources().getString(R.string.azim) + ": " + planetHorPos.getAzimuthDMS().getString(2);
                    } else {
                        planetString = planetString2 + "<br/>" + getResources().getString(R.string.alt) + ": " + Utility.decimalLongFormat.format(planetHorPos.altitude) + "° " + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(planetHorPos.azimuth) + "°";
                    }
                    eventList.add(new WhatsUpResult(planetString, "Ephemerides-" + getResources().getString(this.planetConstants.planets[i].name)));
                }
            }
        }
        List<EclipseData> eclipses = Eclipses.getLunarEclipses(getActivity().getApplicationContext(), utcDate.get(1));
        for (int i2 = 0; i2 < eclipses.size(); i2++) {
            if (eclipses.get(i2).firstContactPenumbra.getTimeInMillis() < utcDate.getTimeInMillis() && eclipses.get(i2).lastContactPenumbra.getTimeInMillis() > utcDate.getTimeInMillis()) {
                eventList.add(new WhatsUpResult(getResources().getString(R.string.lunar_eclipse_between).replace("{0}", Utility.timeFormat.format(eclipses.get(i2).firstContactPenumbra.getTime())).replace("{1}", Utility.timeFormat.format(eclipses.get(i2).lastContactPenumbra.getTime())) + "<br/>" + getResources().getString(R.string.lunar_eclipse_max).replace("{0}", Utility.timeFormat.format(eclipses.get(i2).maximumEclipse.getTime())), "Eclipse"));
            }
        }
        Uri uri = MessierContentProvider.ALL_URI;
        String[] projection = {MessierTable.COLUMN_ID, MessierTable.COLUMN_NAME, MessierTable.COLUMN_OTHERDESIGNATIONS, MessierTable.COLUMN_TYPE, MessierTable.COLUMN_MAG, MessierTable.COLUMN_RA, MessierTable.COLUMN_DECLINATION};
        Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            do {
                HorizonCoordinate messierHorPos = Coordinate.convertEquToHor(utcDate, longitude, latitude, new EquatorialCoordinate(cursor.isNull(cursor.getColumnIndexOrThrow("ra")) ? this.DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("ra")), cursor.isNull(cursor.getColumnIndexOrThrow("decl")) ? this.DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("decl"))));
                if (messierHorPos.altitude > 0.0d) {
                    String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                    String id = String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                    String other = cursor.getString(cursor.getColumnIndexOrThrow("otherdesignations"));
                    String type = cursor.getString(cursor.getColumnIndexOrThrow("type"));
                    if (cursor.isNull(cursor.getColumnIndexOrThrow("mag"))) {
                        mag = this.DOUBLE_NULL;
                    } else {
                        mag = cursor.getDouble(cursor.getColumnIndexOrThrow("mag"));
                    }
                    String messierString2 = name;
                    if (other != null && other.length() > 0) {
                        messierString2 = messierString2 + " (" + other.replace("|", " | ") + ")";
                    }
                    String messierString3 = messierString2 + "<br/>" + type + " ";
                    if (mag != this.DOUBLE_NULL) {
                        messierString3 = messierString3 + " " + getResources().getString(R.string.mag) + ": " + Utility.decimalShortFormat.format(mag);
                    }
                    if (useDMS) {
                        messierString = messierString3 + "<br/>" + getResources().getString(R.string.alt) + ": " + messierHorPos.getAltitudeDMS().getString(2) + " " + getResources().getString(R.string.azim) + ": " + messierHorPos.getAzimuthDMS().getString(2);
                    } else {
                        messierString = messierString3 + "<br/>" + getResources().getString(R.string.alt) + ": " + Utility.decimalLongFormat.format(messierHorPos.altitude) + "° " + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(messierHorPos.azimuth) + "°";
                    }
                    eventList.add(new WhatsUpResult(messierString, "Messier-" + id));
                }
            } while (cursor.moveToNext());
            cursor.close();
        }
        eventList.add(new WhatsUpResult(" <br/> ","Filler"));

        // Colocando o resultado no RecycleView
        binding.rv.setLayoutManager(new LinearLayoutManager(getContext()));
        WhatsUpNowAdapter adapter = new WhatsUpNowAdapter(eventList);
        binding.rv.setAdapter(adapter);

        // Campo inferior da view
        int latint = (int) (latitude * 1000);
        float lat = (float) latint / 1000;
        int lonint = (int) (longitude * 1000);
        float lon = (float) lonint / 1000;
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy HH:mm:ss z", Locale.getDefault());
        binding.location.setText("Latitude: " + lat + ", Longitude: " + lon + "\n" + sdf.format(currentTime.getTime()));

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}