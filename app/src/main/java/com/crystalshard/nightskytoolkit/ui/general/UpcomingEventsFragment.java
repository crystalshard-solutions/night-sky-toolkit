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
import com.crystalshard.nightskytoolkit.contentprovider.CometsContentProvider;
import com.crystalshard.nightskytoolkit.data.CometSearchResult;
import com.crystalshard.nightskytoolkit.data.UpcomingEventResult;
import com.crystalshard.nightskytoolkit.database.CometsTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentUpcomingEventsBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.EclipseData;
import com.crystalshard.tables.Eclipses;
import com.crystalshard.tables.Elongation;
import com.crystalshard.tables.EquinoxType;
import com.crystalshard.tables.Equinoxes;
import com.crystalshard.tables.Moon;
import com.crystalshard.tables.PlanetConstants;
import com.crystalshard.tables.PlanetEnum;
import com.crystalshard.tables.Planets;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.List;

public class UpcomingEventsFragment extends Fragment {

    public UpcomingEventsFragment(){}
    private FragmentUpcomingEventsBinding binding;
    PlanetConstants planetConstants = new PlanetConstants();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentUpcomingEventsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Calendar perihelionDate;
        String line = null;
        ArrayList<UpcomingEventResult> arrayList = new ArrayList();
        Calendar currentDate = DateTime.getDatePart(new GregorianCalendar());
        Calendar endDate = (Calendar) currentDate.clone();
        endDate.add(6, 30);

        // Conjunction and opposition
        for (int i = 0; i < 8; i++) {
            if (i != 2) { // Not Earth
                Calendar nextDate = Planets.getNextConjunctionDate(currentDate, PlanetEnum.values()[i]);
                if (nextDate.getTimeInMillis() > currentDate.getTimeInMillis() && nextDate.getTimeInMillis() < endDate.getTimeInMillis()) {
                    arrayList.add(new UpcomingEventResult((Calendar) nextDate.clone(),
                            getResources().getString(R.string.is_at_conjunction).replace("{0}", getResources().getString(this.planetConstants.planets[i].name)),
                            "Conjunction", false));
                }
                Calendar nextDate2 = Planets.getNextOppositionDate(currentDate, PlanetEnum.values()[i]);
                if (nextDate2.getTimeInMillis() > currentDate.getTimeInMillis() && nextDate2.getTimeInMillis() < endDate.getTimeInMillis()) {
                    arrayList.add(new UpcomingEventResult((Calendar) nextDate2.clone(),
                            getResources().getString(R.string.is_at_opposition).replace("{0}", getResources().getString(this.planetConstants.planets[i].name)),
                            "Conjunction", false));
                }
                if (i == 0 || i == 1) { // Mercury and Venus elongation
                    Elongation elong = Planets.getNextGreatestEasternElongation(currentDate, PlanetEnum.values()[i]);
                    if (elong.date.getTimeInMillis() > currentDate.getTimeInMillis() && elong.date.getTimeInMillis() < endDate.getTimeInMillis()) {
                        arrayList.add(new UpcomingEventResult((Calendar) elong.date.clone(),
                                getResources().getString(R.string.is_at_greatest_eastern_elongation).replace("{0}", getResources().getString(this.planetConstants.planets[i].name)),
                                "Conjunction", false));
                    }
                    Elongation elong2 = Planets.getNextGreatestWesternElongation(currentDate, PlanetEnum.values()[i]);
                    if (elong2.date.getTimeInMillis() > currentDate.getTimeInMillis() && elong2.date.getTimeInMillis() < endDate.getTimeInMillis()) {
                        arrayList.add(new UpcomingEventResult((Calendar) elong2.date.clone(),
                                getResources().getString(R.string.is_at_greatest_western_elongation).replace("{0}", getResources().getString(this.planetConstants.planets[i].name)),
                                "Conjunction", false));
                    }
                }
            }
        }

        // Aphelion and perihelion
        for (int i2 = 0; i2 < 8; i2++) {
            Calendar nextDate3 = Planets.getPerihelionDate(currentDate, PlanetEnum.values()[i2]);
            if (nextDate3.getTimeInMillis() > currentDate.getTimeInMillis() && nextDate3.getTimeInMillis() < endDate.getTimeInMillis()) {
                arrayList.add(new UpcomingEventResult((Calendar) nextDate3.clone(),
                        getResources().getString(R.string.is_at_perihelion).replace("{0}", getResources().getString(this.planetConstants.planets[i2].name)),
                        "Ephemerides-" + getResources().getString(this.planetConstants.planets[i2].name), false));
            }
            Calendar nextDate4 = Planets.getAphelionDate(currentDate, PlanetEnum.values()[i2]);
            if (nextDate4.getTimeInMillis() > currentDate.getTimeInMillis() && nextDate4.getTimeInMillis() < endDate.getTimeInMillis()) {
                arrayList.add(new UpcomingEventResult((Calendar) nextDate4.clone(),
                        getResources().getString(R.string.is_at_aphelion).replace("{0}", getResources().getString(this.planetConstants.planets[i2].name)),
                        "Ephemerides-" + getResources().getString(this.planetConstants.planets[i2].name), false));
            }
        }

