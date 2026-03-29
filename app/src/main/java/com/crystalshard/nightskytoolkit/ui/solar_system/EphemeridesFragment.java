package com.crystalshard.nightskytoolkit.ui.solar_system;
import static android.content.Context.MODE_PRIVATE;
import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.TableItem;
import com.crystalshard.nightskytoolkit.database.ZonesTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentEphemeridesBinding;
import com.crystalshard.tables.Constant;
import com.crystalshard.tables.Coordinate;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.DwarfPlanetConstants;
import com.crystalshard.tables.DwarfPlanetEnum;
import com.crystalshard.tables.DwarfPlanets;
import com.crystalshard.tables.Earth;
import com.crystalshard.tables.EclipticCoordinate;
import com.crystalshard.tables.Elongation;
import com.crystalshard.tables.EquatorialCoordinate;
import com.crystalshard.tables.HorizonCoordinate;
import com.crystalshard.tables.LibrationDeltas;
import com.crystalshard.tables.MathExt;
import com.crystalshard.tables.Moon;
import com.crystalshard.tables.PlanetConstants;
import com.crystalshard.tables.PlanetEnum;
import com.crystalshard.tables.Planets;
import com.crystalshard.tables.Sun;
import com.crystalshard.tables.SunriseSunset;
import com.crystalshard.units.Length;
import com.crystalshard.units.Mass;
import com.crystalshard.utils.DrawPhaseImageView;
import com.crystalshard.utils.Utility;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import androidx.annotation.Nullable;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

public class EphemeridesFragment extends Fragment {

    public EphemeridesFragment() {}
    private FragmentEphemeridesBinding binding;
    Handler handler = new Handler(Looper.getMainLooper());
    boolean suspendUpdate = false;
    Double latitude, longitude;
    boolean useDMS;
    boolean useMetric;
    private static final String[] zones = ZonesTable.ZONES;
    double prefTimezone = 0.0d;
    private FusedLocationProviderClient fusedLocationProviderClient;
    boolean useCurrentLocation = false;
    PlanetConstants planetConstants = new PlanetConstants();
    DwarfPlanetConstants dwarfPlanetConstants = new DwarfPlanetConstants();
    String solarObject;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentEphemeridesBinding.inflate(inflater, container, false);

        solarObject = requireContext().getSharedPreferences("Ephemerides", MODE_PRIVATE).getString("object", "");

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        suspendUpdate = false;

        // Recupera as preferências de configuração do app
        useCurrentLocation = requireContext().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("location_permission_granted", false);
        useDMS = requireContext().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_dms", true);
        useMetric = requireContext().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_metric", true);

        // Inicializa o cliente de localização
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(requireContext());

        // 1. Centraliza a leitura do histórico e define o Sol como fallback padrão direto na leitura.
        // O valor salvo no SharedPreferences pelo HomeFragment já vem traduzido.
        solarObject = requireContext().getSharedPreferences("Ephemerides", MODE_PRIVATE)
                .getString("object", getString(R.string.sun));

        // 2. Aplica o argumento via Bundle, se existir (sem o bloco 'else' destrutivo que forçava o Sol).
        if (getArguments() != null && getArguments().containsKey("object")) {
            solarObject = getArguments().getString("object");
        }

        // Configura a localização inicial e o fuso horário
        Calendar currentTime = new GregorianCalendar();
        updateLocation(currentTime);

        // Inicia o loop de atualização da UI
        handler.postDelayed(runnable, 500);

        // Lista de objetos do Sistema Solar para o Spinner
        String[] solarObjects = new String[] {
                getString(R.string.sun),
                getString(R.string.moon),
                getString(R.string.mercury),
                getString(R.string.venus),
                getString(R.string.earth),
                getString(R.string.mars),
                getString(R.string.jupiter),
                getString(R.string.saturn),
                getString(R.string.uranus),
                getString(R.string.neptune),
                getString(R.string.pluto),
                getString(R.string.ceres),
                getString(R.string.haumea),
                getString(R.string.makemake),
                getString(R.string.eris)
        };

        // 3. Configura o Adapter do Spinner
        ArrayAdapter<String> sadapter = new ArrayAdapter<>(requireContext(), R.layout.spinner_item, solarObjects);
        sadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.objectSpinner.setAdapter(sadapter);

        // 4. Defina o Listener PRIMEIRO, antes de tentar setar a posição programaticamente
        binding.objectSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();

                solarObject = selected;
                requireContext().getSharedPreferences("Ephemerides", MODE_PRIVATE)
                        .edit()
                        .putString("object", selected)
                        .apply();

