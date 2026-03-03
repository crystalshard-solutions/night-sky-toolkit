package com.crystalshard.nightskytoolkit.ui.solar_system;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.NEAContentProvider;
import com.crystalshard.nightskytoolkit.data.NEADetailsResult;
import com.crystalshard.nightskytoolkit.database.NEATable;
import com.crystalshard.nightskytoolkit.databinding.FragmentNearEarthAsteroidDetailsBinding;
import com.crystalshard.tables.Coordinate;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.EquatorialCoordinate;
import com.crystalshard.tables.HMS;
import com.crystalshard.tables.HorizonCoordinate;
import com.crystalshard.tables.MinorPlanets;
import com.crystalshard.utils.Utility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NearEarthAsteroidDetailsFragment extends Fragment {

    public NearEarthAsteroidDetailsFragment() {}

    private FragmentNearEarthAsteroidDetailsBinding binding;
    private NEADetailsResult currentNEA;

    private String neaId;
    private Double latitude, longitude;
    private double prefTimezone = 0.0d;
    private double timezone;
    private boolean suspendUpdate = false;
    private boolean useDMS;
    private final double DOUBLE_NULL = -99999.0d;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final ExecutorService calcExecutor = Executors.newSingleThreadExecutor();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentNearEarthAsteroidDetailsBinding.inflate(inflater, container, false);

        SharedPreferences prefs = requireActivity().getSharedPreferences("nea_info", MODE_PRIVATE);
        neaId = prefs.getString("neaId", null);

        SharedPreferences userPrefs = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE);
        latitude = (double) userPrefs.getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) userPrefs.getFloat("prefLastKnownLongitude", 0.0F);
        prefTimezone = (double) userPrefs.getFloat("prefTimezone", 0.0F);

        useDMS = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_dms", true);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        suspendUpdate = false;

        loadNEAData();

        if (currentNEA == null) return;

        // --- PREENCHIMENTO DOS DADOS ESTÁTICOS ---
        binding.name.setText(currentNEA.getName());
        binding.absoluteMag.setText(Utility.decimalShortFormat.format(currentNEA.getAbsoluteMagnitude()));
        binding.slopeParameter.setText(Utility.decimalShortFormat.format(currentNEA.getSlopeParameter()));
        binding.perihelionDistance.setText(Utility.decimalShortFormat.format(currentNEA.getPerihelionDistance()) + " AU");

        if (currentNEA.getPeriod() != DOUBLE_NULL) {
            binding.period.setText(Utility.decimalLongFormat.format(currentNEA.getPeriod()) + " years");
            binding.semiMajorAxis.setText(Utility.decimalShortFormat.format(currentNEA.getSemiMajorAxis()) + " AU");

            // Lógica legada adaptada: Projetar a próxima data de periélio
            Calendar utcTime = DateTime.getUTCTime(new GregorianCalendar());
            double peridateJD = currentNEA.getPerihelionJD();
            double curDateJD = DateTime.getJulianDay(utcTime);
            while (peridateJD < curDateJD) {
                peridateJD += currentNEA.getPeriod() * 365.2422d;
            }
            binding.nextPerihelionDate.setText(Utility.dateShortFormat.format(DateTime.getDateFromJD(peridateJD).getTime()));
        } else {
            binding.period.setText("---");
            binding.semiMajorAxis.setText("---");
            binding.nextPerihelionDate.setText(Utility.dateShortFormat.format(currentNEA.getPerihelionUTCDate().getTime()));
        }

        if (useDMS) {
            binding.inclination.setText(new DMS(currentNEA.getInclination()).getString(0));
            binding.ascnode.setText(new DMS(currentNEA.getAscendingNode()).getString(0));
            binding.perihelionLongitude.setText(new DMS(currentNEA.getPerihelionLongitude()).getString(0));
        } else {
            binding.inclination.setText(Utility.decimalLongFormat.format(currentNEA.getInclination()) + "°");
            binding.ascnode.setText(Utility.decimalLongFormat.format(currentNEA.getAscendingNode()) + "°");
            binding.perihelionLongitude.setText(Utility.decimalLongFormat.format(currentNEA.getPerihelionLongitude()) + "°");
        }

        binding.eccentricity.setText(Utility.decimalLongFormat.format(currentNEA.getEccentricity()));

        SharedPreferences updatePrefs = requireActivity().getSharedPreferences("nea_update_prefs", MODE_PRIVATE);
        long lastUpdateMillis = updatePrefs.getLong("last_update_timestamp", System.currentTimeMillis());
        binding.lastUpdate.setText(new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date(lastUpdateMillis)));

        handler.post(runnable);
    }

    private final Runnable runnable = new Runnable() {
        public void run() {
            if (!suspendUpdate && getActivity() != null) {
                calcExecutor.execute(() -> {
                    try {
                        Calendar currentTime = new GregorianCalendar();
                        Calendar utcTime = DateTime.getUTCTime(currentTime);
                        timezone = DateTime.getTimezone(currentTime);

                        if (currentNEA.getPeriod() == DOUBLE_NULL) return;

                        // Cálculo das coordenadas equatoriais aparentes (elípticas)
                        EquatorialCoordinate equPos = MinorPlanets.getApparentEquPos(
                                utcTime, currentNEA.getPerihelionUTCDate(), currentNEA.getPeriod() * 365.2422d,
                                currentNEA.getEccentricity(), currentNEA.getSemiMajorAxis(), currentNEA.getAscendingNode(),
                                currentNEA.getPerihelionLongitude(), currentNEA.getInclination()
                        );

                        double sunDistCalc = MinorPlanets.getOrbitRadius(utcTime, currentNEA.getPerihelionUTCDate(), currentNEA.getPeriod() * 365.2422d, currentNEA.getEccentricity(), currentNEA.getSemiMajorAxis());
                        double earthDistCalc = MinorPlanets.getDistanceToEarth(utcTime, currentNEA.getPerihelionUTCDate(), currentNEA.getPeriod() * 365.2422d, currentNEA.getEccentricity(), currentNEA.getSemiMajorAxis(), currentNEA.getAscendingNode(), currentNEA.getPerihelionLongitude(), currentNEA.getInclination());

                        String distSun = Utility.decimalShortFormat.format(sunDistCalc) + " AU";
                        String distEarth = Utility.decimalShortFormat.format(earthDistCalc) + " AU";

                        String riseTimeRaw = MinorPlanets.getRise(utcTime, timezone, longitude, latitude, currentNEA.getPerihelionUTCDate(), currentNEA.getPeriod() * 365.2422d, currentNEA.getEccentricity(), currentNEA.getSemiMajorAxis(), currentNEA.getAscendingNode(), currentNEA.getPerihelionLongitude(), currentNEA.getInclination());
                        String transitTimeRaw = MinorPlanets.getTransit(utcTime, timezone, longitude, latitude, currentNEA.getPerihelionUTCDate(), currentNEA.getPeriod() * 365.2422d, currentNEA.getEccentricity(), currentNEA.getSemiMajorAxis(), currentNEA.getAscendingNode(), currentNEA.getPerihelionLongitude(), currentNEA.getInclination());
                        String setTimeRaw = MinorPlanets.getSet(utcTime, timezone, longitude, latitude, currentNEA.getPerihelionUTCDate(), currentNEA.getPeriod() * 365.2422d, currentNEA.getEccentricity(), currentNEA.getSemiMajorAxis(), currentNEA.getAscendingNode(), currentNEA.getPerihelionLongitude(), currentNEA.getInclination());

                        String finalRise = formatRiseSetTransit(utcTime, riseTimeRaw, equPos, false);
                        String finalTransit = formatRiseSetTransit(utcTime, transitTimeRaw, equPos, true);
                        String finalSet = formatRiseSetTransit(utcTime, setTimeRaw, equPos, false);

                        if (getActivity() != null) {
                            getActivity().runOnUiThread(() -> {
                                if (binding == null) return;

                                String latLongText = getResources().getString(R.string.latlong) + " " + Utility.coordDecimalFormat.format(latitude) + "," + Utility.coordDecimalFormat.format(longitude);
                                binding.location.setText(latLongText + "\n" + Utility.dateTimeFormatZoned.format(currentTime.getTime()));

                                binding.distanceFromEarth.setText(distEarth);
                                binding.distanceToSun.setText(distSun);

                                binding.rise.setText(Html.fromHtml(finalRise, Html.FROM_HTML_MODE_COMPACT));
                                binding.transit.setText(Html.fromHtml(finalTransit, Html.FROM_HTML_MODE_COMPACT));
                                binding.set.setText(Html.fromHtml(finalSet, Html.FROM_HTML_MODE_COMPACT));

                                if (equPos != null) {
                                    if (useDMS) {
                                        binding.rightAscention.setText(new HMS(equPos.rightAscension).getString(0));
                                        binding.declination.setText(new DMS(equPos.declination).getString(0));
                                    } else {
                                        binding.rightAscention.setText(Utility.decimalLongFormat.format(equPos.rightAscension) + "h");
                                        binding.declination.setText(Utility.decimalLongFormat.format(equPos.declination) + "°");
                                    }

                                    HorizonCoordinate horPos = Coordinate.convertEquToHor(utcTime, longitude, latitude, equPos);
                                    if (useDMS) {
                                        binding.currentAlt.setText(horPos.getAltitudeDMS().getString(2));
                                        binding.currentAzi.setText(horPos.getAzimuthDMS().getString(2));
                                    } else {
                                        binding.currentAlt.setText(Utility.decimalLongFormat.format(horPos.altitude) + "°");
                                        binding.currentAzi.setText(Utility.decimalLongFormat.format(horPos.azimuth) + "°");
                                    }
                                }
                            });
                        }
                    } catch (Exception ignored) {}
                });
            }
            handler.postDelayed(this, 1000);
        }
    };

    private String formatRiseSetTransit(Calendar utcTime, String timeStr, EquatorialCoordinate equPos, boolean isTransit) {
        if (timeStr == null || timeStr.equals("---") || equPos == null) return timeStr;

        Calendar eventTime = DateTime.getUTCTimeFromString(utcTime, timeStr, prefTimezone);
        if (eventTime != null) {
            HorizonCoordinate coords = Coordinate.convertEquToHor(eventTime, longitude, latitude, equPos);
            String coordStr;
            String prefix = isTransit ? "Alt: " : "Az: "; // Trânsito exibe Altitude, Nascer/Pôr exibe Azimute

            if (useDMS) {
                coordStr = isTransit ? coords.getAltitudeDMS().getString(2) : coords.getAzimuthDMS().getString(2);
            } else {
                coordStr = Utility.decimalLongFormat.format(isTransit ? coords.altitude : coords.azimuth) + "°";
            }
            return timeStr + "<br/>(" + prefix + coordStr + ")";
        }
        return timeStr;
    }

    private void loadNEAData() {
        if (neaId == null) return;

        // Se o seu NEAContentProvider tiver FETCH_URI mapeado, use ele.
        // Caso contrário, altere para buscar no CONTENT_URI com selection: NEATable.COLUMN_ID + "=?"
        Uri uri = Uri.parse(NEAContentProvider.FETCH_URI + neaId);

        String[] projection = {
                NEATable.COLUMN_ID, NEATable.COLUMN_NAME, NEATable.COLUMN_PERIHELIONJD,
                NEATable.COLUMN_PERIHELIONLONGITUDE, NEATable.COLUMN_ASCENDINGNODE, NEATable.COLUMN_INCLINATION,
                NEATable.COLUMN_PERIOD, NEATable.COLUMN_ABSOLUTEMAGNITUDE, NEATable.COLUMN_SLOPEPARAMETER,
                NEATable.COLUMN_ECCENTRICITY, NEATable.COLUMN_SEMIMAJORAXIS
        };

        try (Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                String id = String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(NEATable.COLUMN_ID)));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(NEATable.COLUMN_NAME));
                double perihelionJD = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_PERIHELIONJD)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_PERIHELIONJD));
                double perihelionLong = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_PERIHELIONLONGITUDE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_PERIHELIONLONGITUDE));
                double ascNode = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_ASCENDINGNODE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_ASCENDINGNODE));
                double inc = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_INCLINATION)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_INCLINATION));
                double period = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_PERIOD)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_PERIOD));
                double absMag = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_ABSOLUTEMAGNITUDE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_ABSOLUTEMAGNITUDE));
                double slope = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_SLOPEPARAMETER)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_SLOPEPARAMETER));
                double ecc = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_ECCENTRICITY)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_ECCENTRICITY));
                double sma = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_SEMIMAJORAXIS)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_SEMIMAJORAXIS));

                this.currentNEA = new NEADetailsResult(id, name, perihelionJD, perihelionLong, ascNode, inc, period, absMag, slope, ecc, sma);
            }
        } catch (Exception e) {
            Log.e("NEAData", "Erro ao recuperar dados: " + e.getMessage());
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        suspendUpdate = true;
        handler.removeCallbacks(runnable);
        calcExecutor.shutdownNow();
        binding = null;
    }
}