        // Equinoxes
        Calendar date = Equinoxes.getEquinox(currentDate.get(1), EquinoxType.MarchEquinox);
        if (date.getTimeInMillis() > currentDate.getTimeInMillis() && date.getTimeInMillis() < endDate.getTimeInMillis()) {
            arrayList.add(new UpcomingEventResult(date, getResources().getString(R.string.march_equinox), "Equinox", false));
        }
        Calendar date2 = Equinoxes.getEquinox(currentDate.get(1), EquinoxType.JuneSolstice);
        if (date2.getTimeInMillis() > currentDate.getTimeInMillis() && date2.getTimeInMillis() < endDate.getTimeInMillis()) {
            arrayList.add(new UpcomingEventResult(date2, getResources().getString(R.string.june_solstice), "Equinox", false));
        }
        Calendar date3 = Equinoxes.getEquinox(currentDate.get(1), EquinoxType.SeptemberEquinox);
        if (date3.getTimeInMillis() > currentDate.getTimeInMillis() && date3.getTimeInMillis() < endDate.getTimeInMillis()) {
            arrayList.add(new UpcomingEventResult(date3, getResources().getString(R.string.september_equinox), "Equinox", false));
        }
        Calendar date4 = Equinoxes.getEquinox(currentDate.get(1), EquinoxType.DecemberSolstice);
        if (date4.getTimeInMillis() > currentDate.getTimeInMillis() && date4.getTimeInMillis() < endDate.getTimeInMillis()) {
            arrayList.add(new UpcomingEventResult(date4, getResources().getString(R.string.december_solstice), "Equinox", false));
        }

        // Eclipses
        List<EclipseData> eclipses = Eclipses.getLunarEclipses(requireActivity(), currentDate.get(1));
        for (int i3 = 0; i3 < eclipses.size(); i3++) {
            if (eclipses.get(i3).maximumEclipse.getTimeInMillis() > currentDate.getTimeInMillis() && eclipses.get(i3).maximumEclipse.getTimeInMillis() < endDate.getTimeInMillis()) {
                arrayList.add(new UpcomingEventResult(eclipses.get(i3).maximumEclipse, getResources().getString(R.string.lunar_eclipse), "Eclipse", false));
            }
        }
        List<EclipseData> eclipses2 = Eclipses.getLunarEclipses(requireActivity(), currentDate.get(1) + 1);
        for (int i4 = 0; i4 < eclipses2.size(); i4++) {
            if (eclipses2.get(i4).maximumEclipse.getTimeInMillis() > currentDate.getTimeInMillis() && eclipses2.get(i4).maximumEclipse.getTimeInMillis() < endDate.getTimeInMillis()) {
                arrayList.add(new UpcomingEventResult(eclipses2.get(i4).maximumEclipse, getResources().getString(R.string.lunar_eclipse), "Eclipse", false));
            }
        }
        List<EclipseData> eclipses3 = Eclipses.getSolarEclipses(requireActivity(), currentDate.get(1));
        for (int i5 = 0; i5 < eclipses3.size(); i5++) {
            if (eclipses3.get(i5).maximumEclipse.getTimeInMillis() > currentDate.getTimeInMillis() && eclipses3.get(i5).maximumEclipse.getTimeInMillis() < endDate.getTimeInMillis()) {
                arrayList.add(new UpcomingEventResult(eclipses3.get(i5).maximumEclipse, getResources().getString(R.string.solar_eclipse), "Eclipse", false));
            }
        }
        List<EclipseData> eclipses4 = Eclipses.getSolarEclipses(requireActivity(), currentDate.get(1) + 1);
        for (int i6 = 0; i6 < eclipses4.size(); i6++) {
            if (eclipses4.get(i6).maximumEclipse.getTimeInMillis() > currentDate.getTimeInMillis() && eclipses4.get(i6).maximumEclipse.getTimeInMillis() < endDate.getTimeInMillis()) {
                arrayList.add(new UpcomingEventResult(eclipses4.get(i6).maximumEclipse, getResources().getString(R.string.solar_eclipse), "Eclipse", false));
            }
        }

        // Lunar phases
        Calendar phaseDate = Moon.getNextNewMoon(currentDate);
        if (phaseDate.getTimeInMillis() > currentDate.getTimeInMillis() && phaseDate.getTimeInMillis() < endDate.getTimeInMillis()) {
            arrayList.add(new UpcomingEventResult((Calendar) phaseDate.clone(), getResources().getString(R.string.newm), "Ephemerides-" + getResources().getString(R.string.moon), false));
        }
        Calendar phaseDate2 = Moon.getNextFirstQuarter(currentDate);
        if (phaseDate2.getTimeInMillis() > currentDate.getTimeInMillis() && phaseDate2.getTimeInMillis() < endDate.getTimeInMillis()) {
            arrayList.add(new UpcomingEventResult((Calendar) phaseDate2.clone(), getResources().getString(R.string.first_quarter), "Ephemerides-" + getResources().getString(R.string.moon), false));
        }
        Calendar phaseDate3 = Moon.getNextFullMoon(currentDate);
        if (phaseDate3.getTimeInMillis() > currentDate.getTimeInMillis() && phaseDate3.getTimeInMillis() < endDate.getTimeInMillis()) {
            arrayList.add(new UpcomingEventResult((Calendar) phaseDate3.clone(), getResources().getString(R.string.full), "Ephemerides-" + getResources().getString(R.string.moon), false));
        }
        Calendar phaseDate4 = Moon.getNextLastQuarter(currentDate);
        if (phaseDate4.getTimeInMillis() > currentDate.getTimeInMillis() && phaseDate4.getTimeInMillis() < endDate.getTimeInMillis()) {
            arrayList.add(new UpcomingEventResult((Calendar) phaseDate4.clone(), getResources().getString(R.string.last_quarter), "Ephemerides-" + getResources().getString(R.string.moon), false));
        }

