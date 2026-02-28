package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import static android.content.Context.MODE_PRIVATE;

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
import com.crystalshard.nightskytoolkit.contentprovider.SatellitesContentProvider;
import com.crystalshard.nightskytoolkit.data.SatelliteDetailsResult;
import com.crystalshard.nightskytoolkit.database.SatellitesTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentSatelliteDetailsBinding;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.SatelliteECITime;
import com.crystalshard.tables.SatelliteGeoCoord;
import com.crystalshard.tables.SatelliteOrbit;
import com.crystalshard.tables.SatelliteTopoCoord;
import com.crystalshard.tables.Satellites;
import com.crystalshard.utils.DrawSatelliteOrbitView;
import com.crystalshard.utils.Utility;

import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SatelliteDetailsFragment extends Fragment {

    public SatelliteDetailsFragment() {}

    private FragmentSatelliteDetailsBinding binding;
    private SatelliteDetailsResult currentSatellite;

    // Orbit principal (usada agora em Background)
    private SatelliteOrbit mainOrbit;

    private double r_inc, r_ecc, r_mm, r_bstar, r_per, r_asc, r_ma, r_epoch;
    private String table, noradId;
    Double latitude, longitude;
    boolean suspendUpdate = false;
    boolean useDMS;

    Handler handler = new Handler(Looper.getMainLooper());
    private final ExecutorService trackExecutor = Executors.newSingleThreadExecutor();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSatelliteDetailsBinding.inflate(inflater, container, false);

        SharedPreferences prefs = requireActivity().getSharedPreferences("satellite_info", MODE_PRIVATE);
        table = prefs.getString("table", null);
        noradId = prefs.getString("noradId", null);

        SharedPreferences userPrefs = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE);
        latitude = (double) userPrefs.getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) userPrefs.getFloat("prefLastKnownLongitude", 0.0F);

        useDMS = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_dms", true);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        suspendUpdate = false;

        updatedDisplay();

        if (currentSatellite == null) return;

        // UI Estática
        binding.name.setText(currentSatellite.getName());
        for (Map.Entry<String, String> entry : SatellitesTable.tablesMap.entrySet()){
            if(Objects.equals(table, entry.getValue())){
                binding.type.setText(entry.getKey());
            }
        }
        binding.classification.setText(currentSatellite.getClassification());
        binding.noradId.setText(currentSatellite.getNoradId());
        binding.identifier.setText(currentSatellite.getInternationalIdentifier());

        // --- EXIBIR DATA DA TABELA (SALVA NO SHAREDPREFERENCES) ---
        SharedPreferences updatePrefs = requireActivity().getSharedPreferences("satellite_update_prefs", MODE_PRIVATE);
        long lastUpdateMillis = updatePrefs.getLong("last_update_timestamp", 0);

        if (lastUpdateMillis > 0) {
            Date date = new Date(lastUpdateMillis);
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
            binding.lastUpdate.setText(sdf.format(date));
        } else {
            binding.lastUpdate.setText("Unknown");
        }
        // ----------------------------------------------------------

        try {
            double epochJD = Double.parseDouble(currentSatellite.getEpoch());
            Calendar epochDate = DateTime.getDateFromJD(epochJD);
            binding.epoch.setText(Utility.dateTimeFormat.format(epochDate.getTime()));
        } catch (Exception e) {
            binding.epoch.setText("-");
        }

        if(useDMS){
            binding.inclination.setText(new DMS(currentSatellite.getInclination()).getString(0));
            binding.ascnode.setText(new DMS(currentSatellite.getAscendingNode()).getString(0));
            binding.agrperigee.setText(new DMS(currentSatellite.getPerigeeLongitude()).getString(0));
            binding.meanAnomaly.setText(new DMS(currentSatellite.getMeanAnomaly()).getString(0));
        } else {
            binding.inclination.setText(Utility.decimalLongFormat.format(currentSatellite.getInclination()) + "°");
            binding.ascnode.setText(Utility.decimalLongFormat.format(currentSatellite.getAscendingNode()) + "°");
            binding.agrperigee.setText(Utility.decimalLongFormat.format(currentSatellite.getPerigeeLongitude()) + "°");
            binding.meanAnomaly.setText(Utility.decimalLongFormat.format(currentSatellite.getMeanAnomaly()) + "°");
        }

        binding.meanMotion.setText(Utility.decimalShortFormat.format(currentSatellite.getMeanMotion()) + " rev/day");
        binding.eccentricity.setText(Utility.decimalLongFormat.format(currentSatellite.getEccentricity()));

        if (mainOrbit != null) {
            binding.sma.setText(Utility.decimalShortFormat.format(mainOrbit.axisSemiMajorKM) + " km");
            binding.peregee.setText(Utility.decimalShortFormat.format(mainOrbit.perigeeKM) + " km");
            binding.period.setText(Utility.decimalShortFormat.format(mainOrbit.period / 60.0d) + " minutes");
            binding.maxMag.setText(Utility.decimalShortFormat.format(Satellites.getMagnitude(mainOrbit.apogeeKM)));

            // Inicia cálculo do rastro
            calculateTrackInBackground();
        }

        handler.postDelayed(runnable, 1000);
    }

    private void calculateTrackInBackground() {
        if (binding.drawingSurfaceView instanceof DrawSatelliteOrbitView) {
            trackExecutor.execute(() -> {
                try {
                    SatelliteOrbit bgOrbit = new SatelliteOrbit(r_inc, r_ecc, r_mm, r_bstar, r_per, r_asc, r_ma, r_epoch);

                    if (bgOrbit.period <= 0 || Double.isNaN(bgOrbit.period)) return;

                    List<SatelliteGeoCoord> points = new ArrayList<>();
                    double currentJD = DateTime.getJulianDay(DateTime.getUTCTime(new GregorianCalendar()));

                    int steps = 120;
                    double timeIncrement = (bgOrbit.period / 86400.0d) / (double) steps;

                    double loopJD = currentJD;
                    for (int i = 0; i <= steps; i++) {
                        SatelliteECITime pos = bgOrbit.getPositionFromJD(loopJD);
                        if (pos != null) {
                            points.add(new SatelliteGeoCoord(pos, loopJD));
                        }
                        loopJD += timeIncrement;
                    }

                    if (getActivity() != null) {
                        final List<SatelliteGeoCoord> finalPoints = points;
                        getActivity().runOnUiThread(() -> {
                            if (binding != null && binding.drawingSurfaceView instanceof DrawSatelliteOrbitView) {
                                ((DrawSatelliteOrbitView) binding.drawingSurfaceView).setTrackPoints(finalPoints);
                                ((DrawSatelliteOrbitView) binding.drawingSurfaceView).drawSatellite = true;
                            }
                        });
                    }
                } catch (Exception ignored) {}
            });
        }
    }

    private final Runnable runnable = new Runnable() {
        public void run() {
            if (!suspendUpdate && getActivity() != null) {

                trackExecutor.execute(() -> {
                    try {
                        if (mainOrbit == null) return;

                        Calendar currentTime = new GregorianCalendar();
                        Calendar utcTime = DateTime.getUTCTime(currentTime);

                        SatelliteECITime eciTime = mainOrbit.getPosition(utcTime);

                        if (eciTime == null) return;

                        SatelliteGeoCoord geoCoord = new SatelliteGeoCoord(eciTime, DateTime.getJulianDay(utcTime));
                        SatelliteTopoCoord topoCoord = mainOrbit.getLookAngle(eciTime, longitude, latitude);

                        if (getActivity() != null) {
                            getActivity().runOnUiThread(() -> {
                                if (binding == null) return;

                                String latLongText = getResources().getString(R.string.latlong) + " " + Utility.coordDecimalFormat.format(latitude) + "," + Utility.coordDecimalFormat.format(longitude);

                                // ATENÇÃO: removi a linha que atualizava lastUpdate aqui.
                                // Se você quiser mostrar a hora atual em OUTRO lugar, crie um novo TextView.
                                binding.location.setText(latLongText + "\n" + Utility.dateTimeFormatZoned.format(currentTime.getTime()));

                                binding.eciPosition.setText("(" + Utility.decimalShortFormat.format(eciTime.position.X) + ", " +
                                        Utility.decimalShortFormat.format(eciTime.position.Y) + ", " +
                                        Utility.decimalShortFormat.format(eciTime.position.Z) + ") km");

                                binding.eciValocity.setText("(" + Utility.decimalShortFormat.format(eciTime.velocity.X) + ", " +
                                        Utility.decimalShortFormat.format(eciTime.velocity.Y) + ", " +
                                        Utility.decimalShortFormat.format(eciTime.velocity.Z) + ") km/s");

                                if (useDMS) {
                                    binding.geoLatitude.setText(new DMS(geoCoord.latitudeDeg).getString(0));
                                    binding.geoLongitude.setText(new DMS(geoCoord.longitudeDeg).getString(0));
                                } else {
                                    binding.geoLatitude.setText(Utility.decimalLongFormat.format(geoCoord.latitudeDeg) + "°");
                                    binding.geoLongitude.setText(Utility.decimalLongFormat.format(geoCoord.longitudeDeg) + "°");
                                }
                                binding.geoAltitude.setText(Utility.decimalShortFormat.format(geoCoord.altitude) + " km");

                                if (useDMS) {
                                    binding.azimuth.setText(new DMS(topoCoord.azimuthDeg).getString(0));
                                    binding.elevation.setText(new DMS(topoCoord.elevationDeg).getString(0));
                                } else {
                                    binding.azimuth.setText(Utility.decimalLongFormat.format(topoCoord.azimuthDeg) + "°");
                                    binding.elevation.setText(Utility.decimalLongFormat.format(topoCoord.elevationDeg) + "°");
                                }
                                binding.range.setText(Utility.decimalShortFormat.format(topoCoord.range) + " km");
                                binding.rangeRate.setText(Utility.decimalShortFormat.format(topoCoord.rangeRate) + " km/s");

                                if (binding.drawingSurfaceView instanceof DrawSatelliteOrbitView) {
                                    ((DrawSatelliteOrbitView) binding.drawingSurfaceView).setCurrentSatellitePosition(geoCoord);
                                }
                            });
                        }
                    } catch (Exception ignored) {}
                });
            }
            handler.postDelayed(this, 1000);
        }
    };

    public void updatedDisplay() {
        Uri uri;
        String str = "";
        try { str = URLEncoder.encode(noradId, "utf-8"); } catch (Exception ignored) {}

        uri = Uri.parse(SatellitesContentProvider.SEARCHTYPE_URI + str);

        String[] projection = {
                SatellitesTable.COLUMN_NAME, SatellitesTable.COLUMN_INTERNATIONALIDENTIFIER, SatellitesTable.COLUMN_EPOCHJD,
                SatellitesTable.COLUMN_MEANMOTION, SatellitesTable.COLUMN_ECCENTRICITY, SatellitesTable.COLUMN_INCLINATION,
                SatellitesTable.COLUMN_ASCENDINGNODE, SatellitesTable.COLUMN_PERIGEELONGITUDE, SatellitesTable.COLUMN_MEANANOMALY,
                SatellitesTable.COLUMN_CLASSIFICATION_TYPE, SatellitesTable.COLUMN_NORADID, SatellitesTable.COLUMN_EPOCHREVNUMBER,
                SatellitesTable.COLUMN_BSTAR, SatellitesTable.COLUMN_FIRSTDERIVATIVEMEANMOTION, SatellitesTable.COLUMN_SECONDDERIVATIVEMEANMOTION,
                SatellitesTable.COLUMN_CLASS
        };

        SatellitesTable.setTable(table);
        Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            String name = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_NAME));
            String identifier = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_INTERNATIONALIDENTIFIER));

            r_epoch = cursor.getDouble(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_EPOCHJD));
            r_mm = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_MEANMOTION)));
            r_ecc = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_ECCENTRICITY)));
            r_inc = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_INCLINATION)));
            r_asc = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_ASCENDINGNODE)));
            r_per = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_PERIGEELONGITUDE)));
            r_ma = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_MEANANOMALY)));
            r_bstar = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_BSTAR)));

            String classification = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_CLASSIFICATION_TYPE));
            String noradID = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_NORADID));
            double epochVNo = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_EPOCHREVNUMBER)));
            double dot = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_FIRSTDERIVATIVEMEANMOTION)));
            double dDot = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_SECONDDERIVATIVEMEANMOTION)));

            this.currentSatellite = new SatelliteDetailsResult(name, identifier, String.valueOf(r_epoch), r_mm, r_ecc, r_inc, r_asc, r_per, r_ma, 0, classification, noradID, epochVNo, r_bstar, dot, dDot);

            this.mainOrbit = new SatelliteOrbit(r_inc, r_ecc, r_mm, r_bstar, r_per, r_asc, r_ma, r_epoch);

            cursor.close();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        suspendUpdate = true;
        handler.removeCallbacks(runnable);
        trackExecutor.shutdownNow(); // Força parada imediata
        binding = null;
    }
}