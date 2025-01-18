package com.crystalshard.nightskytoolkit.ui.general;

import static android.content.Context.MODE_PRIVATE;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.WhatsUpResult;
import com.crystalshard.nightskytoolkit.database.ZonesTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentWhatsUpTonightBinding;
import com.crystalshard.tables.Coordinate;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.EclipseData;
import com.crystalshard.tables.Eclipses;
import com.crystalshard.tables.Elongation;
import com.crystalshard.tables.EquatorialCoordinate;
import com.crystalshard.tables.General;
import com.crystalshard.tables.HorizonCoordinate;
import com.crystalshard.tables.Moon;
import com.crystalshard.tables.PlanetConstants;
import com.crystalshard.tables.PlanetEnum;
import com.crystalshard.tables.Planets;
import com.crystalshard.tables.Sun;
import com.crystalshard.tables.SunriseSunset;
import com.crystalshard.utils.Utility;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

public class WhatsUpTonightFragment extends Fragment {

    public WhatsUpTonightFragment(){

    }
    private FragmentWhatsUpTonightBinding binding;
    PlanetConstants planetConstants = new PlanetConstants();
    Double latitude, longitude;
    boolean useDMS;
    private static final String[] zones = ZonesTable.ZONES;


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentWhatsUpTonightBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String sunString;
        String line = null;
        boolean transitsDuringNight;
        boolean risesDuringNight;
        boolean setsDuringNight;
        String planetStr;
        String planetStr2;
        String greatSpotStr;
        useDMS = requireActivity().getSharedPreferences("app_preferences", requireContext().MODE_PRIVATE).getBoolean("use_dms", true);