                updateDisplay(selected);
                updateContent(selected);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Comportamento padrão: nada a fazer
            }
        });

        // 5. Busca a posição do objeto na lista para setar o Spinner corretamente
        int position = 0;
        for (int i = 0; i < solarObjects.length; i++) {
            if (solarObjects[i].equalsIgnoreCase(solarObject)) {
                position = i;
                break;
            }
        }

        // 6. Força a seleção no Spinner e puxa as informações para popular a tela no carregamento inicial
        binding.objectSpinner.setSelection(position, false);
        updateDisplay(solarObjects[position]);
        updateContent(solarObjects[position]);
    }

    private final Runnable runnable = new Runnable() {
        public void run() {
            if (!suspendUpdate) {
                updateDisplay(binding.objectSpinner.getSelectedItem().toString());
            }
            handler.postDelayed(this, 1000);
        }
    };

    private void updateDisplay(String currentObject) {
        Calendar currentTime = new GregorianCalendar();
        updateLocation(currentTime);
        Calendar utcTime = DateTime.getUTCFromZoneTime(currentTime, prefTimezone);

        // Update Current Altitude and Azimuth
        try {
            if (currentObject.equals(getResources().getString(R.string.sun))) {
                EquatorialCoordinate sunPos = Sun.getApparentSunPos(utcTime);
                HorizonCoordinate horPos = Coordinate.convertEquToHor(utcTime, longitude, latitude, sunPos);
                if (useDMS) {
                    binding.currentAlt.setText(horPos.getAltitudeDMS().getString(2));
                    binding.currentAzi.setText(horPos.getAzimuthDMS().getString(2));
                } else {
                    binding.currentAlt.setText(Utility.decimalLongFormat.format(horPos.altitude) + "°");
                    binding.currentAzi.setText(Utility.decimalLongFormat.format(horPos.azimuth) + "°");
                }
            } else if (currentObject.equals(getResources().getString(R.string.moon))) {
                EquatorialCoordinate moonPos = Moon.getApparentMoonPos(utcTime);
                HorizonCoordinate horPosMoon = Coordinate.convertEquToHor(utcTime, longitude, latitude, moonPos);
                if (useDMS) {
                    binding.currentAlt.setText(horPosMoon.getAltitudeDMS().getString(2));
                    binding.currentAzi.setText(horPosMoon.getAzimuthDMS().getString(2));
                } else {
                    binding.currentAlt.setText(Utility.decimalLongFormat.format(horPosMoon.altitude) + "°");
                    binding.currentAzi.setText(Utility.decimalLongFormat.format(horPosMoon.azimuth) + "°");
                }
            } else if (currentObject.equals(getResources().getString(R.string.mercury)) || currentObject.equals(getResources().getString(R.string.venus)) || currentObject.equals(getResources().getString(R.string.mars)) || currentObject.equals(getResources().getString(R.string.jupiter)) || currentObject.equals(getResources().getString(R.string.saturn)) || currentObject.equals(getResources().getString(R.string.neptune)) || currentObject.equals(getResources().getString(R.string.uranus))) {
                PlanetEnum planet = PlanetEnum.Mercury;
                if (currentObject.equals(getResources().getString(R.string.venus))) {
                    planet = PlanetEnum.Venus;
                } else if (currentObject.equals(getResources().getString(R.string.mars))) {
                    planet = PlanetEnum.Mars;
                } else if (currentObject.equals(getResources().getString(R.string.jupiter))) {
                    planet = PlanetEnum.Jupiter;
                } else if (currentObject.equals(getResources().getString(R.string.saturn))) {
                    planet = PlanetEnum.Saturn;
                } else if (currentObject.equals(getResources().getString(R.string.uranus))) {
                    planet = PlanetEnum.Uranus;
                } else if (currentObject.equals(getResources().getString(R.string.neptune))) {
                    planet = PlanetEnum.Neptune;
                }
                EquatorialCoordinate planetPos = Planets.getApparentEquPos(utcTime, planet);
                HorizonCoordinate horPos3 = Coordinate.convertEquToHor(utcTime, longitude, latitude, planetPos);
                if (useDMS) {
                    binding.currentAlt.setText(horPos3.getAltitudeDMS().getString(2));
                    binding.currentAzi.setText(horPos3.getAzimuthDMS().getString(2));
                } else {
                    binding.currentAlt.setText(Utility.decimalLongFormat.format(horPos3.altitude) + "°");
                    binding.currentAzi.setText(Utility.decimalLongFormat.format(horPos3.azimuth) + "°");
                }
            } else if (!currentObject.equals(getResources().getString(R.string.earth))) {
                DwarfPlanetEnum dwarfPlanet = DwarfPlanetEnum.Ceres;
                if (currentObject.equals(getResources().getString(R.string.pluto))) {
                    dwarfPlanet = DwarfPlanetEnum.Pluto;
                } else if (currentObject.equals(getResources().getString(R.string.haumea))) {
                    dwarfPlanet = DwarfPlanetEnum.Haumea;
                } else if (currentObject.equals(getResources().getString(R.string.makemake))) {
                    dwarfPlanet = DwarfPlanetEnum.Makemake;
                } else if (currentObject.equals(getResources().getString(R.string.eris))) {
                    dwarfPlanet = DwarfPlanetEnum.Eris;
                }
                EquatorialCoordinate planetPos2 = DwarfPlanets.getApparentEquPos(utcTime, dwarfPlanet);
                HorizonCoordinate horPos4 = Coordinate.convertEquToHor(utcTime, longitude, latitude, planetPos2);
                if (useDMS) {
                    binding.currentAlt.setText(horPos4.getAltitudeDMS().getString(2));
                    binding.currentAzi.setText(horPos4.getAzimuthDMS().getString(2));
                } else {
                    binding.currentAlt.setText(Utility.decimalLongFormat.format(horPos4.altitude) + "°");
                    binding.currentAzi.setText(Utility.decimalLongFormat.format(horPos4.azimuth) + "°");
                }
            }
        } catch (Exception e) {
            handler.postDelayed(runnable, 1000);
        }

        // Info field
        int latint = (int) (latitude * 1000);
        float lat = (float) latint / 1000;
        int lonint = (int) (longitude * 1000);
        float lon = (float) lonint / 1000;
        Calendar currentDate = DateTime.getCurrentTimefromUTC(utcTime);
        binding.location.setText("Latitude: " + lat + ", Longitude: " + lon + "\n" + Utility.dateTimeFormatZoned.format(currentDate.getTime()));

    }

    private void updateContent(String currentObject){
        Calendar currentTime = new GregorianCalendar();
        updateLocation(currentTime);
        Calendar utcTime = DateTime.getUTCFromZoneTime(currentTime, prefTimezone);
        String convertedOrbitalVelocity;
        String convertedMass;
        String convertedRadius;
        String convertedEscapeVelocity;
        String convertedDistance;
        String dates;
        String datesOpposition;
        String datesElongationsEastern;
        String datesElongationsWestern;
        String datesGreatRedSpotTransits;
        String convertedDistance2;
        String convertedOrbitalVelocity2;
        String convertedMass2;
        String convertedRadius2;
        String convertedEscapeVelocity2;
        String convertedDistance3;
        String convertedMass3;
        String convertedRadius3;
        String convertedDistanceSun;
        String convertedMass4;
        String convertedRadius4;
        List<TableItem> items = new ArrayList<>();

        // Sun
        if (currentObject.equals(getResources().getString(R.string.sun))) {
            DrawPhaseImageView objectImage = binding.objectImageView;
            objectImage.setImageResource(R.drawable.sun);
            objectImage.radius = 0;
            objectImage.invalidate();
            double distance = Sun.getSunDistance(utcTime);
            if (useMetric) {
                convertedDistanceSun = Utility.scientific(Utility.decimalScienceFormat.format(Length.MetersToKM(Length.AUToMeters(distance)))) + " km";
            } else {
                convertedDistanceSun = Utility.scientific(Utility.decimalScienceFormat.format(Length.MetersToMiles(Length.AUToMeters(distance)))) + " mi";
            }
            items.add(new TableItem(getResources().getString(R.string.distance), convertedDistanceSun + " (" + Utility.decimalShortFormat.format(distance) + " AU)", false));
            items.add(new TableItem(getResources().getString(R.string.angular_diameter), new DMS(Sun.getSunAngDiam(utcTime)).getString(2), false));
            String sunrise = SunriseSunset.getSunrise(utcTime, prefTimezone, longitude, latitude);
            Calendar sunRiseTime = DateTime.getUTCTimeFromString(utcTime, sunrise, prefTimezone);
            if (sunRiseTime != null) {
                HorizonCoordinate sunriseCoordinates = Coordinate.convertEquToHor(sunRiseTime, longitude, latitude, Sun.getApparentSunPos(sunRiseTime));
                if (useDMS) {
                    sunrise = sunrise + "\n(" + getResources().getString(R.string.azim) + ": " + sunriseCoordinates.getAzimuthDMS().getString(2) + ")";
                } else {
                    sunrise = sunrise + "\n(" + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(sunriseCoordinates.azimuth) + "°)";
                }
            }
            items.add(new TableItem(getResources().getString(R.string.rise), sunrise, false));
            String sunTransit = SunriseSunset.getNoon(utcTime, prefTimezone, longitude, latitude);
            Calendar sunTransitTime = DateTime.getUTCTimeFromString(utcTime, sunTransit, prefTimezone);
            if (sunTransitTime != null) {
                HorizonCoordinate sunTransitCoordinates = Coordinate.convertEquToHor(sunTransitTime, longitude, latitude, Sun.getApparentSunPos(sunTransitTime));
                if (useDMS) {
                    sunTransit = sunTransit + "\n(" + getResources().getString(R.string.alt) + ": " + sunTransitCoordinates.getAltitudeDMS().getString(2) + ")";
                } else {
                    sunTransit = sunTransit + "\n(" + getResources().getString(R.string.alt) + ": " + Utility.decimalLongFormat.format(sunTransitCoordinates.altitude) + "°)";
                }
            }
            items.add(new TableItem(getResources().getString(R.string.transit), sunTransit, false));
            String sunset = SunriseSunset.getSunset(utcTime, prefTimezone, longitude, latitude);
            Calendar sunsetTime = DateTime.getUTCTimeFromString(utcTime, sunset, prefTimezone);
            if (sunsetTime != null) {
                HorizonCoordinate sunsetCoordinates = Coordinate.convertEquToHor(sunsetTime, longitude, latitude, Sun.getApparentSunPos(sunsetTime));
                if (useDMS) {
                    sunset = sunset + "\n(" + getResources().getString(R.string.azim) + ": " + sunsetCoordinates.getAzimuthDMS().getString(2) + ")";
                } else {
                    sunset = sunset + "\n(" + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(sunsetCoordinates.azimuth) + "°)";
                }
            }
            items.add(new TableItem(getResources().getString(R.string.set), sunset, false));
            EquatorialCoordinate sunPos = Sun.getApparentSunPos(utcTime);
            if (useDMS) {
                items.add(new TableItem(getResources().getString(R.string.apparent_right_ascension), sunPos.getRightAscensionHMS().getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.apparent_declination), sunPos.getDeclinationDMS().getString(2), false));
            } else {
                items.add(new TableItem(getResources().getString(R.string.apparent_right_ascension), Utility.decimalLongFormat.format(sunPos.rightAscension) + "h", false));
                items.add(new TableItem(getResources().getString(R.string.apparent_declination), Utility.decimalLongFormat.format(sunPos.declination) + "°", false));
            }
            EclipticCoordinate sunEclPos = Sun.getTrueEclSunPos(utcTime);
            if (useDMS) {
                items.add(new TableItem(getResources().getString(R.string.ecliptic_longitude), sunEclPos.getLongitudeDMS().getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.ecliptic_latitude), sunEclPos.getLatitudeDMS().getString(2), false));
            } else {
                items.add(new TableItem(getResources().getString(R.string.ecliptic_longitude), Utility.decimalLongFormat.format(sunEclPos.longitude) + "°", false));
                items.add(new TableItem(getResources().getString(R.string.ecliptic_latitude), Utility.decimalLongFormat.format(sunEclPos.latitude) + "°", false));
            }
            items.add(new TableItem(getResources().getString(R.string.carrington_rotation_number), String.valueOf(Sun.getCRN(utcTime)), false));
            items.add(new TableItem(getResources().getString(R.string.physical_properties), "", true));
            items.add(new TableItem(getResources().getString(R.string.luminosity), Utility.scientific(Utility.decimalScienceFormat.format(Constant.SOLAR_LUMINOSITY)) + " J/s", false));
            if (useMetric) {
                convertedMass4 = Utility.scientific(Utility.decimalScienceFormat.format(Constant.SOLAR_MASS)) + " kg";
            } else {
                convertedMass4 = Utility.scientific(Utility.decimalScienceFormat.format(Mass.KGToPounds(Constant.SOLAR_MASS))) + " lbs";
            }
            items.add(new TableItem(getResources().getString(R.string.mass), convertedMass4, false));
            if (useMetric) {
                convertedRadius4 = Utility.decimalShortFormat.format(Length.MetersToKM(Constant.SOLAR_RADIUS)) + " km";
            } else {
                convertedRadius4 = Utility.decimalShortFormat.format(Length.MetersToMiles(Constant.SOLAR_RADIUS)) + " mi";
            }
            items.add(new TableItem(getResources().getString(R.string.radius), convertedRadius4, false));
            items.add(new TableItem(getResources().getString(R.string.surface_temperature), Utility.decimalShortFormat.format(Constant.SOLAR_TEMP) + " K", false));
            if (useDMS) {
                items.add(new TableItem(getResources().getString(R.string.mean_ecliptic_longitude), new DMS(Sun.getSolarMEL(utcTime)).getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.mean_anomaly), new DMS(Sun.getSunMeanAnomaly(utcTime)).getString(2), false));
            } else {
                items.add(new TableItem(getResources().getString(R.string.mean_ecliptic_longitude), Utility.decimalLongFormat.format(Sun.getSolarMEL(utcTime)) + "°", false));
                items.add(new TableItem(getResources().getString(R.string.mean_anomaly), Utility.decimalLongFormat.format(Sun.getSunMeanAnomaly(utcTime)) + "°", false));
            }

        // Moon
        } else if (currentObject.equals(getResources().getString(R.string.moon))) {
            DrawPhaseImageView objectImage = binding.objectImageView;
            objectImage.setImageResource(R.drawable.moon);
            objectImage.drawPhase = true;
            objectImage.radius = (int) Math.round(91.0d * (objectImage.getHeight() / 200.0d));
            objectImage.centreX = objectImage.getWidth() / 2;
            objectImage.centreY = objectImage.getHeight() / 2;
            objectImage.phase = Moon.getMoonPhase(utcTime);
            objectImage.darkLeft = Moon.getMoonAge(utcTime) < Constant.MOON_ORBITALPERIOD / 2.0d;
            objectImage.invalidate();
            //items.add(new TableItem(getResources().getString(R.string.observational_data), "", true));
            double distance2 = Moon.getMoonDistance(utcTime);
            if (useMetric) {
                convertedDistance3 = Utility.decimalShortFormat.format(distance2) + " km";
            } else {
                convertedDistance3 = Utility.decimalShortFormat.format(Length.MetersToMiles(Length.KMToMeters(distance2))) + " mi";
            }
            items.add(new TableItem(getResources().getString(R.string.distance), convertedDistance3, false));
            items.add(new TableItem(getResources().getString(R.string.angular_diameter), new DMS(Moon.getMoonDiam(utcTime)).getString(2), false));
            items.add(new TableItem(getResources().getString(R.string.apparent_magnitude), Utility.decimalShortFormat.format(Moon.getMoonMagnitude(utcTime)), false));
            items.add(new TableItem(getResources().getString(R.string.age), Utility.decimalShortFormat.format(Moon.getMoonAge(utcTime)) + " " + getResources().getString(R.string.days), false));
            items.add(new TableItem(getResources().getString(R.string.phase), Utility.decimalShortFormat.format(Moon.getMoonPhase(utcTime) * 100.0d) + "%", false));
            items.add(new TableItem(getResources().getString(R.string.stage), Moon.getMoonStage(requireContext(), Moon.getMoonAge(utcTime)), false));
            String moonrise = Moon.getMoonrise(utcTime, prefTimezone, longitude, latitude);
            Calendar moonriseTime = DateTime.getUTCTimeFromString(utcTime, moonrise, prefTimezone);
            if (moonriseTime != null) {
                HorizonCoordinate moonriseCoordinates = Coordinate.convertEquToHor(moonriseTime, longitude, latitude, Moon.getApparentMoonPos(moonriseTime));
                if (useDMS) {
                    moonrise = moonrise + "\n(" + getResources().getString(R.string.azim) + ": " + moonriseCoordinates.getAzimuthDMS().getString(2) + ")";
                } else {
                    moonrise = moonrise + "\n(" + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(moonriseCoordinates.azimuth) + "°)";
                }
            }
            items.add(new TableItem(getResources().getString(R.string.rise), moonrise, false));
            String moonTransit = Moon.getMoonTransit(utcTime, prefTimezone, longitude, latitude);
            Calendar moonTransitTime = DateTime.getUTCTimeFromString(utcTime, moonTransit, prefTimezone);
            if (moonTransitTime != null) {
                HorizonCoordinate moonTransitCoordinates = Coordinate.convertEquToHor(moonTransitTime, longitude, latitude, Moon.getApparentMoonPos(moonTransitTime));
                if (useDMS) {
                    moonTransit = moonTransit + "\n(" + getResources().getString(R.string.alt) + ": " + moonTransitCoordinates.getAltitudeDMS().getString(2) + ")";
                } else {
                    moonTransit = moonTransit + "\n(" + getResources().getString(R.string.alt) + ": " + Utility.decimalLongFormat.format(moonTransitCoordinates.altitude) + "°)";
                }
            }
            items.add(new TableItem(getResources().getString(R.string.transit), moonTransit, false));
            String moonset = Moon.getMoonset(utcTime, prefTimezone, longitude, latitude);
            Calendar moonsetTime = DateTime.getUTCTimeFromString(utcTime, moonset, prefTimezone);
            if (moonsetTime != null) {
                HorizonCoordinate moonsetCoordinates = Coordinate.convertEquToHor(moonsetTime, longitude, latitude, Moon.getApparentMoonPos(moonsetTime));
                if (useDMS) {
                    moonset = moonset + "\n(" + getResources().getString(R.string.azim) + ": " + moonsetCoordinates.getAzimuthDMS().getString(2) + ")";
                } else {
                    moonset = moonset + "\n(" + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(moonsetCoordinates.azimuth) + "°)";
                }
            }
            items.add(new TableItem(getResources().getString(R.string.set), moonset, false));
            items.add(new TableItem(getResources().getString(R.string.newm), Utility.dateTimeFormat.format(Moon.getNextNewMoon(utcTime).getTime()), false));
            items.add(new TableItem(getResources().getString(R.string.first_quarter), Utility.dateTimeFormat.format(Moon.getNextFirstQuarter(utcTime).getTime()), false));
            items.add(new TableItem(getResources().getString(R.string.full), Utility.dateTimeFormat.format(Moon.getNextFullMoon(utcTime).getTime()), false));
            items.add(new TableItem(getResources().getString(R.string.last_quarter), Utility.dateTimeFormat.format(Moon.getNextLastQuarter(utcTime).getTime()), false));
            EquatorialCoordinate moonPos = Moon.getApparentMoonPos(utcTime);
            if (useDMS) {
                items.add(new TableItem(getResources().getString(R.string.apparent_right_ascension), moonPos.getRightAscensionHMS().getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.apparent_declination), moonPos.getDeclinationDMS().getString(2), false));
            } else {
                items.add(new TableItem(getResources().getString(R.string.apparent_right_ascension), Utility.decimalLongFormat.format(moonPos.rightAscension) + "h", false));
                items.add(new TableItem(getResources().getString(R.string.apparent_declination), Utility.decimalLongFormat.format(moonPos.declination) + "°", false));
            }
            items.add(new TableItem(getResources().getString(R.string.constellation), Coordinate.getCurrentConstellation(requireContext(), Earth.getEclipticObliquityT(DateTime.getTFromUT(utcTime)), moonPos), false));
            LibrationDeltas libration = Moon.getMoonLibration(utcTime);
            if (useDMS) {
                items.add(new TableItem(getResources().getString(R.string.libration_longitude), libration.getLongitudeDMS().getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.libration_latitude), libration.getLatitudeDMS().getString(2), false));
            } else {
                items.add(new TableItem(getResources().getString(R.string.libration_longitude), Utility.decimalLongFormat.format(libration.longitude) + "°", false));
                items.add(new TableItem(getResources().getString(R.string.libration_latitude), Utility.decimalLongFormat.format(libration.latitude) + "°", false));
            }
            double positionAngle = Moon.getMoonPositionAngle(utcTime);
            if (useDMS) {
                items.add(new TableItem(getResources().getString(R.string.position_angle), new DMS(positionAngle).getString(2), false));
            } else {
                items.add(new TableItem(getResources().getString(R.string.position_angle), Utility.decimalLongFormat.format(positionAngle) + "°", false));
            }
            items.add(new TableItem(getResources().getString(R.string.orbital_properties), "", true));
            EclipticCoordinate moonEclPos = Moon.getMoonEclPos(utcTime);
            if (useDMS) {
                items.add(new TableItem(getResources().getString(R.string.ecliptic_longitude), moonEclPos.getLongitudeDMS().getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.ecliptic_latitude), moonEclPos.getLatitudeDMS().getString(2), false));
            } else {
                items.add(new TableItem(getResources().getString(R.string.ecliptic_longitude), Utility.decimalLongFormat.format(moonEclPos.longitude) + "°", false));
                items.add(new TableItem(getResources().getString(R.string.ecliptic_latitude), Utility.decimalLongFormat.format(moonEclPos.latitude) + "°", false));
            }
            items.add(new TableItem(getResources().getString(R.string.physical_properties), "", true));
            if (useMetric) {
                convertedMass3 = Utility.scientific(Utility.decimalScienceFormat.format(Constant.MOON_MASS)) + " kg";
            } else {
                convertedMass3 = Utility.scientific(Utility.decimalScienceFormat.format(Mass.KGToPounds(Constant.MOON_MASS))) + " lbs";
            }
            items.add(new TableItem(getResources().getString(R.string.mass), convertedMass3, false));
            if (useMetric) {
                convertedRadius3 = Utility.decimalShortFormat.format(Length.MetersToKM(Constant.MOON_RADIUS)) + " km";
            } else {
                convertedRadius3 = Utility.decimalShortFormat.format(Length.MetersToMiles(Constant.MOON_RADIUS)) + " mi";
            }
            items.add(new TableItem(getResources().getString(R.string.radius), convertedRadius3, false));
            if (useDMS) {
                items.add(new TableItem(getResources().getString(R.string.ascending_node), new DMS(Moon.getMoonAscendingNode(utcTime)).getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.bright_limb), new DMS(Moon.getMoonBrightLimb(utcTime)).getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.mean_anomaly), new DMS(Moon.getMoonMeanAnomaly(utcTime)).getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.mean_elongation), new DMS(Moon.getMoonMeanElongation(utcTime)).getString(2), false));
            } else {
                items.add(new TableItem(getResources().getString(R.string.ascending_node), Utility.decimalLongFormat.format(Moon.getMoonAscendingNode(utcTime)) + "°", false));
                items.add(new TableItem(getResources().getString(R.string.bright_limb), Utility.decimalLongFormat.format(Moon.getMoonBrightLimb(utcTime)) + "°", false));
                items.add(new TableItem(getResources().getString(R.string.mean_anomaly), Utility.decimalLongFormat.format(Moon.getMoonMeanAnomaly(utcTime)) + "°", false));
                items.add(new TableItem(getResources().getString(R.string.mean_elongation), Utility.decimalLongFormat.format(Moon.getMoonMeanElongation(utcTime)) + "°", false));
            }

        // Other planets
        } else if (currentObject.equals(getResources().getString(R.string.mercury)) || currentObject.equals(getResources().getString(R.string.venus)) || currentObject.equals(getResources().getString(R.string.earth)) || currentObject.equals(getResources().getString(R.string.mars)) || currentObject.equals(getResources().getString(R.string.jupiter)) || currentObject.equals(getResources().getString(R.string.saturn)) || currentObject.equals(getResources().getString(R.string.neptune)) || currentObject.equals(getResources().getString(R.string.uranus))) {
            PlanetEnum planet = PlanetEnum.Mercury;
            if (currentObject.equals(getResources().getString(R.string.venus))) {
                planet = PlanetEnum.Venus;
                Calendar nextOpposition = Planets.getNextOppositionDate(utcTime, planet);
                Calendar nextConjunction = Planets.getNextConjunctionDate(utcTime, planet);
                DrawPhaseImageView objectImage = binding.objectImageView;
                objectImage.setImageResource(R.drawable.venus);
                objectImage.drawPhase = true;
                double sizeRatio = objectImage.getHeight() / 200.0d;
                objectImage.radius = (int) Math.round(97.0d * sizeRatio);
                objectImage.centreX = (objectImage.getWidth() / 2) + ((int) Math.round(1.0d * sizeRatio));
                objectImage.centreY = objectImage.getHeight() / 2;
                objectImage.phase = Planets.getPhase(utcTime, planet);
                objectImage.darkLeft = nextOpposition.getTimeInMillis() > nextConjunction.getTimeInMillis();
                objectImage.invalidate();
            } else if (currentObject.equals(getResources().getString(R.string.mercury))) {
                Calendar nextOpposition2 = Planets.getNextOppositionDate(utcTime, planet);
                Calendar nextConjunction2 = Planets.getNextConjunctionDate(utcTime, planet);
                DrawPhaseImageView objectImage = binding.objectImageView;
                objectImage.setImageResource(R.drawable.mercury);
                objectImage.drawPhase = true;
                double sizeRatio2 = objectImage.getHeight() / 200.0d;
                objectImage.radius = (int) Math.round(95.0d * sizeRatio2);
                objectImage.centreX = (objectImage.getWidth() / 2) + ((int) Math.round(1.0d * sizeRatio2));
                objectImage.centreY = objectImage.getHeight() / 2;
                objectImage.phase = Planets.getPhase(utcTime, planet);
                objectImage.darkLeft = nextOpposition2.getTimeInMillis() > nextConjunction2.getTimeInMillis();
                objectImage.invalidate();
            } else if (currentObject.equals(getResources().getString(R.string.earth))) {
                DrawPhaseImageView objectImage = binding.objectImageView;
                objectImage.setImageResource(R.drawable.earth);
                objectImage.radius = 0;
                objectImage.invalidate();
                planet = PlanetEnum.Earth;
            } else if (currentObject.equals(getResources().getString(R.string.mars))) {
                DrawPhaseImageView objectImage = binding.objectImageView;
                objectImage.setImageResource(R.drawable.mars);
                objectImage.radius = 0;
                objectImage.invalidate();
                planet = PlanetEnum.Mars;
            } else if (currentObject.equals(getResources().getString(R.string.jupiter))) {
                DrawPhaseImageView objectImage = binding.objectImageView;
                objectImage.setImageResource(R.drawable.jupiter);
                objectImage.radius = 0;
                objectImage.invalidate();
                planet = PlanetEnum.Jupiter;
            } else if (currentObject.equals(getResources().getString(R.string.saturn))) {
                DrawPhaseImageView objectImage = binding.objectImageView;
                objectImage.setImageResource(R.drawable.saturn);
                objectImage.radius = 0;
                objectImage.invalidate();
                planet = PlanetEnum.Saturn;
            } else if (currentObject.equals(getResources().getString(R.string.uranus))) {
                DrawPhaseImageView objectImage = binding.objectImageView;
                objectImage.setImageResource(R.drawable.uranus);
                objectImage.radius = 0;
                objectImage.invalidate();
                planet = PlanetEnum.Uranus;
            } else if (currentObject.equals(getResources().getString(R.string.neptune))) {
                DrawPhaseImageView objectImage = binding.objectImageView;
                objectImage.setImageResource(R.drawable.neptune);
                objectImage.radius = 0;
                objectImage.invalidate();
                planet = PlanetEnum.Neptune;
            }
            double meanLongitude = Planets.getMeanLongitude(utcTime, planet);
            double perihelionLongitude = Planets.getPerihelionLongitude(utcTime, planet);

            // Dwarf planets
            if (planet != PlanetEnum.Earth) {
                double distance3 = Planets.getDistanceToEarth(utcTime, planet);
                items.add(new TableItem(getResources().getString(R.string.angular_diameter), new DMS(Planets.getAngDiam(utcTime, planet)).getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.apparent_magnitude), Utility.decimalShortFormat.format(Planets.getMagnitude(utcTime, planet)), false));
                items.add(new TableItem(getResources().getString(R.string.phase), Utility.decimalShortFormat.format(Planets.getPhase(utcTime, planet) * 100.0d) + "%", false));
                String planetRise = Planets.getRise(utcTime, prefTimezone, longitude, latitude, planet);
                Calendar planetRiseTime = DateTime.getUTCTimeFromString(utcTime, planetRise, prefTimezone);
                if (planetRiseTime != null) {
                    HorizonCoordinate planetRiseCoordinates = Coordinate.convertEquToHor(planetRiseTime, longitude, latitude, Planets.getApparentEquPos(planetRiseTime, planet));
                    if (useDMS) {
                        planetRise = planetRise + "\n(" + getResources().getString(R.string.azim) + ": " + planetRiseCoordinates.getAzimuthDMS().getString(2) + ")";
                    } else {
                        planetRise = planetRise + "\n(" + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(planetRiseCoordinates.azimuth) + "°)";
                    }
                }
                items.add(new TableItem(getResources().getString(R.string.rise), planetRise, false));
                String planetTransit = Planets.getTransit(utcTime, prefTimezone, longitude, latitude, planet);
                Calendar planetTransitTime = DateTime.getUTCTimeFromString(utcTime, planetTransit, prefTimezone);
                if (planetTransitTime != null) {
                    HorizonCoordinate planetTransitCoordinates = Coordinate.convertEquToHor(planetTransitTime, longitude, latitude, Planets.getApparentEquPos(planetTransitTime, planet));
                    if (useDMS) {
                        planetTransit = planetTransit + "\n(" + getResources().getString(R.string.alt) + ": " + planetTransitCoordinates.getAltitudeDMS().getString(2) + ")";
                    } else {
                        planetTransit = planetTransit + "\n(" + getResources().getString(R.string.alt) + ": " + Utility.decimalLongFormat.format(planetTransitCoordinates.altitude) + "°)";
                    }
                }
                items.add(new TableItem(getResources().getString(R.string.transit), planetTransit, false));
                String planetSet = Planets.getSet(utcTime, prefTimezone, longitude, latitude, planet);
                Calendar planetSetTime = DateTime.getUTCTimeFromString(utcTime, planetSet, prefTimezone);
                if (planetSetTime != null) {
                    HorizonCoordinate planetSetCoordinates = Coordinate.convertEquToHor(planetSetTime, longitude, latitude, Planets.getApparentEquPos(planetSetTime, planet));
                    if (useDMS) {
                        planetSet = planetSet + "\n(" + getResources().getString(R.string.azim) + ": " + planetSetCoordinates.getAzimuthDMS().getString(2) + ")";
                    } else {
                        planetSet = planetSet + "\n(" + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(planetSetCoordinates.azimuth) + "°)";
                    }
                }
                items.add(new TableItem(getResources().getString(R.string.set), planetSet, false));
                EquatorialCoordinate planetPos = Planets.getApparentEquPos(utcTime, planet);
                if (useDMS) {
                    items.add(new TableItem(getResources().getString(R.string.apparent_right_ascension), planetPos.getRightAscensionHMS().getString(2), false));
                    items.add(new TableItem(getResources().getString(R.string.apparent_declination), planetPos.getDeclinationDMS().getString(2), false));
                } else {
                    items.add(new TableItem(getResources().getString(R.string.apparent_right_ascension), Utility.decimalLongFormat.format(planetPos.rightAscension) + "h", false));
                    items.add(new TableItem(getResources().getString(R.string.apparent_declination), Utility.decimalLongFormat.format(planetPos.declination) + "°", false));
                }
                items.add(new TableItem(getResources().getString(R.string.constellation), Coordinate.getCurrentConstellation(requireContext(), Earth.getEclipticObliquityT(DateTime.getTFromUT(utcTime)), planetPos), false));
                if (useMetric) {
                    convertedDistance = Utility.scientific(Utility.decimalScienceFormat.format(Length.MetersToKM(Length.AUToMeters(distance3)))) + " km";
                } else {
                    convertedDistance = Utility.scientific(Utility.decimalScienceFormat.format(Length.MetersToMiles(Length.AUToMeters(distance3)))) + " mi";
                }
                items.add(new TableItem(getResources().getString(R.string.distance_to_earth), convertedDistance + " (" + Utility.decimalShortFormat.format(distance3) + " AU)", false));
                List<Calendar> conjunctions = Planets.getConjunctionDates(utcTime.get(1), planet);
                if (!conjunctions.isEmpty()) {
                    dates = dateListToString(conjunctions, "\n", Utility.dateTimeFormat);
                } else {
                    dates = getResources().getString(R.string.none);
                }
                items.add(new TableItem(getResources().getString(R.string.conjunctions), dates, false));
                List<Calendar> oppositions = Planets.getOppositionDates(utcTime.get(1), planet);
                if (!oppositions.isEmpty()) {
                    datesOpposition = dateListToString(oppositions, "\n", Utility.dateTimeFormat);
                } else {
                    datesOpposition = getResources().getString(R.string.none);
                }
                items.add(new TableItem(getResources().getString(R.string.oppositions), datesOpposition, false));
                if (planet == PlanetEnum.Mercury || planet == PlanetEnum.Venus) {
                    List<Elongation> elongationsEastern = Planets.getGreatestEasternElongation(utcTime.get(1), planet);
                    if (!elongationsEastern.isEmpty()) {
                        datesElongationsEastern = elongationListToString(elongationsEastern, "\n", Utility.dateTimeFormat);
                    } else {
                        datesElongationsEastern = getResources().getString(R.string.none);
                    }
                    items.add(new TableItem(getResources().getString(R.string.greatest_eastern_elongation), datesElongationsEastern, false));
                    List<Elongation> elongationsWestern = Planets.getGreatestWesternElongation(utcTime.get(1), planet);
                    if (!elongationsWestern.isEmpty()) {
                        datesElongationsWestern = elongationListToString(elongationsWestern, "\n", Utility.dateTimeFormat);
                    } else {
                        datesElongationsWestern = getResources().getString(R.string.none);
                    }
                    items.add(new TableItem(getResources().getString(R.string.greatest_western_elongation), datesElongationsWestern, false));
                }
                if (planet == PlanetEnum.Jupiter) {
                    List<Calendar> greatRedSpotTransits = Planets.getRedSpotTransitsForDay(DateTime.getDatePart(currentTime), prefTimezone);
                    if (!greatRedSpotTransits.isEmpty()) {
                        datesGreatRedSpotTransits = greatRedSpotTransitListToString(greatRedSpotTransits, "\n", Utility.dateTimeFormat);
                    } else {
                        datesGreatRedSpotTransits = getResources().getString(R.string.none);
                    }
                    items.add(new TableItem(getResources().getString(R.string.great_red_spot_transits), datesGreatRedSpotTransits, false));
                }
                if (planet == PlanetEnum.Saturn) {
                    double saturnRingTilt = Planets.getSaturnRingTilt(utcTime);
                    if (useDMS) {
                        items.add(new TableItem(getResources().getString(R.string.ring_tilt), new DMS(saturnRingTilt).getString(2), false));
                    } else {
                        items.add(new TableItem(getResources().getString(R.string.ring_tilt), Utility.decimalLongFormat.format(saturnRingTilt) + "°", false));
                    }
                }
            }
            items.add(new TableItem(getResources().getString(R.string.orbital_properties), "", true));
            EclipticCoordinate planetEclPos = Planets.getEclipticPosition(utcTime, planet);
            if (planet != PlanetEnum.Earth) {
                if (useDMS) {
                    items.add(new TableItem(getResources().getString(R.string.ecliptic_longitude), planetEclPos.getLongitudeDMS().getString(2), false));
                    items.add(new TableItem(getResources().getString(R.string.ecliptic_latitude), planetEclPos.getLatitudeDMS().getString(2), false));
                } else {
                    items.add(new TableItem(getResources().getString(R.string.ecliptic_longitude), Utility.decimalLongFormat.format(planetEclPos.longitude) + "°", false));
                    items.add(new TableItem(getResources().getString(R.string.ecliptic_latitude), Utility.decimalLongFormat.format(planetEclPos.latitude) + "°", false));
                }
            }
            items.add(new TableItem(getResources().getString(R.string.perihelion), Utility.decimalShortFormat.format(planetConstants.planets[planet.ordinal()].minOrbitRadius) + " AU", false));
            items.add(new TableItem(getResources().getString(R.string.perihelion_date), Utility.dateTimeFormat.format(Planets.getPerihelionDate(utcTime, planet).getTime()), false));
            items.add(new TableItem(getResources().getString(R.string.aphelion), Utility.decimalShortFormat.format(planetConstants.planets[planet.ordinal()].maxOrbitRadius) + " AU", false));
            items.add(new TableItem(getResources().getString(R.string.aphelion_date), Utility.dateTimeFormat.format(Planets.getAphelionDate(utcTime, planet).getTime()), false));
            items.add(new TableItem(getResources().getString(R.string.orbital_period), Utility.decimalShortFormat.format(planetConstants.planets[planet.ordinal()].orbitalPeriod) + " " + getResources().getString(R.string.days), false));
            if (useDMS) {
                items.add(new TableItem(getResources().getString(R.string.orbital_inclination), new DMS(planetConstants.planets[planet.ordinal()].inclination).getString(2), false));
            } else {
                items.add(new TableItem(getResources().getString(R.string.orbital_inclination), Utility.decimalLongFormat.format(planetConstants.planets[planet.ordinal()].inclination) + "°", false));
            }
            items.add(new TableItem(getResources().getString(R.string.orbital_eccentricity), Utility.decimalShortFormat.format(Planets.getEccentricity(utcTime, planet)), false));
            if (useMetric) {
                convertedOrbitalVelocity = Utility.decimalShortFormat.format(planetConstants.planets[planet.ordinal()].avgOrbitalVelocity) + " km/s";
            } else {
                convertedOrbitalVelocity = Utility.decimalShortFormat.format(Length.KMToMiles(planetConstants.planets[planet.ordinal()].avgOrbitalVelocity)) + " mi/s";
            }
            items.add(new TableItem(getResources().getString(R.string.avg_orbital_velocity), convertedOrbitalVelocity, false));
            if (useDMS) {
                items.add(new TableItem(getResources().getString(R.string.ascending_node), new DMS(Planets.getAscendingNode(utcTime, planet)).getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.mean_longitude), new DMS(meanLongitude).getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.perihelion_longitude), new DMS(perihelionLongitude).getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.mean_anomaly), new DMS(Planets.getMeanAnomaly(meanLongitude, perihelionLongitude)).getString(2), false));
            } else {
                items.add(new TableItem(getResources().getString(R.string.ascending_node), Utility.decimalLongFormat.format(Planets.getAscendingNode(utcTime, planet)) + "°", false));
                items.add(new TableItem(getResources().getString(R.string.mean_longitude), Utility.decimalLongFormat.format(meanLongitude) + "°", false));
                items.add(new TableItem(getResources().getString(R.string.perihelion_longitude), Utility.decimalLongFormat.format(perihelionLongitude) + "°", false));
                items.add(new TableItem(getResources().getString(R.string.mean_anomaly), Utility.decimalLongFormat.format(Planets.getMeanAnomaly(meanLongitude, perihelionLongitude)) + "°", false));
            }
            items.add(new TableItem(getResources().getString(R.string.physical_properties), "", true));
            items.add(new TableItem(getResources().getString(R.string.planet_type), getResources().getString(planetConstants.planets[planet.ordinal()].type), false));
            if (useMetric) {
                convertedMass = Utility.scientific(Utility.decimalScienceFormat.format(planetConstants.planets[planet.ordinal()].mass)) + " kg";
            } else {
                convertedMass = Utility.scientific(Utility.decimalScienceFormat.format(Mass.KGToPounds(planetConstants.planets[planet.ordinal()].mass))) + " lbs";
            }
            items.add(new TableItem(getResources().getString(R.string.mass), convertedMass, false));
            if (useMetric) {
                convertedRadius = Utility.decimalShortFormat.format(Length.MetersToKM(planetConstants.planets[planet.ordinal()].equatorialRadius)) + " km";
            } else {
                convertedRadius = Utility.decimalShortFormat.format(Length.MetersToMiles(planetConstants.planets[planet.ordinal()].equatorialRadius)) + " mi";
            }
            items.add(new TableItem(getResources().getString(R.string.equatorial_radius), convertedRadius, false));
            items.add(new TableItem(getResources().getString(R.string.avg_albedo), Utility.decimalShortFormat.format(planetConstants.planets[planet.ordinal()].avgAlbedo), false));
            if (useMetric) {
                convertedEscapeVelocity = Utility.decimalShortFormat.format(planetConstants.planets[planet.ordinal()].escapeVelocity) + " km/s";
            } else {
                convertedEscapeVelocity = Utility.decimalShortFormat.format(Length.KMToMiles(planetConstants.planets[planet.ordinal()].escapeVelocity)) + " mi/s";
            }
            items.add(new TableItem(getResources().getString(R.string.escape_velocity), convertedEscapeVelocity, false));
            items.add(new TableItem(getResources().getString(R.string.avg_density), Utility.decimalShortFormat.format(planetConstants.planets[planet.ordinal()].avgDensity) + " g/cm" + Utility.toSuperscript(3), false));
            items.add(new TableItem(getResources().getString(R.string.oblateness), Utility.decimalShortFormat.format(planetConstants.planets[planet.ordinal()].oblateness), false));
            items.add(new TableItem(getResources().getString(R.string.rotational_period), Utility.decimalShortFormat.format(planetConstants.planets[planet.ordinal()].rotationPeriod) + " hours", false));
            items.add(new TableItem(getResources().getString(R.string.sidereal_period), Utility.decimalShortFormat.format(planetConstants.planets[planet.ordinal()].siderealPeriod) + " hours", false));
            items.add(new TableItem(getResources().getString(R.string.surface_gravity), Utility.decimalShortFormat.format(planetConstants.planets[planet.ordinal()].surfaceGravity) + " (Earth = 1)", false));
            items.add(new TableItem(getResources().getString(R.string.number_of_satellites), String.valueOf(planetConstants.planets[planet.ordinal()].numberSatellites), false));
        } else {
            DwarfPlanetEnum dwarfPlanet = DwarfPlanetEnum.Ceres;
            if (currentObject.equals(getResources().getString(R.string.ceres))) {
                DrawPhaseImageView objectImage = binding.objectImageView;
                objectImage.setImageResource(R.drawable.ceres);
                objectImage.radius = 0;
                objectImage.invalidate();
                dwarfPlanet = DwarfPlanetEnum.Ceres;
            } else if (currentObject.equals(getResources().getString(R.string.pluto))) {
                DrawPhaseImageView objectImage = binding.objectImageView;
                objectImage.setImageResource(R.drawable.pluto);
                objectImage.radius = 0;
                objectImage.invalidate();
                dwarfPlanet = DwarfPlanetEnum.Pluto;
            } else if (currentObject.equals(getResources().getString(R.string.haumea))) {
                DrawPhaseImageView objectImage = binding.objectImageView;
                objectImage.setImageResource(R.drawable.haumea);
                objectImage.radius = 0;
                objectImage.invalidate();
                dwarfPlanet = DwarfPlanetEnum.Haumea;
            } else if (currentObject.equals(getResources().getString(R.string.makemake))) {
                DrawPhaseImageView objectImage = binding.objectImageView;
                objectImage.setImageResource(R.drawable.makemake);
                objectImage.radius = 0;
                objectImage.invalidate();
                dwarfPlanet = DwarfPlanetEnum.Makemake;
            } else if (currentObject.equals(getResources().getString(R.string.eris))) {
                DrawPhaseImageView objectImage = binding.objectImageView;
                objectImage.setImageResource(R.drawable.eris);
                objectImage.radius = 0;
                objectImage.invalidate();
                dwarfPlanet = DwarfPlanetEnum.Eris;
            }
            double perihelionLongitude2 = dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].perihelionLongitude;
            double meanAnomaly = DwarfPlanets.getMeanAnomaly(utcTime, dwarfPlanet);
            double meanLongitude2 = DwarfPlanets.getMeanLongitude(meanAnomaly, perihelionLongitude2);
            double distance4 = DwarfPlanets.getDistanceToEarth(utcTime, dwarfPlanet);
            items.add(new TableItem(getResources().getString(R.string.apparent_magnitude), Utility.decimalShortFormat.format(DwarfPlanets.getMagnitude(utcTime, dwarfPlanet)), false));
            String planetRise2 = DwarfPlanets.getRise(utcTime, prefTimezone, longitude, latitude, dwarfPlanet);
            Calendar planetRiseTime2 = DateTime.getUTCTimeFromString(utcTime, planetRise2, prefTimezone);
            if (planetRiseTime2 != null) {
                HorizonCoordinate planetRiseCoordinates2 = Coordinate.convertEquToHor(planetRiseTime2, longitude, latitude, DwarfPlanets.getApparentEquPos(planetRiseTime2, dwarfPlanet));
                if (useDMS) {
                    planetRise2 = planetRise2 + "\n(" + getResources().getString(R.string.azim) + ": " + planetRiseCoordinates2.getAzimuthDMS().getString(2) + ")";
                } else {
                    planetRise2 = planetRise2 + "\n(" + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(planetRiseCoordinates2.azimuth) + "°)";
                }
            }
            items.add(new TableItem(getResources().getString(R.string.rise), planetRise2, false));
            String planetTransit2 = DwarfPlanets.getTransit(utcTime, prefTimezone, longitude, latitude, dwarfPlanet);
            Calendar planetTransitTime2 = DateTime.getUTCTimeFromString(utcTime, planetTransit2, prefTimezone);
            if (planetTransitTime2 != null) {
                HorizonCoordinate planetTransitCoordinates2 = Coordinate.convertEquToHor(planetTransitTime2, longitude, latitude, DwarfPlanets.getApparentEquPos(planetTransitTime2, dwarfPlanet));
                if (useDMS) {
                    planetTransit2 = planetTransit2 + "\n(" + getResources().getString(R.string.alt) + ": " + planetTransitCoordinates2.getAltitudeDMS().getString(2) + ")";
                } else {
                    planetTransit2 = planetTransit2 + "\n(" + getResources().getString(R.string.alt) + ": " + Utility.decimalLongFormat.format(planetTransitCoordinates2.altitude) + "°)";
                }
            }
            items.add(new TableItem(getResources().getString(R.string.transit), planetTransit2, false));
            String planetSet2 = DwarfPlanets.getSet(utcTime, prefTimezone, longitude, latitude, dwarfPlanet);
            Calendar planetSetTime2 = DateTime.getUTCTimeFromString(utcTime, planetSet2, prefTimezone);
            if (planetSetTime2 != null) {
                HorizonCoordinate planetSetCoordinates2 = Coordinate.convertEquToHor(planetSetTime2, longitude, latitude, DwarfPlanets.getApparentEquPos(planetSetTime2, dwarfPlanet));
                if (useDMS) {
                    planetSet2 = planetSet2 + "\n(" + getResources().getString(R.string.azim) + ": " + planetSetCoordinates2.getAzimuthDMS().getString(2) + ")";
                } else {
                    planetSet2 = planetSet2 + "\n(" + getResources().getString(R.string.azim) + ": " + Utility.decimalLongFormat.format(planetSetCoordinates2.azimuth) + "°)";
                }
            }
            items.add(new TableItem(getResources().getString(R.string.set), planetSet2, false));
            EquatorialCoordinate planetPos2 = DwarfPlanets.getApparentEquPos(utcTime, dwarfPlanet);
            if (useDMS) {
                items.add(new TableItem(getResources().getString(R.string.apparent_right_ascension), planetPos2.getRightAscensionHMS().getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.apparent_declination), planetPos2.getDeclinationDMS().getString(2), false));
            } else {
                items.add(new TableItem(getResources().getString(R.string.apparent_right_ascension), Utility.decimalLongFormat.format(planetPos2.rightAscension) + "h", false));
                items.add(new TableItem(getResources().getString(R.string.apparent_declination), Utility.decimalLongFormat.format(planetPos2.declination) + "°", false));
            }
            items.add(new TableItem(getResources().getString(R.string.constellation), Coordinate.getCurrentConstellation(requireContext(), Earth.getEclipticObliquityT(DateTime.getTFromUT(utcTime)), planetPos2), false));
            if (useMetric) {
                convertedDistance2 = Utility.scientific(Utility.decimalScienceFormat.format(Length.MetersToKM(Length.AUToMeters(distance4)))) + " km";
            } else {
                convertedDistance2 = Utility.scientific(Utility.decimalScienceFormat.format(Length.MetersToMiles(Length.AUToMeters(distance4)))) + " mi";
            }
            items.add(new TableItem(getResources().getString(R.string.distance_to_earth), convertedDistance2 + " (" + Utility.decimalShortFormat.format(distance4) + " AU)", false));
            items.add(new TableItem(getResources().getString(R.string.orbital_properties), "", true));
            EclipticCoordinate planetEclPos2 = DwarfPlanets.getEclipticPosition(utcTime, dwarfPlanet);
            if (useDMS) {
                items.add(new TableItem(getResources().getString(R.string.ecliptic_longitude), planetEclPos2.getLongitudeDMS().getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.ecliptic_latitude), planetEclPos2.getLatitudeDMS().getString(2), false));
            } else {
                items.add(new TableItem(getResources().getString(R.string.ecliptic_longitude), Utility.decimalLongFormat.format(planetEclPos2.longitude) + "°", false));
                items.add(new TableItem(getResources().getString(R.string.ecliptic_latitude), Utility.decimalLongFormat.format(planetEclPos2.latitude) + "°", false));
            }
            items.add(new TableItem(getResources().getString(R.string.perihelion), Utility.decimalShortFormat.format(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].minOrbitRadius) + " AU", false));
            items.add(new TableItem(getResources().getString(R.string.aphelion), Utility.decimalShortFormat.format(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].maxOrbitRadius) + " AU", false));
            items.add(new TableItem(getResources().getString(R.string.orbital_period), Utility.decimalShortFormat.format(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].orbitalPeriod) + " " + getResources().getString(R.string.days), false));
            if (useDMS) {
                items.add(new TableItem(getResources().getString(R.string.orbital_inclination), new DMS(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].inclination).getString(2), false));
            } else {
                items.add(new TableItem(getResources().getString(R.string.orbital_inclination), Utility.decimalLongFormat.format(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].inclination) + "°", false));
            }
            items.add(new TableItem(getResources().getString(R.string.orbital_eccentricity), Utility.decimalShortFormat.format(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].eccentricity), false));
            if (useMetric) {
                convertedOrbitalVelocity2 = Utility.decimalShortFormat.format(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].avgOrbitalVelocity) + " km/s";
            } else {
                convertedOrbitalVelocity2 = Utility.decimalShortFormat.format(Length.KMToMiles(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].avgOrbitalVelocity)) + " mi/s";
            }
            items.add(new TableItem(getResources().getString(R.string.avg_orbital_velocity), convertedOrbitalVelocity2, false));
            if (useDMS) {
                items.add(new TableItem(getResources().getString(R.string.ascending_node), new DMS(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].ascendingNode).getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.mean_longitude), new DMS(meanLongitude2).getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.perihelion_longitude), new DMS(perihelionLongitude2).getString(2), false));
                items.add(new TableItem(getResources().getString(R.string.mean_anomaly), new DMS(meanAnomaly).getString(2), false));
            } else {
                items.add(new TableItem(getResources().getString(R.string.ascending_node), Utility.decimalLongFormat.format(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].ascendingNode) + "°", false));
                items.add(new TableItem(getResources().getString(R.string.mean_longitude), Utility.decimalLongFormat.format(meanLongitude2) + "°", false));
                items.add(new TableItem(getResources().getString(R.string.perihelion_longitude), Utility.decimalLongFormat.format(perihelionLongitude2) + "°", false));
                items.add(new TableItem(getResources().getString(R.string.mean_anomaly), Utility.decimalLongFormat.format(meanAnomaly) + "°", false));
            }
            items.add(new TableItem(getResources().getString(R.string.physical_properties), "", true));
            items.add(new TableItem(getResources().getString(R.string.planet_type), getResources().getString(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].type), false));
            if (useMetric) {
                convertedMass2 = Utility.scientific(Utility.decimalScienceFormat.format(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].mass)) + " kg";
            } else {
                convertedMass2 = Utility.scientific(Utility.decimalScienceFormat.format(Mass.KGToPounds(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].mass))) + " lbs";
            }
            items.add(new TableItem(getResources().getString(R.string.mass), convertedMass2, false));
            if (useMetric) {
                convertedRadius2 = Utility.decimalShortFormat.format(Length.MetersToKM(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].equatorialRadius)) + " km";
            } else {
                convertedRadius2 = Utility.decimalShortFormat.format(Length.MetersToMiles(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].equatorialRadius)) + " mi";
            }
            items.add(new TableItem(getResources().getString(R.string.equatorial_radius), convertedRadius2, false));
            items.add(new TableItem(getResources().getString(R.string.avg_albedo), Utility.decimalShortFormat.format(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].avgAlbedo), false));
            if (useMetric) {
                convertedEscapeVelocity2 = Utility.decimalShortFormat.format(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].escapeVelocity) + " km/s";
            } else {
                convertedEscapeVelocity2 = Utility.decimalShortFormat.format(Length.KMToMiles(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].escapeVelocity)) + " mi/s";
            }
            items.add(new TableItem(getResources().getString(R.string.escape_velocity), convertedEscapeVelocity2, false));
            items.add(new TableItem(getResources().getString(R.string.avg_density), Utility.decimalShortFormat.format(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].avgDensity) + " g/cm" + Utility.toSuperscript(3), false));
            items.add(new TableItem(getResources().getString(R.string.rotational_period), Utility.decimalShortFormat.format(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].rotationPeriod) + " hours", false));
            items.add(new TableItem(getResources().getString(R.string.sidereal_period), Utility.decimalShortFormat.format(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].siderealPeriod) + " hours", false));
            if (MathExt.round(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].surfaceGravity, 4) != -1.0d) {
                items.add(new TableItem(getResources().getString(R.string.surface_gravity), Utility.decimalShortFormat.format(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].surfaceGravity) + " (Earth = 1)", false));
            }
            items.add(new TableItem(getResources().getString(R.string.number_of_satellites), String.valueOf(dwarfPlanetConstants.planets[dwarfPlanet.ordinal()].numberSatellites), false));
        }

        // Result on RecycleView
        RecyclerView recyclerView = binding.rv;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        EphemeridesAdapter adapter = new EphemeridesAdapter(items);
        recyclerView.setAdapter(adapter);
    }

    private void updateLocation(Calendar currentTime) {
        if(useCurrentLocation){
            if(ActivityCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED){
                return;
            }
            fusedLocationProviderClient.getLastLocation().addOnSuccessListener(location -> {
                // FIX: Check if the fragment is still alive before using Context
                if (!isAdded() || getContext() == null) {
                    return;
                }

                if(location != null){
                    requireContext().getSharedPreferences("user_info", MODE_PRIVATE).edit().putFloat("prefLastKnownLatitude", (float) location.getLatitude()).apply();
                    requireContext().getSharedPreferences("user_info", MODE_PRIVATE).edit().putFloat("prefLastKnownLongitude", (float) location.getLongitude()).apply();
                    TimeZone userTimeZone = TimeZone.getDefault();
                    String displayName = userTimeZone.getDisplayName(Locale.getDefault());
                    for(String fuso : zones){
                        if(Utility.hasCommonWord(fuso, displayName)){
                            requireContext().getSharedPreferences("user_info", MODE_PRIVATE).edit().putString("timezone", fuso).apply();
                            break;
                        }
                    }
                }
            });
        }
        prefTimezone = DateTime.getTimezone(currentTime);
        latitude = (double) requireContext().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireContext().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);
    }

    private String dateListToString(List<Calendar> list, String conjunction, DateFormat dateFormat) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (Calendar item : list) {
            if (first) {
                first = false;
            } else {
                sb.append(conjunction);
            }
            sb.append(dateFormat.format(item.getTime()));
        }
        return sb.toString();
    }

    private String elongationListToString(List<Elongation> list, String conjunction, DateFormat dateFormat) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (Elongation item : list) {
            if (first) {
                first = false;
            } else {
                sb.append(conjunction);
            }
            if (this.useDMS) {
                sb.append(dateFormat.format(item.date.getTime()) + "\n(" + new DMS(item.elongation).getString(2) + ")");
            } else {
                sb.append(dateFormat.format(item.date.getTime()) + "\n(" + Utility.decimalLongFormat.format(item.elongation) + "°)");
            }
        }
        return sb.toString();
    }

    private String greatRedSpotTransitListToString(List<Calendar> list, String conjunction, DateFormat dateFormat) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (Calendar item : list) {
            if (first) {
                first = false;
            } else {
                sb.append(conjunction);
            }
            sb.append(dateFormat.format(DateTime.getZoneTime(item, this.prefTimezone).getTime()));
        }
        return sb.toString();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        suspendUpdate = true;
        handler.removeCallbacks(runnable);
        binding = null;
    }
}