        // Meteor showers
        InputStream inputStream = getResources().openRawResource(R.raw.meteorshowers_en);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        Calendar cal = DateTime.getDatePart(DateTime.getUTCTime(new GregorianCalendar()));
        do {
            try {
                line = bufferedReader.readLine();
                String[] lineArr = line.split(",");
                String showerName = lineArr[0];
                int month = Integer.parseInt(lineArr[5]);
                int day = Integer.parseInt(lineArr[6]);
                if (currentDate.get(2) > month || (currentDate.get(2) == month && currentDate.get(5) > day)) {
                    cal.set(1, currentDate.get(1) + 1);
                } else {
                    cal.set(1, currentDate.get(1));
                }
                cal.set(2, month);
                cal.set(5, day);
                if (cal.getTimeInMillis() >= currentDate.getTimeInMillis() && cal.getTimeInMillis() < endDate.getTimeInMillis()) {
                    arrayList.add(new UpcomingEventResult((Calendar) cal.clone(), getResources().getString(R.string.meteor_shower_is_nearing_peak).replace("{0}", showerName), "Meteor Shower", true));
                }
            } catch (Exception ignored) {}
        } while (line != null);
        try {
            inputStream.close();
        } catch (IOException ignored) {}

        // Comets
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
        Uri uri = Uri.parse(CometsContentProvider.ALL_URI + "");
        Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, "name");
        if(cursor == null){
        }else{
        }

        if (cursor != null && cursor.moveToFirst()) {
            do {
                final double DOUBLE_NULL = -99999.0d;
                CometSearchResult comet = new CometSearchResult(String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ID))),
                        cursor.getString(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_NAME)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIHELIONJD)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIHELIONJD)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIHELIONDISTANCE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIHELIONDISTANCE)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIHELIONLONGITUDE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIHELIONLONGITUDE)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ASCENDINGNODE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ASCENDINGNODE)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_INCLINATION)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_INCLINATION)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIOD)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERIOD)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ABSOLUTEMAGNITUDE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ABSOLUTEMAGNITUDE)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_SLOPEPARAMETER)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_SLOPEPARAMETER)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ECCENTRICITY)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ECCENTRICITY)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERTURBEDEPOCHJD)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_PERTURBEDEPOCHJD)),
                        cursor.getString(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_COMETTYPE)));
                new GregorianCalendar();
                if (!comet.getType().equals("Periodic") || comet.getPeriod() == DOUBLE_NULL) {
                    perihelionDate = comet.getPerihelionUTCDate();
                } else {
                    double peridateJD = comet.getPerihelionJD();
                    double curDateJD = DateTime.getJulianDay(currentDate);
                    while (peridateJD < curDateJD) {
                        peridateJD += comet.getPeriod() * 365.2422d;
                    }
                    perihelionDate = DateTime.getDateFromJD(peridateJD);
                }
                String name = comet.getName();
                if (perihelionDate.getTimeInMillis() >= currentDate.getTimeInMillis() && perihelionDate.getTimeInMillis() < endDate.getTimeInMillis()) {
                    arrayList.add(new UpcomingEventResult((Calendar) perihelionDate.clone(), getResources().getString(R.string.comet_at_perihelion).replace("{0}", name), "Comet-" + name, true));
                }
            } while (cursor.moveToNext());
            cursor.close();
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new UpcomingEventResult(Calendar.getInstance(), getResources().getString(R.string.no_upcoming_events), "None", false));
        }

        // Sorting
        arrayList.sort(new ListComparator());

        // Result on RecycleView
        binding.rv.setLayoutManager(new LinearLayoutManager(getContext()));
        UpcomingAdapter adapter = new UpcomingAdapter(requireActivity(), arrayList);
        binding.rv.setAdapter(adapter);

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    private static class ListComparator implements Comparator<UpcomingEventResult> {
        private ListComparator() {
        }

        public int compare(UpcomingEventResult event1, UpcomingEventResult event2) {
            Calendar date1 = event1.date;
            Calendar date2 = event2.date;
            if (date1.getTimeInMillis() > date2.getTimeInMillis()) {
                return 1;
            }
            if (date1.getTimeInMillis() == date2.getTimeInMillis()) {
                return 0;
            }
            return -1;
        }
    }

}