        Calendar currentDate = new GregorianCalendar();
        Calendar utcDate = DateTime.getUTCTime(currentDate);
        Calendar utcDateTomorrow = (Calendar) utcDate.clone();
        utcDateTomorrow.add(6, 1);
        String timezoneIdfull = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getString("timezone", zones[28]); // 28 means UTC
        int index = timezoneIdfull.indexOf(',');
        String timezoneId = timezoneIdfull.substring(0, index);
        double prefTimezone = 0.0d;
        try {
            prefTimezone = DateTime.getTimezone(timezoneId, currentDate.getTime());
        } catch (Exception ignored) {

        }
        latitude = (double) requireActivity().getSharedPreferences("user_info", requireContext().MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireActivity().getSharedPreferences("user_info", requireContext().MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);

        final ArrayList<WhatsUpResult> eventList = new ArrayList<>();
        boolean alwaysLight = false;

        // Sunset and sunrise
        String sunsetStr = SunriseSunset.getSunset(utcDate, prefTimezone, longitude, latitude);
        String civilTwilightEndStr = SunriseSunset.getCivilTwilightStart(utcDate, prefTimezone, longitude, latitude);
        String nauticalTwilightEndStr = SunriseSunset.getNauticalTwilightStart(utcDate, prefTimezone, longitude, latitude);
        String astroTwilightEndStr = SunriseSunset.getAstronomicalTwilightStart(utcDate, prefTimezone, longitude, latitude);
        Calendar sunsetTime = (Calendar) utcDate.clone();
        if (sunsetStr.equals("---")) {
            sunsetTime.set(11, 12);
            sunsetTime.set(12, 0);
            sunsetTime.set(13, 0);
            sunsetTime.set(14, 0);
            HorizonCoordinate sunHorPos = Coordinate.convertEquToHor(sunsetTime, longitude, latitude, Sun.getApparentSunPos(sunsetTime));
            if (sunHorPos.altitude > 0.0d) {
                alwaysLight = true;
            }
        } else {
            sunsetTime = DateTime.getUTCTimeFromString(utcDate, sunsetStr, prefTimezone);
        }
        String sunriseStr = SunriseSunset.getSunrise(utcDateTomorrow, prefTimezone, longitude, latitude);
        String civilTwilightStartStr = SunriseSunset.getCivilTwilightEnd(utcDateTomorrow, prefTimezone, longitude, latitude);
        String nauticalTwilightStartStr = SunriseSunset.getNauticalTwilightEnd(utcDateTomorrow, prefTimezone, longitude, latitude);
        String astroTwilightStartStr = SunriseSunset.getAstronomicalTwilightEnd(utcDateTomorrow, prefTimezone, longitude, latitude);
        Calendar sunriseTime = (Calendar) utcDateTomorrow.clone();
        if (sunriseStr.equals("---")) {
            sunriseTime.set(11, 12);
            sunriseTime.set(12, 0);
            sunriseTime.set(13, 0);
            sunriseTime.set(14, 0);
        } else {
            sunriseTime = DateTime.getUTCTimeFromString(utcDateTomorrow, sunriseStr, prefTimezone);
        }
        if (alwaysLight) {
            eventList.add(new WhatsUpResult(getResources().getString(R.string.always_light), "Ephmerides"));
        } else {
            Calendar sunsetUTC = DateTime.getUTCFromZoneTime(sunsetTime, prefTimezone);
            Calendar sunriseUTC = DateTime.getUTCFromZoneTime(sunriseTime, prefTimezone);
            long nightLengthMillis = sunriseUTC.getTimeInMillis() - sunsetUTC.getTimeInMillis();
            Calendar midnightUTC = (Calendar) sunsetUTC.clone();
            midnightUTC.add(14, (int) (nightLengthMillis / 2));
            String sunString2 = getResources().getString(R.string.sunset) + ": " + sunsetStr + ", " + getResources().getString(R.string.sunrise) + ": " + sunriseStr;

            // Twilight
            if (!civilTwilightEndStr.equals("---")) {
                String sunString3 = sunString2 + "<br/>" + getResources().getString(R.string.civil_twilight_ends) + " " + civilTwilightEndStr + ", " + getResources().getString(R.string.starts) + " " + civilTwilightStartStr;
                if (!nauticalTwilightEndStr.equals("---")) {
                    String sunString4 = sunString3 + "<br/>" + getResources().getString(R.string.nautical_twilight_ends) + " " + nauticalTwilightEndStr + ", " + getResources().getString(R.string.starts) + " " + nauticalTwilightStartStr;
                    if (!astroTwilightEndStr.equals("---")) {
                        sunString = sunString4 + "<br/>" + getResources().getString(R.string.astronomical_twilight_ends) + " " + astroTwilightEndStr + ", " + getResources().getString(R.string.starts) + " " + astroTwilightStartStr;
                    } else {
                        sunString = sunString4 + "<br/>" + getResources().getString(R.string.astronomical_twilight_lasts_all_night);
                    }
                } else {
                    sunString = sunString3 + "<br/>" + getResources().getString(R.string.nautical_twilight_lasts_all_night);
                }
            } else {
                sunString = sunString2 + "<br/>" + getResources().getString(R.string.civil_twilight_lasts_all_night);
            }
            double hourFrac = (nightLengthMillis / 1000.0d) / 3600.0d;
            int nightHours = (int) Math.floor(hourFrac);
            int nightMinutes = (int) Math.floor(60.0d * (hourFrac - nightHours));
            String minStr = String.valueOf(nightMinutes);
            if (nightMinutes == 0) {
                minStr = "00";
            } else if (nightMinutes < 10) {
                minStr = "0" + nightMinutes;
            }
            eventList.add(new WhatsUpResult(sunString + "<br/>" + getResources().getString(R.string.length_of_night) + ": " + nightHours + ":" + minStr, "Ephemerides-" + getResources().getString(R.string.sun)));

            // Moon phase, rise and set
            double moonPhase = Moon.getMoonPhase(sunsetUTC);
            String moonPhaseText = Moon.getMoonStage(requireContext(), Moon.getMoonAge(sunsetUTC));
            String moonRise = Moon.getMoonrise(utcDate, prefTimezone, longitude, latitude);
            String moonSet = Moon.getMoonset(utcDate, prefTimezone, longitude, latitude);
            String moonString = getResources().getString(R.string.moon) + " " + getResources().getString(R.string.rises_at) + " " + moonRise + " " + getResources().getString(R.string.sets_at) + " " + moonSet;
            eventList.add(new WhatsUpResult(moonString + "<br/>" + getResources().getString(R.string.phase) + ": " + Utility.decimalLongFormat.format(100.0d * moonPhase) + "% " + moonPhaseText, "Ephemerides-" + getResources().getString(R.string.moon)));

            // Planets
            EquatorialCoordinate[] planetPos = new EquatorialCoordinate[8];
            boolean[] planetVisible = new boolean[8];
            for (int i = 0; i < 8; i++) {
                if (i != 2) {
                    EquatorialCoordinate planetEquPos = Planets.getApparentEquPos(midnightUTC, PlanetEnum.values()[i]);
                    planetPos[i] = planetEquPos;
                    String planetTransit = Planets.getTransit(utcDate, prefTimezone, longitude, latitude, PlanetEnum.values()[i]);
                    Calendar planetTransitTime = DateTime.getUTCTimeFromString(utcDate, planetTransit, prefTimezone);
                    if (planetTransit.equals("---") || planetTransitTime.getTimeInMillis() < sunsetUTC.getTimeInMillis()) {
                        planetTransit = Planets.getTransit(utcDateTomorrow, prefTimezone, longitude, latitude, PlanetEnum.values()[i]);
                        planetTransitTime = DateTime.getUTCTimeFromString(utcDateTomorrow, planetTransit, prefTimezone);
                        if (!planetTransit.equals("---") && planetTransitTime.getTimeInMillis() < sunriseUTC.getTimeInMillis()) {
                            transitsDuringNight = true;
                        } else {
                            transitsDuringNight = false;
                        }
                    } else {
                        transitsDuringNight = true;
                    }
                    HorizonCoordinate planetTransitHorPos = Coordinate.convertEquToHor(planetTransitTime, longitude, latitude, Planets.getApparentEquPos(planetTransitTime, PlanetEnum.values()[i]));
                    String planetRise = Planets.getRise(utcDate, prefTimezone, longitude, latitude, PlanetEnum.values()[i]);
                    Calendar planetRiseTime = DateTime.getUTCTimeFromString(utcDate, planetRise, prefTimezone);
                    if (planetRise.equals("---") || planetRiseTime.getTimeInMillis() < sunsetUTC.getTimeInMillis()) {
                        planetRise = Planets.getRise(utcDateTomorrow, prefTimezone, longitude, latitude, PlanetEnum.values()[i]);
                        planetRiseTime = DateTime.getUTCTimeFromString(utcDateTomorrow, planetRise, prefTimezone);
                        if (!planetRise.equals("---") && planetRiseTime.getTimeInMillis() < sunriseUTC.getTimeInMillis()) {
                            risesDuringNight = true;
                        } else {
                            risesDuringNight = false;
                        }
                    } else {
                        risesDuringNight = true;
                    }
                    Coordinate.convertEquToHor(planetRiseTime, longitude, latitude, Planets.getApparentEquPos(planetRiseTime, PlanetEnum.values()[i]));
                    String planetSet = Planets.getSet(utcDate, prefTimezone, longitude, latitude, PlanetEnum.values()[i]);
                    Calendar planetSetTime = DateTime.getUTCTimeFromString(utcDate, planetSet, prefTimezone);
                    if (planetSet.equals("---") || planetSetTime.getTimeInMillis() < sunsetUTC.getTimeInMillis()) {
                        planetSet = Planets.getSet(utcDateTomorrow, prefTimezone, longitude, latitude, PlanetEnum.values()[i]);
                        planetSetTime = DateTime.getUTCTimeFromString(utcDateTomorrow, planetSet, prefTimezone);
                        if (!planetSet.equals("---") && planetSetTime.getTimeInMillis() < sunriseUTC.getTimeInMillis()) {
                            setsDuringNight = true;
                        } else {
                            setsDuringNight = false;
                        }
                    } else {
                        setsDuringNight = true;
                    }
                    Coordinate.convertEquToHor(planetRiseTime, longitude, latitude, Planets.getApparentEquPos(planetRiseTime, PlanetEnum.values()[i]));
                    if (setsDuringNight || risesDuringNight || transitsDuringNight) {
                        planetVisible[i] = true;
                        String planetStr3 = getResources().getString(this.planetConstants.planets[i].name);
                        if (planetRiseTime.getTimeInMillis() < planetSetTime.getTimeInMillis()) {
                            planetStr = planetStr3 + " " + getResources().getString(R.string.rises_at) + " " + planetRise + " " + getResources().getString(R.string.sets_at) + " " + planetSet;
                        } else {
                            planetStr = planetStr3 + " " + getResources().getString(R.string.rises_at) + " " + planetRise + " " + getResources().getString(R.string.sets_at) + " " + planetSet;
                        }
                        if (transitsDuringNight) {
                            if (useDMS) {
                                planetStr2 = planetStr + "<br/>" + getResources().getString(R.string.transit_is_at) + " " + planetTransit + " (" + getResources().getString(R.string.alt) + " " + planetTransitHorPos.getAltitudeDMS().getString(2) + ").";
                            } else {
                                planetStr2 = planetStr + "<br/>" + getResources().getString(R.string.transit_is_at) + " " + planetTransit + " (" + getResources().getString(R.string.alt) + " " + Utility.decimalLongFormat.format(planetTransitHorPos.altitude) + "°).";
                            }
                        } else {
                            planetStr2 = planetStr + "<br/>" + getResources().getString(R.string.no_transit_visible) + ".";
                        }
                        eventList.add(new WhatsUpResult(planetStr2, "Ephemerides-" + this.planetConstants.planets[i].name));
                        if (i == PlanetEnum.Jupiter.ordinal()) {
                            List<Calendar> greatRedSpotTransits = Planets.getRedSpotTransitsForDay(sunsetUTC, 0.0d);
                            String dates = "";
                            for (Calendar spotDate : greatRedSpotTransits) {
                                HorizonCoordinate jupiterHorPos = Coordinate.convertEquToHor(spotDate, longitude, latitude, Planets.getApparentEquPos(spotDate, PlanetEnum.values()[i]));
                                if (spotDate.getTimeInMillis() < sunriseUTC.getTimeInMillis() && jupiterHorPos.altitude > 0.0d) {
                                    dates = dates + "<br/>" + Utility.timeShortFormat.format(DateTime.getZoneTime(spotDate, prefTimezone).getTime());
                                }
                            }
                            if (dates.length() > 0) {
                                greatSpotStr = getResources().getString(R.string.jupiter_great_red_spot_transit_times) + dates;
                            } else {
                                greatSpotStr = getResources().getString(R.string.jupiter_great_red_spot_not_visible);
                            }
                            eventList.add(new WhatsUpResult(greatSpotStr, "Ephemerides-" + getResources().getString(R.string.jupiter)));
                        }
                    } else {
                        planetVisible[i] = false;
                    }
                }
            }
            // Conjunctions
            for (int i2 = 0; i2 < 7; i2++) {
                if (i2 != 2 && planetVisible[i2]) {
                    for (int j = i2 + 1; j < 8; j++) {
                        if (j != 2 && planetVisible[j]) {
                            double distance = General.getAngularSeparation(planetPos[i2].rightAscension, planetPos[i2].declination, planetPos[j].rightAscension, planetPos[j].declination);
                            if (distance < 1.0d) {
                                eventList.add(new WhatsUpResult(getResources().getString(R.string.within_1_degree).replace("{0}", getResources().getString(this.planetConstants.planets[i2].name)).replace("{1}", getResources().getString(this.planetConstants.planets[j].name)), "Ephemerides-" + getResources().getString(this.planetConstants.planets[i2].name)));
                            } else if (distance < 2.0d) {
                                eventList.add(new WhatsUpResult(getResources().getString(R.string.within_2_degree).replace("{0}", getResources().getString(this.planetConstants.planets[i2].name)).replace("{1}", getResources().getString(this.planetConstants.planets[j].name)), "Ephemerides-" + getResources().getString(this.planetConstants.planets[i2].name)));
                            } else if (distance < 3.0d) {
                                eventList.add(new WhatsUpResult(getResources().getString(R.string.within_3_degree).replace("{0}", getResources().getString(this.planetConstants.planets[i2].name)).replace("{1}", getResources().getString(this.planetConstants.planets[j].name)), "Ephemerides-" + getResources().getString(this.planetConstants.planets[i2].name)));
                            } else if (distance < 4.0d) {
                                eventList.add(new WhatsUpResult(getResources().getString(R.string.within_4_degree).replace("{0}", getResources().getString(this.planetConstants.planets[i2].name)).replace("{1}", getResources().getString(this.planetConstants.planets[j].name)), "Ephemerides-" + getResources().getString(this.planetConstants.planets[i2].name)));
                            } else if (distance < 5.0d) {
                                eventList.add(new WhatsUpResult(getResources().getString(R.string.within_5_degree).replace("{0}", getResources().getString(this.planetConstants.planets[i2].name)).replace("{1}", getResources().getString(this.planetConstants.planets[j].name)), "Ephemerides-" + getResources().getString(this.planetConstants.planets[i2].name)));
                            } else if (distance < 10.0d) {
                                eventList.add(new WhatsUpResult(getResources().getString(R.string.within_10_degree).replace("{0}", getResources().getString(this.planetConstants.planets[i2].name)).replace("{1}", getResources().getString(this.planetConstants.planets[j].name)), "Ephemerides-" + getResources().getString(this.planetConstants.planets[i2].name)));
                            }
                        }
                    }
                }
            }
            // Oppositions
            for (int i3 = 0; i3 < 8; i3++) {
                if (i3 != 2) {
                    Calendar nextDate = Planets.getNextOppositionDate(utcDate, PlanetEnum.values()[i3]);
                    if (nextDate.getTimeInMillis() > sunsetUTC.getTimeInMillis() && nextDate.getTimeInMillis() < sunriseUTC.getTimeInMillis()) {
                        eventList.add(new WhatsUpResult(getResources().getString(this.planetConstants.planets[i3].name) + getResources().getString(R.string.is_at_opposition_at) + " " + Utility.timeShortFormat.format(nextDate.getTime()) + "(UTC)", "Conjunction"));
                    }
                    if (i3 == 0 || i3 == 2) {
                        Elongation elong = Planets.getNextGreatestEasternElongation(utcDate, PlanetEnum.values()[i3]);
                        if (elong.date.getTimeInMillis() > sunsetUTC.getTimeInMillis() && elong.date.getTimeInMillis() < sunriseUTC.getTimeInMillis()) {
                            eventList.add(new WhatsUpResult(getResources().getString(this.planetConstants.planets[i3].name) + getResources().getString(R.string.is_at_greatest_eastern_elongation_at) + " " + Utility.timeShortFormat.format(nextDate.getTime()) + "(UTC)", "Conjunction"));
                        }
                        Elongation elong2 = Planets.getNextGreatestWesternElongation(utcDate, PlanetEnum.values()[i3]);
                        if (elong2.date.getTimeInMillis() > sunsetUTC.getTimeInMillis() && elong2.date.getTimeInMillis() < sunriseUTC.getTimeInMillis()) {
                            eventList.add(new WhatsUpResult(getResources().getString(this.planetConstants.planets[i3].name) + getResources().getString(R.string.is_at_greatest_western_elongation_at) + " " + Utility.timeShortFormat.format(nextDate.getTime()) + "(UTC)", "Conjunction"));
                        }
                    }
                }
            }
            // Lunar eclipse
            List<EclipseData> eclipses = Eclipses.getLunarEclipses(requireContext(), utcDate.get(1) + 1);
            for (int i4 = 0; i4 < eclipses.size(); i4++) {
                if (eclipses.get(i4).maximumEclipse.getTimeInMillis() > sunsetUTC.getTimeInMillis() && eclipses.get(i4).maximumEclipse.getTimeInMillis() < sunriseUTC.getTimeInMillis()) {
                    String eclipseStr = getResources().getString(R.string.lunar_eclipse_between).replace("{0}", Utility.timeShortFormat.format(eclipses.get(i4).firstContactPenumbra.getTime())).replace("{1}", Utility.timeShortFormat.format(eclipses.get(i4).lastContactPenumbra.getTime()));
                    eventList.add(new WhatsUpResult(eclipseStr + "<br/>" + getResources().getString(R.string.lunar_eclipse_max).replace("{0}", Utility.timeShortFormat.format(eclipses.get(i4).maximumEclipse.getTime())), "Eclipse"));
                }
            }
            // Meteor showers
            int file = R.raw.meteorshowers_en;
            InputStream inputStream = getResources().openRawResource(file);
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            Calendar cal = DateTime.getDatePart(DateTime.getUTCTime(new GregorianCalendar()));
            do {
                try {
                    line = bufferedReader.readLine();
                    String[] lineArr = line.split(",");
                    String showerName = lineArr[0];
                    int month = Integer.parseInt(lineArr[5]);
                    int day = Integer.parseInt(lineArr[6]);
                    if (utcDate.get(2) > month || (utcDate.get(2) == month && utcDate.get(5) > day)) {
                        cal.set(1, currentDate.get(1) + 1);
                    } else {
                        cal.set(1, currentDate.get(1));
                    }
                    cal.set(2, month);
                    cal.set(5, day);
                    if (cal.getTimeInMillis() >= utcDate.getTimeInMillis() && cal.getTimeInMillis() <= utcDateTomorrow.getTimeInMillis()) {
                        eventList.add(new WhatsUpResult(showerName + " " + getResources().getString(R.string.meteor_shower_is_nearing_peak), "Meteor Shower"));
                    }
                } catch (Exception ignored) {
                }
            } while (line != null);
            try {
                inputStream.close();
            } catch (IOException ignored) {
            }
        }

        // Filler
        if(eventList.size() > 11){
            eventList.add(new WhatsUpResult(" <br/> ","Filler"));
        }

        // Result on RecycleView
        binding.rv.setLayoutManager(new LinearLayoutManager(getContext()));
        WhatsUpTonightAdapter adapter = new WhatsUpTonightAdapter(eventList);
        binding.rv.setAdapter(adapter);

        // Info field
        int latint = (int) (latitude * 1000);
        float lat = (float) latint / 1000;
        int lonint = (int) (longitude * 1000);
        float lon = (float) lonint / 1000;
        binding.location.setText("Latitude: " + lat + ", Longitude: " + lon + "\n" + Utility.dateTimeFormatZoned.format(currentDate.getTime()));

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}