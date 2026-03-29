package com.crystalshard.nightskytoolkit.ui.home;

import static android.content.Context.MODE_PRIVATE;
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
import com.crystalshard.nightskytoolkit.contentprovider.CaldwellContentProvider;
import com.crystalshard.nightskytoolkit.contentprovider.CometsContentProvider;
import com.crystalshard.nightskytoolkit.contentprovider.MessierContentProvider;
import com.crystalshard.nightskytoolkit.database.CometsTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentHomeBinding;
import com.crystalshard.tables.*;
import com.crystalshard.utils.Utility;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private Double latitude, longitude;
    private final PlanetConstants planetConstants = new PlanetConstants();

    public static class FeaturedEventModel {
        public String title;
        public Calendar date;
        public String description;
        public int destinationId;
        public String eventTag;

        public FeaturedEventModel(String title, Calendar date, String description, int destinationId, String eventTag) {
            this.title = title;
            this.date = date;
            this.description = description;
            this.destinationId = destinationId;
            this.eventTag = eventTag;
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        latitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);

        GregorianCalendar now = new GregorianCalendar();
        Calendar utcDate = DateTime.getUTCTime(now);

        updateHeroCard(utcDate);
        updatePlanetsCarousel(utcDate);
        updateFeaturedEventsList(now);
        updateDeepSkyList(utcDate);
    }

    private String formatEquinoxName(EquinoxType type) {
        switch (type) {
            case MarchEquinox: return getString(R.string.march_equinox);
            case JuneSolstice: return getString(R.string.june_solstice);
            case SeptemberEquinox: return getString(R.string.september_equinox);
            default: return getString(R.string.december_solstice);
        }
    }

    private void updateFeaturedEventsList(Calendar now) {
        List<FeaturedEventModel> featuredEvents = new ArrayList<>();

        featuredEvents.addAll(getNextPlanetaryEvents(now));
        featuredEvents.addAll(getNextEclipses(now));
        featuredEvents.addAll(getNextEquinoxSolstice(now));
        featuredEvents.addAll(getUpcomingMeteors(now));
        featuredEvents.addAll(getUpcomingComets(now));
        featuredEvents.addAll(getNextLunarPhases(now));

        // Ordenação Cronológica para a RecyclerView
        featuredEvents.sort((e1, e2) -> e1.date.compareTo(e2.date));

        if (!featuredEvents.isEmpty()) {
            binding.rvUpcomingEvents.setLayoutManager(new LinearLayoutManager(getContext()));
            binding.rvUpcomingEvents.setAdapter(new FeaturedEventsAdapter(requireActivity(), featuredEvents));
        }
    }

    private List<FeaturedEventModel> getNextPlanetaryEvents(Calendar now) {
        List<FeaturedEventModel> events = new ArrayList<>();

        FeaturedEventModel nextGeneralConj = null;
        FeaturedEventModel nextInfConj = null;
        FeaturedEventModel nextOpp = null;
        FeaturedEventModel nextEastElong = null;
        FeaturedEventModel nextWestElong = null;

        for (int i = 0; i < 8; i++) {
            if (i == 2) continue; // Pula a Terra
            PlanetEnum p = PlanetEnum.values()[i];
            String pName = getString(planetConstants.planets[i].name);

            Calendar cDate = Planets.getNextConjunctionDate(now, p);
            Calendar oDate = Planets.getNextOppositionDate(now, p);

            String tag = "Planetary|" + p.name();

            if (i == 0 || i == 1) { // Mercúrio e Vênus
                if (cDate != null && cDate.after(now)) {
                    if (nextGeneralConj == null || cDate.before(nextGeneralConj.date)) {
                        nextGeneralConj = new FeaturedEventModel(R.string.conjunction + ": " + pName, cDate, "Atrás do Sol (Superior)", R.id.nav_conjunction_opposition, tag);
                    }
                }

                if (oDate != null && oDate.after(now)) {
                    if (nextInfConj == null || oDate.before(nextInfConj.date)) {
                        nextInfConj = new FeaturedEventModel(R.string.inferior_conjunction + ": " + pName, oDate, "Entre a Terra e o Sol", R.id.nav_conjunction_opposition, tag);
                    }
                }

                Elongation ee = Planets.getNextGreatestEasternElongation(now, p);
                if (ee != null && ee.date.after(now) && (nextEastElong == null || ee.date.before(nextEastElong.date))) {
                    nextEastElong = new FeaturedEventModel("Elongação Leste: " + pName, ee.date, "Melhor visibilidade ao entardecer", R.id.nav_conjunction_opposition, tag);
                }

                Elongation we = Planets.getNextGreatestWesternElongation(now, p);
                if (we != null && we.date.after(now) && (nextWestElong == null || we.date.before(nextWestElong.date))) {
                    nextWestElong = new FeaturedEventModel("Elongação Oeste: " + pName, we.date, "Melhor visibilidade ao amanhecer", R.id.nav_conjunction_opposition, tag);
                }

            } else { // Planetas Externos
                if (cDate != null && cDate.after(now)) {
                    if (nextGeneralConj == null || cDate.before(nextGeneralConj.date)) {
                        nextGeneralConj = new FeaturedEventModel("Conjunção: " + pName, cDate, "Alinhamento com o Sol", R.id.nav_conjunction_opposition, tag);
                    }
                }

                if (oDate != null && oDate.after(now)) {
                    if (nextOpp == null || oDate.before(nextOpp.date)) {
                        nextOpp = new FeaturedEventModel("Oposição: " + pName, oDate, "Brilho máximo e melhor visibilidade", R.id.nav_conjunction_opposition, tag);
                    }
                }
            }
        }

        if (nextGeneralConj != null) events.add(nextGeneralConj);
        if (nextInfConj != null) events.add(nextInfConj);
        if (nextOpp != null) events.add(nextOpp);
        if (nextEastElong != null) events.add(nextEastElong);
        if (nextWestElong != null) events.add(nextWestElong);

        return events;
    }

    private List<FeaturedEventModel> getNextEclipses(Calendar now) {
        List<FeaturedEventModel> events = new ArrayList<>();
        int year = now.get(Calendar.YEAR);
        EclipseData nextSolar = null, nextLunar = null;

        for (int y = year; y <= year + 1; y++) {
            for (EclipseData e : Eclipses.getSolarEclipses(requireContext(), y)) {
                if (e.maximumEclipse.after(now) && (nextSolar == null || e.maximumEclipse.before(nextSolar.maximumEclipse))) nextSolar = e;
            }
            for (EclipseData e : Eclipses.getLunarEclipses(requireContext(), y)) {
                if (e.maximumEclipse.after(now) && (nextLunar == null || e.maximumEclipse.before(nextLunar.maximumEclipse))) nextLunar = e;
            }
        }
        if (nextSolar != null) events.add(new FeaturedEventModel("Eclipse Solar " + nextSolar.type, nextSolar.maximumEclipse, "Evento Solar", R.id.nav_eclipses, "Eclipse"));
        if (nextLunar != null) events.add(new FeaturedEventModel("Eclipse Lunar " + nextLunar.type, nextLunar.maximumEclipse, "Evento Lunar", R.id.nav_eclipses, "Eclipse"));
        return events;
    }

    private List<FeaturedEventModel> getNextEquinoxSolstice(Calendar now) {
        List<FeaturedEventModel> events = new ArrayList<>();
        FeaturedEventModel next = null;
        int year = now.get(Calendar.YEAR);

        for (int y = year; y <= year + 1; y++) {
            for (EquinoxType type : EquinoxType.values()) {
                Calendar d = Equinoxes.getEquinox(y, type);
                if (d.after(now) && (next == null || d.before(next.date))) {
                    next = new FeaturedEventModel(formatEquinoxName(type), d, "Mudança de Estação", R.id.nav_equinoxes, "Equinox");
                }
            }
        }
        if (next != null) events.add(next);
        return events;
    }

    private List<FeaturedEventModel> getUpcomingMeteors(Calendar now) {
        List<FeaturedEventModel> events = new ArrayList<>();
        FeaturedEventModel next = null;

        try (InputStream is = getResources().openRawResource(R.raw.meteorshowers);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                Calendar peak = (Calendar) now.clone();
                peak.set(Calendar.MONTH, Integer.parseInt(data[5]) - 1);
                peak.set(Calendar.DAY_OF_MONTH, Integer.parseInt(data[6]));

                if (peak.before(now)) peak.add(Calendar.YEAR, 1);

                if (next == null || peak.before(next.date)) {
                    next = new FeaturedEventModel(getString(R.string.showers) + ": " + data[0], peak, data[10] + " ZHR", R.id.nav_meteor_showers, "Meteor Shower");
                }
            }
        } catch (IOException ignored) {}

        if (next != null) events.add(next);
        return events;
    }

    private List<FeaturedEventModel> getUpcomingComets(Calendar now) {
        List<FeaturedEventModel> events = new ArrayList<>();
        FeaturedEventModel next = null;

        try (Cursor cursor = requireActivity().getContentResolver().query(CometsContentProvider.ALL_URI, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    String name = cursor.getString(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_NAME));
                    double periJD = cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIHELIONJD));
                    double period = cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIOD));
                    Calendar d = DateTime.getDateFromJD(periJD);

                    if (d.before(now) && period > 0) {
                        double curJD = DateTime.getJulianDay(now);
                        while (periJD < curJD) periJD += period * 365.2422d;
                        d = DateTime.getDateFromJD(periJD);
                    }

                    if (d.after(now) && (next == null || d.before(next.date))) {
                        next = new FeaturedEventModel(getString(R.string.submenu_comet) + ": " + name, d, getString(R.string.perihelion), R.id.nav_comet_details, "Comet|" + name);
                    }
                } while (cursor.moveToNext());
            }
        }
        if (next != null) events.add(next);
        return events;
    }

    private List<FeaturedEventModel> getNextLunarPhases(Calendar now) {
        List<FeaturedEventModel> events = new ArrayList<>();
        List<FeaturedEventModel> nextPhases = new ArrayList<>();

        // Captura o nome da Lua traduzido de forma segura
        String moonName = getString(R.string.moon);
        String tag = "Ephemerides|" + moonName;

        nextPhases.add(new FeaturedEventModel(getString(R.string.newm), Moon.getNextNewMoonOld(now), "Início do Ciclo Lunar", R.id.nav_ephemerides, tag));
        nextPhases.add(new FeaturedEventModel("Quarto Crescente", Moon.getNextFirstQuarterOld(now), "Fase Crescente", R.id.nav_ephemerides, tag));
        nextPhases.add(new FeaturedEventModel(getString(R.string.full), Moon.getNextFullMoonOld(now), "Iluminação Máxima", R.id.nav_ephemerides, tag));
        nextPhases.add(new FeaturedEventModel("Quarto Minguante", Moon.getNextLastQuarterOld(now), "Fase Minguante", R.id.nav_ephemerides, tag));

        nextPhases.sort((e1, e2) -> e1.date.compareTo(e2.date));

        if (!nextPhases.isEmpty()) {
            events.add(nextPhases.get(0));
        }

        return events;
    }

    // --- MÉTODOS DE SUPORTE À UI (HERO, PLANETAS, DEEP SKY) ---

    private void updateHeroCard(Calendar utcDate) {
        double prefTimezone = 0.0;
        try { prefTimezone = DateTime.getTimezone(utcDate); } catch (Exception ignored) {}
        GregorianCalendar now = new GregorianCalendar();
        int nowMin = (now.get(Calendar.HOUR_OF_DAY) * 60) + now.get(Calendar.MINUTE);

        String sunrise = SunriseSunset.getSunrise(utcDate, prefTimezone, longitude, latitude);
        String sunset = SunriseSunset.getSunset(utcDate, prefTimezone, longitude, latitude);
        String astroStartStr = SunriseSunset.getAstronomicalTwilightStart(utcDate, prefTimezone, longitude, latitude);
        String astroEndStr = SunriseSunset.getAstronomicalTwilightEnd(utcDate, prefTimezone, longitude, latitude);

        binding.txtSunRange.setText(sunrise + " — " + sunset);
        binding.txtAstroTwilightRange.setText(astroStartStr + " — " + astroEndStr);

        int sunRiseMin = Utility.timeToMinutes(sunrise);
        int sunSetMin = Utility.timeToMinutes(sunset);

        boolean isDaytime;
        if (sunRiseMin < sunSetMin) {
            isDaytime = nowMin >= sunRiseMin && nowMin < sunSetMin;
        } else {
            isDaytime = nowMin >= sunRiseMin || nowMin < sunSetMin;
        }

        double moonPhase = Moon.getMoonPhase(utcDate);
        double moonAge = Moon.getMoonAge(utcDate);
        String moonRiseStr = Moon.getMoonrise(utcDate, prefTimezone, longitude, latitude);
        String moonSetStr = Moon.getMoonset(utcDate, prefTimezone, longitude, latitude);

        binding.txtMoonRange.setText(moonRiseStr + " — " + moonSetStr);
        binding.txtMoonSummary.setText(Moon.getMoonStage(requireContext(), moonAge) + " • " + (int)(moonPhase * 100) + "%");
        renderCustomMoon(moonPhase, moonAge);

        int astroStart = Utility.timeToMinutes(astroStartStr);
        int astroEnd = Utility.timeToMinutes(astroEndStr);
        int mRise = Utility.timeToMinutes(moonRiseStr);
        int mSet = Utility.timeToMinutes(moonSetStr);

        int nightEnd = (astroEnd < astroStart) ? astroEnd + 1440 : astroEnd;
        int adjustedMSet = (mSet < astroStart) ? mSet + 1440 : mSet;
        int adjustedMRise = (mRise < astroStart) ? mRise + 1440 : mRise;

        int idealStart = -1, idealEnd = -1;

        boolean moonRisesDuringNight = adjustedMRise > astroStart && adjustedMRise < nightEnd;
        boolean moonSetsDuringNight = adjustedMSet > astroStart && adjustedMSet < nightEnd;

        if (moonPhase < 0.15) {
            idealStart = astroStart;
            idealEnd = nightEnd;
        } else if (moonRisesDuringNight && moonSetsDuringNight) {
            if (adjustedMSet < adjustedMRise) {
                idealStart = adjustedMSet;
                idealEnd = adjustedMRise;
            } else {
                idealStart = astroStart;
                idealEnd = adjustedMRise;
            }
        } else if (moonSetsDuringNight) {
            idealStart = adjustedMSet;
            idealEnd = nightEnd;
        } else if (moonRisesDuringNight) {
            idealStart = astroStart;
            idealEnd = adjustedMRise;
        } else {
            int midNight = (astroStart + nightEnd) / 2;
            int midNightNorm = midNight % 1440;
            boolean isMoonUp = (mRise < mSet) ?
                    (midNightNorm >= mRise && midNightNorm <= mSet) :
                    (midNightNorm >= mRise || midNightNorm <= mSet);

            if (!isMoonUp) {
                idealStart = astroStart;
                idealEnd = nightEnd;
            }
        }

        String statusText;
        if (isDaytime) {
            statusText = "Céu Diurno";
        } else if (idealStart != -1) {
            int currentNightMin = nowMin < 720 ? nowMin + 1440 : nowMin;
            if (currentNightMin >= idealStart && currentNightMin < idealEnd) {
                statusText = "Ideal para Céu Profundo";
            } else {
                statusText = "Observação Lunar/Planetária";
            }
        } else {
            statusText = "Observação Lunar/Planetária";
        }

        binding.txtNightQuality.setText(statusText);

        binding.txtDeepSkyRange.setText(idealStart != -1 ?
                Utility.minutesToTime(idealStart % 1440) + " — " + Utility.minutesToTime(idealEnd % 1440) :
                "--:-- — --:--");

        binding.txtCardLocationFooter.setText(String.format("Lat: %.2f Lon: %.2f | %s", latitude, longitude, Utility.dateTimeFormatZoned.format(now.getTime())));
    }

    private void renderCustomMoon(double phase, double age) {
        float density = getResources().getDisplayMetrics().density;
        int sizePx = (int) (60 * density);
        binding.imgMoonPhase.drawPhase = true;
        double sizeRatio = sizePx / 200.0d;
        binding.imgMoonPhase.radius = (int) Math.round(95.0d * sizeRatio);
        binding.imgMoonPhase.centreX = sizePx / 2;
        binding.imgMoonPhase.centreY = sizePx / 2;
        binding.imgMoonPhase.phase = phase;
        boolean darkLeft = age < Constant.MOON_ORBITALPERIOD / 2.0d;
        if (latitude > 0.0d) darkLeft = !darkLeft;
        binding.imgMoonPhase.darkLeft = darkLeft;
        binding.imgMoonPhase.invalidate();
    }

    private void updatePlanetsCarousel(Calendar utcDate) {
        List<PlanetsAdapter.PlanetModel> visiblePlanets = new ArrayList<>();

        for (int i = 0; i < 8; i++) {
            if (i == 2) continue; // Pula a Terra

            PlanetEnum p = PlanetEnum.values()[i];
            HorizonCoordinate hor = Coordinate.convertEquToHor(utcDate, longitude, latitude, Planets.getApparentEquPos(utcDate, p));

            if (hor.altitude > 0) {
                // Prepara os dados extras para o desenho da fase
                boolean drawPhase = (p == PlanetEnum.Mercury || p == PlanetEnum.Venus);
                double phase = 1.0;
                boolean darkLeft = false;

                if (drawPhase) {
                    phase = Planets.getPhase(utcDate, p);
                    Calendar nextOpp = Planets.getNextOppositionDate(utcDate, p);
                    Calendar nextConj = Planets.getNextConjunctionDate(utcDate, p);
                    darkLeft = nextOpp.getTimeInMillis() > nextConj.getTimeInMillis();
                }

                // Adiciona o planeta na lista com o modelo atualizado
                visiblePlanets.add(new PlanetsAdapter.PlanetModel(
                        getString(planetConstants.planets[i].name),
                        Planets.getMagnitude(utcDate, p),
                        hor.altitude,
                        Utility.getPlanetIcon(p),
                        p,           // Passamos o Enum para o Adapter saber qual planeta é
                        drawPhase,
                        phase,
                        darkLeft
                ));
            }
        }

        binding.rvVisibleNow.setVisibility(visiblePlanets.isEmpty() ? View.GONE : View.VISIBLE);
        binding.txtNoPlanets.setVisibility(visiblePlanets.isEmpty() ? View.VISIBLE : View.GONE);
        if (!visiblePlanets.isEmpty()) binding.rvVisibleNow.setAdapter(new PlanetsAdapter(requireActivity(), visiblePlanets));
    }

    private void updateDeepSkyList(Calendar utcDate) {
        List<DeepSkyAdapter.DeepSkyModel> combinedTop10 = new ArrayList<>();
        List<DeepSkyAdapter.DeepSkyModel> m = getVisibleFromCatalog(MessierContentProvider.ALL_URI, new String[]{"id","name","type","mag","ra","decl"}, "M", utcDate);
        List<DeepSkyAdapter.DeepSkyModel> c = getVisibleFromCatalog(CaldwellContentProvider.ALL_URI, new String[]{"id","name","type","mag","ra","decl"}, "C", utcDate);
        m.sort((o1, o2) -> Double.compare(o1.magnitude, o2.magnitude));
        c.sort((o1, o2) -> Double.compare(o1.magnitude, o2.magnitude));
        for (int i = 0; i < Math.min(5, m.size()); i++) combinedTop10.add(m.get(i));
        for (int i = 0; i < Math.min(5, c.size()); i++) combinedTop10.add(c.get(i));
        combinedTop10.sort((o1, o2) -> Double.compare(o1.magnitude, o2.magnitude));
        binding.rvDeepSkyHighlights.setAdapter(new DeepSkyAdapter(requireActivity(), combinedTop10));
    }

    private List<DeepSkyAdapter.DeepSkyModel> getVisibleFromCatalog(Uri uri, String[] projection, String prefix, Calendar utcDate) {
        List<DeepSkyAdapter.DeepSkyModel> visibleList = new ArrayList<>();
        try (Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    double ra = cursor.getDouble(cursor.getColumnIndexOrThrow("ra"));
                    double dec = cursor.getDouble(cursor.getColumnIndexOrThrow("decl"));
                    HorizonCoordinate hor = Coordinate.convertEquToHor(utcDate, longitude, latitude, new EquatorialCoordinate(ra, dec));
                    if (hor.altitude > 0) {
                        int rawId = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                        String cleanId = String.valueOf(rawId).trim();
                        double mag = cursor.isNull(cursor.getColumnIndexOrThrow("mag")) ? 15.0 : cursor.getDouble(cursor.getColumnIndexOrThrow("mag"));
                        int imageRes = getResources().getIdentifier(prefix.toLowerCase() + cleanId, "drawable", requireActivity().getPackageName());
                        visibleList.add(new DeepSkyAdapter.DeepSkyModel(prefix + cleanId, cursor.getString(cursor.getColumnIndexOrThrow("name")), cursor.getString(cursor.getColumnIndexOrThrow("type")), mag, hor.altitude, imageRes == 0 ? android.R.drawable.ic_menu_gallery : imageRes));
                    }
                } while (cursor.moveToNext());
            }
        } catch (Exception ignored) {}
        return visibleList;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}