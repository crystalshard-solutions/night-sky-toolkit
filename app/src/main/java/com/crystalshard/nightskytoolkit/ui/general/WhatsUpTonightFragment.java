package com.crystalshard.nightskytoolkit.ui.general;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.crystalshard.nightskytoolkit.data.WhatsUpResult;
import com.crystalshard.nightskytoolkit.databinding.FragmentWhatsUpTonightBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.PlanetConstants;
import com.crystalshard.tables.SunriseSunset;
import com.crystalshard.utils.Utility;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class WhatsUpTonightFragment extends Fragment {

    private FragmentWhatsUpTonightBinding binding;
    private double DOUBLE_NULL = -99999.0d;
    PlanetConstants planetConstants = new PlanetConstants();
    Double latitude, longitude;
    boolean useDMS;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentWhatsUpTonightBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String sunString;
        String line;
        boolean transitsDuringNight;
        boolean risesDuringNight;
        boolean setsDuringNight;
        String planetStr;
        String planetStr2;
        String greatSpotStr;

        Calendar currentDate = new GregorianCalendar();
        Calendar utcDate = DateTime.getUTCTime(currentDate);
        Calendar utcDateTomorrow = (Calendar) utcDate.clone();
        utcDateTomorrow.add(6, 1);
        Double timezone = DateTime.getTimezone(currentDate);
        /*
        try {
            String timezoneId = sharedPrefs.getString("prefTimezoneID", "Etc/UTC");
            this.prefTimezone = DateTime.getTimezone(timezoneId, currentTime.getTime());
            this.timezoneName = Timezone.getFullName(timezoneId, currentTime);
        } catch (Exception e3) {
            this.prefTimezone = 0.0d;
            this.timezoneName = Timezone.getFullName("Etc/UTC", currentTime);
        }
        latitude = (double) requireActivity().getSharedPreferences("app_preferences", requireContext().MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireActivity().getSharedPreferences("app_preferences", requireContext().MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);

        final ArrayList<WhatsUpResult> eventList = new ArrayList<>();
        boolean alwaysLight = false;
        String sunsetStr = SunriseSunset.getSunset(utcDate, this.prefTimezone, this.longitude, this.latitude);
        String civilTwilightEndStr = SunriseSunset.getCivilTwilightStart(utcDate, this.prefTimezone, this.longitude, this.latitude);
        String nauticalTwilightEndStr = SunriseSunset.getNauticalTwilightStart(utcDate, this.prefTimezone, this.longitude, this.latitude);
        String astroTwilightEndStr = SunriseSunset.getAstronomicalTwilightStart(utcDate, this.prefTimezone, this.longitude, this.latitude);
        Calendar sunsetTime = (Calendar) utcDate.clone();
        if (sunsetStr.equals("---")) {
            sunsetTime.set(11, 12);
            sunsetTime.set(12, 0);
            sunsetTime.set(13, 0);
            sunsetTime.set(14, 0);
            HorizonCoordinate sunHorPos = Coordinate.convertEquToHor(sunsetTime, this.longitude, this.latitude, Sun.getApparentSunPos(sunsetTime));
            if (sunHorPos.altitude > 0.0d) {
                alwaysLight = true;
            }
        } else {
            sunsetTime = DateTime.getUTCTimeFromString(utcDate, sunsetStr, this.prefTimezone);
        }
        String sunriseStr = SunriseSunset.getSunrise(utcDateTomorrow, this.prefTimezone, this.longitude, this.latitude);
        String civilTwilightStartStr = SunriseSunset.getCivilTwilightEnd(utcDateTomorrow, this.prefTimezone, this.longitude, this.latitude);
        String nauticalTwilightStartStr = SunriseSunset.getNauticalTwilightEnd(utcDateTomorrow, this.prefTimezone, this.longitude, this.latitude);
        String astroTwilightStartStr = SunriseSunset.getAstronomicalTwilightEnd(utcDateTomorrow, this.prefTimezone, this.longitude, this.latitude);
        Calendar sunriseTime = (Calendar) utcDateTomorrow.clone();
        if (sunriseStr.equals("---")) {
            sunriseTime.set(11, 12);
            sunriseTime.set(12, 0);
            sunriseTime.set(13, 0);
            sunriseTime.set(14, 0);
        } else {
            sunriseTime = DateTime.getUTCTimeFromString(utcDateTomorrow, sunriseStr, this.prefTimezone);
        }
        if (alwaysLight) {
            eventList.add(new WhatsUpResult(getResources().getString(R.string.always_light), "Ephmerides"));
        } else {
            Calendar sunsetUTC = DateTime.getUTCFromZoneTime(sunsetTime, this.prefTimezone);
            Calendar sunriseUTC = DateTime.getUTCFromZoneTime(sunriseTime, this.prefTimezone);
            long nightLengthMillis = sunriseUTC.getTimeInMillis() - sunsetUTC.getTimeInMillis();
            Calendar midnightUTC = (Calendar) sunsetUTC.clone();
            midnightUTC.add(14, (int) (nightLengthMillis / 2));
            String sunString2 = getResources().getString(R.string.sunset) + ": " + sunsetStr + " " + getResources().getString(R.string.sunrise) + ":" + sunriseStr;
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
                minStr = "0" + String.valueOf(nightMinutes);
            }
            eventList.add(new WhatsUpResult(sunString + "<br/>" + getResources().getString(R.string.length_of_night) + ": " + String.valueOf(nightHours) + ":" + minStr, "Ephemerides-" + getResources().getString(R.string.sun)));
            double moonPhase = Moon.getMoonPhase(sunsetUTC);
            String moonPhaseText = Moon.getMoonStage(getApplicationContext(), Moon.getMoonAge(sunsetUTC));
            String moonRise = Moon.getMoonrise(utcDate, this.prefTimezone, this.longitude, this.latitude);
            String moonSet = Moon.getMoonset(utcDate, this.prefTimezone, this.longitude, this.latitude);
            String moonString = "<b>" + getResources().getString(R.string.moon) + "</b> " + getResources().getString(R.string.rises_at) + " " + moonRise + " " + getResources().getString(R.string.sets_at) + " " + moonSet;
            eventList.add(new WhatsUpResult(moonString + "<br/> " + getResources().getString(R.string.phase) + ": " + Utility.decimalLongFormat.format(100.0d * moonPhase) + "% " + moonPhaseText, "Ephemerides-" + getResources().getString(R.string.moon)));
            EquatorialCoordinate[] planetPos = new EquatorialCoordinate[8];
            boolean[] planetVisible = new boolean[8];
            for (int i = 0; i < 8; i++) {
                if (i != 2) {
                    EquatorialCoordinate planetEquPos = Planets.getApparentEquPos(midnightUTC, PlanetEnum.values()[i]);
                    planetPos[i] = planetEquPos;
                    String planetTransit = Planets.getTransit(utcDate, this.prefTimezone, this.longitude, this.latitude, PlanetEnum.values()[i]);
                    Calendar planetTransitTime = DateTime.getUTCTimeFromString(utcDate, planetTransit, this.prefTimezone);
                    if (planetTransit.equals("---") || planetTransitTime.getTimeInMillis() < sunsetUTC.getTimeInMillis()) {
                        planetTransit = Planets.getTransit(utcDateTomorrow, this.prefTimezone, this.longitude, this.latitude, PlanetEnum.values()[i]);
                        planetTransitTime = DateTime.getUTCTimeFromString(utcDateTomorrow, planetTransit, this.prefTimezone);
                        if (!planetTransit.equals("---") && planetTransitTime.getTimeInMillis() < sunriseUTC.getTimeInMillis()) {
                            transitsDuringNight = true;
                        } else {
                            transitsDuringNight = false;
                        }
                    } else {
                        transitsDuringNight = true;
                    }
                    HorizonCoordinate planetTransitHorPos = Coordinate.convertEquToHor(planetTransitTime, this.longitude, this.latitude, Planets.getApparentEquPos(planetTransitTime, PlanetEnum.values()[i]));
                    String planetRise = Planets.getRise(utcDate, this.prefTimezone, this.longitude, this.latitude, PlanetEnum.values()[i]);
                    Calendar planetRiseTime = DateTime.getUTCTimeFromString(utcDate, planetRise, this.prefTimezone);
                    if (planetRise.equals("---") || planetRiseTime.getTimeInMillis() < sunsetUTC.getTimeInMillis()) {
                        planetRise = Planets.getRise(utcDateTomorrow, this.prefTimezone, this.longitude, this.latitude, PlanetEnum.values()[i]);
                        planetRiseTime = DateTime.getUTCTimeFromString(utcDateTomorrow, planetRise, this.prefTimezone);
                        if (!planetRise.equals("---") && planetRiseTime.getTimeInMillis() < sunriseUTC.getTimeInMillis()) {
                            risesDuringNight = true;
                        } else {
                            risesDuringNight = false;
                        }
                    } else {
                        risesDuringNight = true;
                    }
                    Coordinate.convertEquToHor(planetRiseTime, this.longitude, this.latitude, Planets.getApparentEquPos(planetRiseTime, PlanetEnum.values()[i]));
                    String planetSet = Planets.getSet(utcDate, this.prefTimezone, this.longitude, this.latitude, PlanetEnum.values()[i]);
                    Calendar planetSetTime = DateTime.getUTCTimeFromString(utcDate, planetSet, this.prefTimezone);
                    if (planetSet.equals("---") || planetSetTime.getTimeInMillis() < sunsetUTC.getTimeInMillis()) {
                        planetSet = Planets.getSet(utcDateTomorrow, this.prefTimezone, this.longitude, this.latitude, PlanetEnum.values()[i]);
                        planetSetTime = DateTime.getUTCTimeFromString(utcDateTomorrow, planetSet, this.prefTimezone);
                        if (!planetSet.equals("---") && planetSetTime.getTimeInMillis() < sunriseUTC.getTimeInMillis()) {
                            setsDuringNight = true;
                        } else {
                            setsDuringNight = false;
                        }
                    } else {
                        setsDuringNight = true;
                    }
                    Coordinate.convertEquToHor(planetRiseTime, this.longitude, this.latitude, Planets.getApparentEquPos(planetRiseTime, PlanetEnum.values()[i]));
                    if (setsDuringNight || risesDuringNight || transitsDuringNight) {
                        planetVisible[i] = true;
                        String planetStr3 = "<b>" + getResources().getString(this.planetConstants.planets[i].name) + "</b>";
                        if (planetRiseTime.getTimeInMillis() < planetSetTime.getTimeInMillis()) {
                            planetStr = planetStr3 + " " + getResources().getString(R.string.rises_at) + " " + planetRise + " " + getResources().getString(R.string.sets_at) + " " + planetSet;
                        } else {
                            planetStr = planetStr3 + " " + getResources().getString(R.string.rises_at) + " " + planetRise + " " + getResources().getString(R.string.sets_at) + " " + planetSet;
                        }
                        if (transitsDuringNight) {
                            if (this.useDMS) {
                                planetStr2 = planetStr + "<br/>" + getResources().getString(R.string.transit_is_at) + " " + planetTransit + "(" + getResources().getString(R.string.alt) + " " + planetTransitHorPos.getAltitudeDMS().getString(2) + ")";
                            } else {
                                planetStr2 = planetStr + "<br/>" + getResources().getString(R.string.transit_is_at) + " " + planetTransit + "(" + getResources().getString(R.string.alt) + " " + Utility.decimalLongFormat.format(planetTransitHorPos.altitude) + "°)";
                            }
                        } else {
                            planetStr2 = planetStr + "<br/>" + getResources().getString(R.string.no_transit_visible);
                        }
                        eventList.add(new WhatsUpResult(planetStr2, "Ephemerides-" + this.planetConstants.planets[i].name));
                        if (i == PlanetEnum.Jupiter.ordinal()) {
                            List<Calendar> greatRedSpotTransits = Planets.getRedSpotTransitsForDay(sunsetUTC, 0.0d);
                            String dates = "";
                            for (Calendar spotDate : greatRedSpotTransits) {
                                HorizonCoordinate jupiterHorPos = Coordinate.convertEquToHor(spotDate, this.longitude, this.latitude, Planets.getApparentEquPos(spotDate, PlanetEnum.values()[i]));
                                if (spotDate.getTimeInMillis() < sunriseUTC.getTimeInMillis() && jupiterHorPos.altitude > 0.0d) {
                                    dates = dates + "<br/>" + Utility.timeShortFormat.format(DateTime.getZoneTime(spotDate, this.prefTimezone).getTime());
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
            for (int i3 = 0; i3 < 8; i3++) {
                if (i3 != 2) {
                    Calendar nextDate = Planets.getNextOppositionDate(utcDate, PlanetEnum.values()[i3]);
                    if (nextDate.getTimeInMillis() > sunsetUTC.getTimeInMillis() && nextDate.getTimeInMillis() < sunriseUTC.getTimeInMillis()) {
                        eventList.add(new WhatsUpResult("<b>" + getResources().getString(this.planetConstants.planets[i3].name) + "</b> " + getResources().getString(R.string.is_at_opposition_at) + " " + Utility.timeShortFormat.format(nextDate.getTime()) + "(UTC)", "Conjunction"));
                    }
                    if (i3 == 0 || i3 == 2) {
                        Elongation elong = Planets.getNextGreatestEasternElongation(utcDate, PlanetEnum.values()[i3]);
                        if (elong.date.getTimeInMillis() > sunsetUTC.getTimeInMillis() && elong.date.getTimeInMillis() < sunriseUTC.getTimeInMillis()) {
                            eventList.add(new WhatsUpResult("<b>" + getResources().getString(this.planetConstants.planets[i3].name) + "</b> " + getResources().getString(R.string.is_at_greatest_eastern_elongation_at) + " " + Utility.timeShortFormat.format(nextDate.getTime()) + "(UTC)", "Conjunction"));
                        }
                        Elongation elong2 = Planets.getNextGreatestWesternElongation(utcDate, PlanetEnum.values()[i3]);
                        if (elong2.date.getTimeInMillis() > sunsetUTC.getTimeInMillis() && elong2.date.getTimeInMillis() < sunriseUTC.getTimeInMillis()) {
                            eventList.add(new WhatsUpResult("<b>" + getResources().getString(this.planetConstants.planets[i3].name) + "</b> " + getResources().getString(R.string.is_at_greatest_western_elongation_at) + " " + Utility.timeShortFormat.format(nextDate.getTime()) + "(UTC)", "Conjunction"));
                        }
                    }
                }
            }
            List<EclipseData> eclipses = Eclipses.getLunarEclipses(getApplicationContext(), utcDate.get(1) + 1);
            for (int i4 = 0; i4 < eclipses.size(); i4++) {
                if (eclipses.get(i4).maximumEclipse.getTimeInMillis() > sunsetUTC.getTimeInMillis() && eclipses.get(i4).maximumEclipse.getTimeInMillis() < sunriseUTC.getTimeInMillis()) {
                    String eclipseStr = getResources().getString(R.string.lunar_eclipse_between).replace("{0}", Utility.timeShortFormat.format(eclipses.get(i4).firstContactPenumbra.getTime())).replace("{1}", Utility.timeShortFormat.format(eclipses.get(i4).lastContactPenumbra.getTime()));
                    eventList.add(new WhatsUpResult(eclipseStr + "<br/>" + getResources().getString(R.string.lunar_eclipse_max).replace("{0}", Utility.timeShortFormat.format(eclipses.get(i4).maximumEclipse.getTime())), "Eclipse"));
                }
            }
            int file = R.raw.meteorshowers_en;
            if (Utility.GetLanguage(getApplicationContext()).equals("ru")) {
                file = R.raw.meteorshowers_ru;
            }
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
                } catch (Exception e) {
                }
            } while (line != null);
            try {
                inputStream.close();
            } catch (IOException e2) {
            }
        }

         */
    }


}