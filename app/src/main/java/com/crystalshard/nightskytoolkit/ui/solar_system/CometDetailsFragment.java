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
import com.crystalshard.nightskytoolkit.contentprovider.CometsContentProvider;
import com.crystalshard.nightskytoolkit.data.CometDetailsResult;
import com.crystalshard.nightskytoolkit.database.CometsTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentCometDetailsBinding;
import com.crystalshard.tables.Coordinate;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.EquatorialCoordinate;
import com.crystalshard.tables.HMS;
import com.crystalshard.tables.HorizonCoordinate;
import com.crystalshard.tables.MinorPlanets;
import com.crystalshard.utils.Utility;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CometDetailsFragment extends Fragment {

    public CometDetailsFragment() {}

    private FragmentCometDetailsBinding binding;
    private CometDetailsResult currentComet;

    private String cometId;
    private Double latitude, longitude;
    private double prefTimezone = 0.0d;
    private double timezone;
    private boolean suspendUpdate = false;
    private boolean useDMS;
    private double DOUBLE_NULL = -99999.0d;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final ExecutorService calcExecutor = Executors.newSingleThreadExecutor();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCometDetailsBinding.inflate(inflater, container, false);

        SharedPreferences prefs = requireActivity().getSharedPreferences("comet_info", MODE_PRIVATE);
        cometId = prefs.getString("cometName", null);
        Log.d("Colecting", cometId);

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

        loadCometData();

        if (currentComet == null) return;

        // --- PREENCHIMENTO DOS DADOS ESTÁTICOS ---
        binding.name.setText(currentComet.getName());
        binding.type.setText(currentComet.getType());
        binding.absoluteMag.setText(Utility.decimalShortFormat.format(currentComet.getAbsoluteMagnitude()));
        binding.slopeParameter.setText(Utility.decimalShortFormat.format(currentComet.getSlopeParameter()));

        binding.nextPerihelionMag.setText(Utility.decimalShortFormat.format(currentComet.getPerihelionDistance()) + " AU");
        binding.period.setText(currentComet.getPeriod() != DOUBLE_NULL ? Utility.decimalShortFormat.format(currentComet.getPeriod()) + " years" : "Non-periodic");

        if (useDMS) {
            binding.inclination.setText(new DMS(currentComet.getInclination()).getString(0));
            binding.ascnode.setText(new DMS(currentComet.getAscendingNode()).getString(0));
            binding.perihelionLongitude.setText(new DMS(currentComet.getPerihelionLongitude()).getString(0));
        } else {
            binding.inclination.setText(Utility.decimalLongFormat.format(currentComet.getInclination()) + "°");
            binding.ascnode.setText(Utility.decimalLongFormat.format(currentComet.getAscendingNode()) + "°");
            binding.perihelionLongitude.setText(Utility.decimalLongFormat.format(currentComet.getPerihelionLongitude()) + "°");
        }

        if (currentComet.getPeriod() != DOUBLE_NULL) {
            binding.semiMajorAxis.setText(Utility.decimalLongFormat.format(currentComet.getSemiMajorAxis()) + " AU");
        } else {
            binding.semiMajorAxis.setText("---");
        }
        binding.eccentricity.setText(Utility.decimalLongFormat.format(currentComet.getEccentricity()));

        SharedPreferences updatePrefs = requireActivity().getSharedPreferences("comet_update_prefs", MODE_PRIVATE);
        long lastUpdateMillis = updatePrefs.getLong("last_update_timestamp", System.currentTimeMillis());
        Date date = new Date(lastUpdateMillis);
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
        binding.lastUpdate.setText(sdf.format(date));

        // Inicia o loop de cálculos de tempo real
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

                        // --- CÁLCULO DA POSIÇÃO EQUATORIAL (RA/DEC) ---
                        EquatorialCoordinate equPos = null;
                        if (currentComet.getEccentricity() < 0.98d && currentComet.getPeriod() != DOUBLE_NULL) {
                            equPos = MinorPlanets.getApparentEquPos(utcTime, currentComet.getPerihelionUTCDate(), currentComet.getPeriod() * 365.2422d, currentComet.getEccentricity(), currentComet.getSemiMajorAxis(), currentComet.getAscendingNode(), currentComet.getPerihelionLongitude(), currentComet.getInclination());
                        } else if (currentComet.getEccentricity() >= 0.98d && currentComet.getPerihelionDistance() != DOUBLE_NULL) {
                            equPos = MinorPlanets.getApparentHyperbolicEquPos(utcTime, currentComet.getPerihelionUTCDate(), currentComet.getPerihelionDistance(), currentComet.getAscendingNode(), currentComet.getPerihelionLongitude(), currentComet.getInclination(), currentComet.getEccentricity());
                        }

                        // --- CÁLCULOS DINÂMICOS RESTANTES ---
                        final EquatorialCoordinate finalEquPos = equPos;
                        final String[] riseTime = {"---"};
                        final String[] transitTime = {"---"};
                        final String[] setTime = {"---"};
                        final String[] magApparent = {"---"};
                        final String[] distEarth = {"---"};
                        final String[] distSun = {"---"};
                        final String[] magPerihelion = {"---"};

                        if (currentComet.getEccentricity() < 0.98d) {
                            magApparent[0] = Utility.decimalShortFormat.format(MinorPlanets.getCometApparentMagnitude(utcTime, currentComet.getPerihelionUTCDate(), currentComet.getPeriod() * 365.2422d, currentComet.getEccentricity(), currentComet.getSemiMajorAxis(), currentComet.getAscendingNode(), currentComet.getPerihelionLongitude(), currentComet.getInclination(), currentComet.getAbsoluteMagnitude(), currentComet.getSlopeParameter()));
                            distSun[0] = Utility.decimalShortFormat.format(MinorPlanets.getOrbitRadius(utcTime, currentComet.getPerihelionUTCDate(), currentComet.getPeriod() * 365.2422d, currentComet.getEccentricity(), currentComet.getSemiMajorAxis())) + " AU";
                            distEarth[0] = Utility.decimalShortFormat.format(MinorPlanets.getDistanceToEarth(utcTime, currentComet.getPerihelionUTCDate(), currentComet.getPeriod() * 365.2422d, currentComet.getEccentricity(), currentComet.getSemiMajorAxis(), currentComet.getAscendingNode(), currentComet.getPerihelionLongitude(), currentComet.getInclination())) + " AU";
                            magPerihelion[0] = Utility.decimalShortFormat.format(MinorPlanets.getCometApparentMagnitude(currentComet.getPerihelionUTCDate(), currentComet.getPerihelionUTCDate(), currentComet.getPeriod() * 365.2422d, currentComet.getEccentricity(), currentComet.getSemiMajorAxis(), currentComet.getAscendingNode(), currentComet.getPerihelionLongitude(), currentComet.getInclination(), currentComet.getAbsoluteMagnitude(), currentComet.getSlopeParameter()));

                            // Rise, Transit, Set para elípticas
                            riseTime[0] = MinorPlanets.getRise(utcTime, timezone, longitude, latitude, currentComet.getPerihelionUTCDate(), currentComet.getPeriod() * 365.2422d, currentComet.getEccentricity(), currentComet.getSemiMajorAxis(), currentComet.getAscendingNode(), currentComet.getPerihelionLongitude(), currentComet.getInclination());
                            transitTime[0] = MinorPlanets.getTransit(utcTime, timezone, longitude, latitude, currentComet.getPerihelionUTCDate(), currentComet.getPeriod() * 365.2422d, currentComet.getEccentricity(), currentComet.getSemiMajorAxis(), currentComet.getAscendingNode(), currentComet.getPerihelionLongitude(), currentComet.getInclination());
                            setTime[0] = MinorPlanets.getSet(utcTime, timezone, longitude, latitude, currentComet.getPerihelionUTCDate(), currentComet.getPeriod() * 365.2422d, currentComet.getEccentricity(), currentComet.getSemiMajorAxis(), currentComet.getAscendingNode(), currentComet.getPerihelionLongitude(), currentComet.getInclination());

                        } else {
                            double appMagnitude = MinorPlanets.getHyperbolicCometApparentMagnitude(utcTime, currentComet.getPerihelionUTCDate(), currentComet.getPerihelionDistance(), currentComet.getAscendingNode(), currentComet.getPerihelionLongitude(), currentComet.getInclination(), currentComet.getAbsoluteMagnitude(), currentComet.getSlopeParameter(), currentComet.getEccentricity());
                            if (appMagnitude != DOUBLE_NULL) magApparent[0] = Utility.decimalShortFormat.format(appMagnitude);

                            double sunDist = MinorPlanets.getHyperbolicOrbitRadius(utcTime, currentComet.getPerihelionUTCDate(), currentComet.getPerihelionDistance(), currentComet.getEccentricity());
                            if (sunDist != DOUBLE_NULL) distSun[0] = Utility.decimalShortFormat.format(sunDist) + " AU";

                            double earthDist = MinorPlanets.getHyperbolicDistanceToEarth(utcTime, currentComet.getPerihelionUTCDate(), currentComet.getPerihelionDistance(), currentComet.getAscendingNode(), currentComet.getPerihelionLongitude(), currentComet.getInclination(), currentComet.getEccentricity());
                            if (earthDist != DOUBLE_NULL) distEarth[0] = Utility.decimalShortFormat.format(earthDist) + " AU";

                            magPerihelion[0] = Utility.decimalShortFormat.format(MinorPlanets.getHyperbolicCometApparentMagnitude(currentComet.getPerihelionUTCDate(), currentComet.getPerihelionUTCDate(), currentComet.getPerihelionDistance(), currentComet.getAscendingNode(), currentComet.getPerihelionLongitude(), currentComet.getInclination(), currentComet.getAbsoluteMagnitude(), currentComet.getSlopeParameter(), currentComet.getEccentricity()));

                            // Rise, Transit, Set para hiperbólicas
                            riseTime[0] = MinorPlanets.getHyperbolicRise(utcTime, timezone, longitude, latitude, currentComet.getPerihelionUTCDate(), currentComet.getPerihelionDistance(), currentComet.getAscendingNode(), currentComet.getPerihelionLongitude(), currentComet.getInclination(), currentComet.getEccentricity());
                            transitTime[0] = MinorPlanets.getHyperbolicTransit(utcTime, timezone, longitude, latitude, currentComet.getPerihelionUTCDate(), currentComet.getPerihelionDistance(), currentComet.getAscendingNode(), currentComet.getPerihelionLongitude(), currentComet.getInclination(), currentComet.getEccentricity());
                            setTime[0] = MinorPlanets.getHyperbolicSet(utcTime, timezone, longitude, latitude, currentComet.getPerihelionUTCDate(), currentComet.getPerihelionDistance(), currentComet.getAscendingNode(), currentComet.getPerihelionLongitude(), currentComet.getInclination(), currentComet.getEccentricity());
                        }

                        // Formatação dos horários
                        riseTime[0] = formatRiseSetTransit(utcTime, riseTime[0], finalEquPos);
                        transitTime[0] = formatRiseSetTransit(utcTime, transitTime[0], finalEquPos);
                        setTime[0] = formatRiseSetTransit(utcTime, setTime[0], finalEquPos);

                        if (getActivity() != null) {
                            getActivity().runOnUiThread(() -> {
                                if (binding == null) return;

                                // Rodapé
                                String latLongText = getResources().getString(R.string.latlong) + " " + Utility.coordDecimalFormat.format(latitude) + "," + Utility.coordDecimalFormat.format(longitude);
                                binding.location.setText(latLongText + "\n" + Utility.dateTimeFormatZoned.format(currentTime.getTime()));

                                binding.apparentMag.setText(magApparent[0]);
                                binding.distanceFromEarth.setText(distEarth[0]);
                                binding.distanceToSun.setText(distSun[0]);
                                binding.predictedPerihelionMag.setText(magPerihelion[0]);

                                binding.rise.setText(Html.fromHtml(riseTime[0], Html.FROM_HTML_MODE_COMPACT));
                                binding.transit.setText(Html.fromHtml(transitTime[0], Html.FROM_HTML_MODE_COMPACT));
                                binding.set.setText(Html.fromHtml(setTime[0], Html.FROM_HTML_MODE_COMPACT));

                                if (finalEquPos != null) {
                                    if (useDMS) {
                                        binding.rightAscention.setText(new HMS(finalEquPos.rightAscension).getString(0));
                                        binding.declination.setText(new DMS(finalEquPos.declination).getString(0));
                                    } else {
                                        binding.rightAscention.setText(Utility.decimalLongFormat.format(finalEquPos.rightAscension) + "h");
                                        binding.declination.setText(Utility.decimalLongFormat.format(finalEquPos.declination) + "°");
                                    }

                                    // Converter Posição Equatorial para Horizontal (Alt/Az)
                                    HorizonCoordinate horPos = Coordinate.convertEquToHor(utcTime, longitude, latitude, finalEquPos);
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
            handler.postDelayed(this, 1000); // Atualiza a cada segundo
        }
    };

    // Método auxiliar para processar e embutir Alt/Az no Rise, Transit e Set
    private String formatRiseSetTransit(Calendar utcTime, String timeStr, EquatorialCoordinate equPos) {
        if (timeStr == null || timeStr.equals("---") || equPos == null) return timeStr;

        Calendar eventTime = DateTime.getUTCTimeFromString(utcTime, timeStr, prefTimezone);
        if (eventTime != null) {
            HorizonCoordinate coords = Coordinate.convertEquToHor(eventTime, longitude, latitude, equPos);
            String coordStr;
            if (useDMS) {
                // Simplificado: Assumindo Azimute para Rise/Set e Altitude para Transit baseado no seu código antigo
                coordStr = coords.getAzimuthDMS().getString(2);
            } else {
                coordStr = Utility.decimalLongFormat.format(coords.azimuth) + "°";
            }
            return timeStr + "<br/>(" + coordStr + ")";
        }
        return timeStr;
    }

    private void loadCometData() {
        if (cometId == null) return;

        String str = Uri.encode(cometId);
        Uri uri = Uri.parse(CometsContentProvider.SEARCH_URI + str);

        String[] projection = {CometsTable.COLUMN_ID,
                CometsTable.COLUMN_NAME,
                CometsTable.COLUMN_COMETTYPE,
                CometsTable.COLUMN_PERIHELIONJD,
                CometsTable.COLUMN_PERIHELIONDISTANCE,
                CometsTable.COLUMN_PERIHELIONLONGITUDE,
                CometsTable.COLUMN_ECCENTRICITY,
                CometsTable.COLUMN_ASCENDINGNODE,
                CometsTable.COLUMN_INCLINATION,
                CometsTable.COLUMN_PERIOD,
                CometsTable.COLUMN_PERTURBEDEPOCHJD,
                CometsTable.COLUMN_ABSOLUTEMAGNITUDE,
                CometsTable.COLUMN_SLOPEPARAMETER};

        Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {

            String id = String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ID)));
            String name = cursor.getString(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_NAME));
            double perihelionJD = cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIHELIONJD)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIHELIONJD));
            double perihelionDist = cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIHELIONDISTANCE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIHELIONDISTANCE));
            double perihelionLong = cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIHELIONLONGITUDE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIHELIONLONGITUDE));
            double ascNode = cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ASCENDINGNODE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ASCENDINGNODE));
            double inc = cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_INCLINATION)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_INCLINATION));
            double period = cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIOD)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIOD));
            double absMag = cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ABSOLUTEMAGNITUDE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ABSOLUTEMAGNITUDE));
            double slope = cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_SLOPEPARAMETER)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_SLOPEPARAMETER));
            double ecc = cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ECCENTRICITY)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ECCENTRICITY));
            double epochJD = cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERTURBEDEPOCHJD)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERTURBEDEPOCHJD));
            String type = cursor.getString(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_COMETTYPE));

            this.currentComet = new CometDetailsResult(
                    id, name, perihelionJD, perihelionDist, perihelionLong,
                    ascNode, inc, period, absMag, slope, ecc, epochJD, type
            );

            cursor.close();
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