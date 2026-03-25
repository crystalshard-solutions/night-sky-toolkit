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
import com.crystalshard.nightskytoolkit.database.CaldwellTable;
import com.crystalshard.nightskytoolkit.database.CometsTable;
import com.crystalshard.nightskytoolkit.database.MessierTable;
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

    // Modelo para o Mural de Eventos (Cards Verdes)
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

        // 1. Setup de Localização e Tempo
        latitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);

        GregorianCalendar now = new GregorianCalendar();
        Calendar utcDate = DateTime.getUTCTime(now);

        // 2. Orquestração da UI
        updateHeroCard(utcDate);
        updatePlanetsCarousel(utcDate);
        updateFeaturedEventsList(now);
        updateDeepSkyList(utcDate);

    }

    private void updateHeroCard(Calendar utcDate) {
        double prefTimezone = 0.0;
        try { prefTimezone = DateTime.getTimezone(utcDate); } catch (Exception ignored) {}

        // 0. Obter horário local atual em minutos para a lógica de "É dia?"
        GregorianCalendar now = new GregorianCalendar();
        int nowMin = (now.get(Calendar.HOUR_OF_DAY) * 60) + now.get(Calendar.MINUTE);

        // 1. Cálculos do Sol
        String sunrise = SunriseSunset.getSunrise(utcDate, prefTimezone, longitude, latitude);
        String sunset = SunriseSunset.getSunset(utcDate, prefTimezone, longitude, latitude);
        String astroStartStr = SunriseSunset.getAstronomicalTwilightStart(utcDate, prefTimezone, longitude, latitude);
        String astroEndStr = SunriseSunset.getAstronomicalTwilightEnd(utcDate, prefTimezone, longitude, latitude);

        binding.txtSunRange.setText(sunrise + " — " + sunset);
        binding.txtAstroTwilightRange.setText(astroStartStr + " — " + astroEndStr);

        int sunRiseMin = Utility.timeToMinutes(sunrise);
        int sunSetMin = Utility.timeToMinutes(sunset);
        boolean isDaytime = nowMin >= sunRiseMin && nowMin < sunSetMin;

        // 2. Cálculos da Lua
        double moonPhase = Moon.getMoonPhase(utcDate);
        double moonAge = Moon.getMoonAge(utcDate);
        String moonRiseStr = Moon.getMoonrise(utcDate, prefTimezone, longitude, latitude);
        String moonSetStr = Moon.getMoonset(utcDate, prefTimezone, longitude, latitude);

        binding.txtMoonRange.setText(moonRiseStr + " — " + moonSetStr);
        binding.txtMoonSummary.setText(Moon.getMoonStage(requireContext(), moonAge) + " • " + (int)(moonPhase * 100) + "%");
        renderCustomMoon(moonPhase, moonAge);

        // 3. Janela de Céu Profundo Ideal
        int astroStart = Utility.timeToMinutes(astroStartStr);
        int astroEnd = Utility.timeToMinutes(astroEndStr);
        int mRise = Utility.timeToMinutes(moonRiseStr);
        int mSet = Utility.timeToMinutes(moonSetStr);
        int nightEnd = (astroEnd < astroStart) ? astroEnd + 1440 : astroEnd;

        int idealStart = -1, idealEnd = -1;

        if (moonPhase < 0.15) {
            idealStart = astroStart; idealEnd = nightEnd;
        } else if (mSet > astroStart && mSet < nightEnd) {
            idealStart = mSet; idealEnd = nightEnd;
        } else if (mRise > astroStart && mRise < nightEnd) {
            idealStart = astroStart; idealEnd = mRise;
        }

        // 4. Definição do Texto de Qualidade
        if (isDaytime) {
            // Se estiver de dia, o foco é observação solar
            binding.txtNightQuality.setText("Céu Diurno");
        } else {
            // Se estiver de noite, aplicamos a lógica de DSO vs Lua/Planetas
            if (idealStart != -1 && idealStart < idealEnd) {
                binding.txtNightQuality.setText("Ideal para Céu Profundo");
            } else {
                binding.txtNightQuality.setText("Observação Lunar/Planetária");
            }
        }

        // Mostramos a janela ideal mesmo se for dia, para o usuário planejar a noite
        if (idealStart != -1 && idealStart < idealEnd) {
            binding.txtDeepSkyRange.setText(Utility.minutesToTime(idealStart) + " — " + Utility.minutesToTime(idealEnd));
        } else {
            binding.txtDeepSkyRange.setText("--:-- — --:--");
        }

        // 5. Rodapé Interno do Card
        binding.txtCardLocationFooter.setText(String.format("Lat: %.2f Lon: %.2f | %s", latitude, longitude,
                Utility.dateTimeFormatZoned.format(now.getTime())));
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

        // Lógica de Hemisfério (Crucial para Vitória da Conquista)
        boolean darkLeft = age < Constant.MOON_ORBITALPERIOD / 2.0d;
        if (latitude > 0.0d) { darkLeft = !darkLeft; }

        binding.imgMoonPhase.darkLeft = darkLeft;
        binding.imgMoonPhase.invalidate();
    }

    private void updateFeaturedEventsList(Calendar currentDate) {
        List<FeaturedEventModel> allEvents = new ArrayList<>();
        allEvents.addAll(getUpcomingMeteors(currentDate, 30));
        allEvents.addAll(getUpcomingComets(currentDate, 30)); // Alterado de 60 para 30

        // Ordena cronologicamente
        allEvents.sort((e1, e2) -> e1.date.compareTo(e2.date));

        if (!allEvents.isEmpty()) {
            binding.rvUpcomingEvents.setLayoutManager(new LinearLayoutManager(getContext()));
            binding.rvUpcomingEvents.setAdapter(new FeaturedEventsAdapter(requireActivity(), allEvents));
        }
    }

    private List<FeaturedEventModel> getUpcomingMeteors(Calendar now, int daysThreshold) {
        List<FeaturedEventModel> events = new ArrayList<>();
        int file = Utility.GetLanguage(requireContext()).equals("en") ? R.raw.meteorshowers_en : R.raw.meteorshowers_br;
        Calendar limitDate = (Calendar) now.clone();
        limitDate.add(Calendar.DAY_OF_YEAR, daysThreshold);

        try (InputStream is = getResources().openRawResource(file);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                Calendar peak = (Calendar) now.clone();
                peak.set(Calendar.MONTH, Integer.parseInt(data[5]));
                peak.set(Calendar.DAY_OF_MONTH, Integer.parseInt(data[6]));
                if (peak.before(now)) peak.add(Calendar.YEAR, 1);

                if (peak.before(limitDate)) {
                    events.add(new FeaturedEventModel(getString(R.string.showers) + ": " + data[0], peak, data[10] + " met./h (ZHR)", R.id.nav_meteor_showers, "Meteor Shower"));
                }
            }
        } catch (IOException ignored) {}
        return events;
    }

    private List<FeaturedEventModel> getUpcomingComets(Calendar now, int daysThreshold) {
        List<FeaturedEventModel> events = new ArrayList<>();
        Calendar limitDate = (Calendar) now.clone();
        limitDate.add(Calendar.DAY_OF_YEAR, daysThreshold);

        Uri uri = CometsContentProvider.ALL_URI;
        String[] proj = {CometsTable.COLUMN_NAME, CometsTable.COLUMN_COMETTYPE, CometsTable.COLUMN_PERIHELIONJD, CometsTable.COLUMN_PERIOD};

        try (Cursor cursor = requireActivity().getContentResolver().query(uri, proj, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    String name = cursor.getString(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_NAME));
                    String type = cursor.getString(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_COMETTYPE));
                    double periJD = cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIHELIONJD));
                    double period = cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIOD)) ? -99999.0 : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIOD));

                    Calendar periDate;
                    if (!type.equals("Periodic") || period == -99999.0) {
                        periDate = DateTime.getDateFromJD(periJD);
                    } else {
                        double curJD = DateTime.getJulianDay(now);
                        double nextJD = periJD;
                        while (nextJD < curJD) nextJD += period * 365.2422d;
                        periDate = DateTime.getDateFromJD(nextJD);
                    }

                    if (periDate.after(now) && periDate.before(limitDate)) {
                        events.add(new FeaturedEventModel(getString(R.string.submenu_comet) + ": " + name, periDate, getString(R.string.perihelion), R.id.nav_comet_details, "Comet-" + name));
                    }
                } while (cursor.moveToNext());
            }
        }
        return events;
    }

    private void updatePlanetsCarousel(Calendar utcDate) {
        List<PlanetsAdapter.PlanetModel> visiblePlanets = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            if (i == 2) continue;
            PlanetEnum p = PlanetEnum.values()[i];
            HorizonCoordinate hor = Coordinate.convertEquToHor(utcDate, longitude, latitude, Planets.getApparentEquPos(utcDate, p));
            if (hor.altitude > 0) {
                visiblePlanets.add(new PlanetsAdapter.PlanetModel(getString(planetConstants.planets[i].name), Planets.getMagnitude(utcDate, p), hor.altitude, Utility.getPlanetIcon(p)));
            }
        }

        boolean empty = visiblePlanets.isEmpty();
        binding.rvVisibleNow.setVisibility(empty ? View.GONE : View.VISIBLE);
        binding.txtNoPlanets.setVisibility(empty ? View.VISIBLE : View.GONE);

        if (!empty) {
            binding.rvVisibleNow.setAdapter(new PlanetsAdapter(requireActivity(), visiblePlanets));
        }
    }

    private void updateDeepSkyList(Calendar utcDate) {
        List<DeepSkyAdapter.DeepSkyModel> combinedTop10 = new ArrayList<>();

        // 1. Pega TODOS os visíveis do Messier e ordena para isolar os 5 melhores
        List<DeepSkyAdapter.DeepSkyModel> allMessier = getVisibleFromCatalog(
                MessierContentProvider.ALL_URI,
                new String[]{MessierTable.COLUMN_ID, MessierTable.COLUMN_NAME, MessierTable.COLUMN_TYPE, MessierTable.COLUMN_MAG, MessierTable.COLUMN_RA, MessierTable.COLUMN_DECLINATION},
                "M", utcDate);

        allMessier.sort((o1, o2) -> Double.compare(o1.magnitude, o2.magnitude));
        for (int i = 0; i < Math.min(5, allMessier.size()); i++) {
            combinedTop10.add(allMessier.get(i));
        }

        // 2. Pega TODOS os visíveis do Caldwell e ordena para isolar os 5 melhores
        List<DeepSkyAdapter.DeepSkyModel> allCaldwell = getVisibleFromCatalog(
                CaldwellContentProvider.ALL_URI,
                new String[]{CaldwellTable.COLUMN_ID, CaldwellTable.COLUMN_NAME, CaldwellTable.COLUMN_TYPE, CaldwellTable.COLUMN_MAG, CaldwellTable.COLUMN_RA, CaldwellTable.COLUMN_DECLINATION},
                "C", utcDate);

        allCaldwell.sort((o1, o2) -> Double.compare(o1.magnitude, o2.magnitude));
        for (int i = 0; i < Math.min(5, allCaldwell.size()); i++) {
            combinedTop10.add(allCaldwell.get(i));
        }

        // 3. O Pulo do Gato: Ordenação Final entre os 10 selecionados
        combinedTop10.sort((o1, o2) -> Double.compare(o1.magnitude, o2.magnitude));

        // 4. Atualiza o RecyclerView
        binding.rvDeepSkyHighlights.setAdapter(new DeepSkyAdapter(requireActivity(), combinedTop10));
    }

    /**
     * Método auxiliar para consultar qualquer catálogo e filtrar apenas o que está visível.
     */
    private List<DeepSkyAdapter.DeepSkyModel> getVisibleFromCatalog(Uri uri, String[] projection, String prefix, Calendar utcDate) {
        List<DeepSkyAdapter.DeepSkyModel> visibleList = new ArrayList<>();
        final double DOUBLE_NULL = -99999.0d;

        try (Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    // 1. Coordenadas e Cálculo de Altitude
                    double ra = cursor.isNull(cursor.getColumnIndexOrThrow("ra")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("ra"));
                    double dec = cursor.isNull(cursor.getColumnIndexOrThrow("decl")) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow("decl"));

                    if (ra == DOUBLE_NULL || dec == DOUBLE_NULL) continue;

                    HorizonCoordinate horPos = Coordinate.convertEquToHor(utcDate, longitude, latitude, new EquatorialCoordinate(ra, dec));

                    // 2. Filtro de Horizonte
                    if (horPos.altitude > 0) {
                        // TRATAMENTO DO ID: Forçamos a conversão de int para String para evitar "1.0"
                        int rawId = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                        String cleanId = String.valueOf(rawId).trim();

                        String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                        String type = cursor.getString(cursor.getColumnIndexOrThrow("type"));
                        double mag = cursor.isNull(cursor.getColumnIndexOrThrow("mag")) ? 15.0 : cursor.getDouble(cursor.getColumnIndexOrThrow("mag"));

                        // 3. RESOLUÇÃO DA IMAGEM (A ponte para a pasta drawable)
                        // Constrói o nome exatamente como está no seu arquivo (m1, c20)
                        String resourceName = prefix.toLowerCase().trim() + cleanId;

                        int imageRes = requireActivity().getResources().getIdentifier(
                                resourceName,
                                "drawable",
                                requireActivity().getPackageName()
                        );

                        // LOG DE DIAGNÓSTICO: Abra o Logcat e filtre por "DEEP_SKY_DEBUG"
                        android.util.Log.d("DEEP_SKY_DEBUG", "Tentando: " + resourceName + " | Encontrado ID: " + imageRes);

                        // 4. FALLBACK: Se não achar, usa o ícone de galeria nativo
                        if (imageRes == 0) {
                            imageRes = android.R.drawable.ic_menu_gallery;
                        }

                        visibleList.add(new DeepSkyAdapter.DeepSkyModel(
                                prefix.toUpperCase() + cleanId, // Ex: M42
                                name,
                                type,
                                mag,
                                horPos.altitude,
                                imageRes
                        ));
                    }
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            android.util.Log.e("DEEP_SKY_DEBUG", "Erro na query do catálogo: " + e.getMessage());
        }
        return visibleList;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}