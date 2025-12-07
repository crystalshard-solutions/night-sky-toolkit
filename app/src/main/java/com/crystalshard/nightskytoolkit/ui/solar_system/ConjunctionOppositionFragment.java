package com.crystalshard.nightskytoolkit.ui.solar_system;
import static android.content.Context.MODE_PRIVATE;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentConjunctionOppositionBinding;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.Elongation;
import com.crystalshard.tables.PlanetEnum;
import com.crystalshard.tables.Planets;
import com.crystalshard.utils.Utility;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

public class ConjunctionOppositionFragment extends Fragment {

    public ConjunctionOppositionFragment() {}
    private FragmentConjunctionOppositionBinding binding;
    Calendar utcDate, curDay;
    Double latitude, longitude;
    DateFormat timeFormat = new SimpleDateFormat("dd MMM, HH:mm:ss");

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentConjunctionOppositionBinding.inflate(inflater, container, false);

        GregorianCalendar currentTime = new GregorianCalendar();
        utcDate = DateTime.getUTCTime(currentTime);
        curDay = (Calendar) utcDate.clone();
        latitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        List<String> years = new ArrayList<>();
        for(int i = 1800; i < 2100; i++){
            years.add(String.valueOf(i));
        }
        ArrayAdapter<String> sadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, years);
        sadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.year.setAdapter(sadapter);
        binding.year.setSelection(utcDate.get(Calendar.YEAR) - 1800);

        binding.year.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                curDay.set(1, Integer.parseInt(binding.year.getSelectedItem().toString()));
                updateDisplay();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        // Info field
        int latint = (int) (latitude * 1000);
        float lat = (float) latint / 1000;
        int lonint = (int) (longitude * 1000);
        float lon = (float) lonint / 1000;
        GregorianCalendar currentTime = new GregorianCalendar();
        binding.location.setText("Latitude: " + lat + ", Longitude: " + lon + "\n" + Utility.dateTimeFormatZoned.format(currentTime.getTime()));


    }

    public void updateDisplay(){

        // Mercury
        PlanetEnum planet = PlanetEnum.Mercury;
        // Inferior Conjunction
        List<Calendar> inferiorConjunctions = Planets.getOppositionDates(curDay.get(Calendar.YEAR), planet);
        if (!inferiorConjunctions.isEmpty()) {
            binding.infConjMercury.setText(dateListToString(inferiorConjunctions, "\r\n", timeFormat));
        } else {
            binding.infConjMercury.setText(getResources().getString(R.string.none));
        }
        // Superior Conjunction
        List<Calendar> superiorConjunctions = Planets.getConjunctionDates(curDay.get(Calendar.YEAR), planet);
        if (!superiorConjunctions.isEmpty()) {
            binding.supConjMercury.setText(dateListToString(superiorConjunctions, "\r\n", timeFormat));
        } else {
            binding.supConjMercury.setText(getResources().getString(R.string.none));
        }
        //Elongations
        List<Elongation> geeElongations = Planets.getGreatestEasternElongation(curDay.get(Calendar.YEAR), planet);
        if (!geeElongations.isEmpty()) {
            binding.geeMercury.setText(elongationListToString(geeElongations, "\r\n", timeFormat));
        } else {
            binding.geeMercury.setText(getResources().getString(R.string.none));
        }
        List<Elongation> gweElongations = Planets.getGreatestWesternElongation(curDay.get(Calendar.YEAR), planet);
        if (!gweElongations.isEmpty()) {
            binding.gweMercury.setText(elongationListToString(gweElongations, "\r\n", timeFormat));
        } else {
            binding.gweMercury.setText(getResources().getString(R.string.none));
        }

        // Venus
        planet = PlanetEnum.Venus;
        // Inferior Conjunction
        inferiorConjunctions = Planets.getOppositionDates(curDay.get(Calendar.YEAR), planet);
        if (!inferiorConjunctions.isEmpty()) {
            binding.infConjVenus.setText(dateListToString(inferiorConjunctions, "\r\n", timeFormat));
        } else {
            binding.infConjVenus.setText(getResources().getString(R.string.none));
        }
        // Superior Conjunction
        superiorConjunctions = Planets.getConjunctionDates(curDay.get(Calendar.YEAR), planet);
        if (!superiorConjunctions.isEmpty()) {
            binding.supConjVenus.setText(dateListToString(superiorConjunctions, "\r\n", timeFormat));
        } else {
            binding.supConjVenus.setText(getResources().getString(R.string.none));
        }
        //Elongations
        geeElongations = Planets.getGreatestEasternElongation(curDay.get(Calendar.YEAR), planet);
        if (!geeElongations.isEmpty()) {
            binding.geeVenus.setText(elongationListToString(geeElongations, "\r\n", timeFormat));
        } else {
            binding.geeVenus.setText(getResources().getString(R.string.none));
        }
        gweElongations = Planets.getGreatestWesternElongation(curDay.get(Calendar.YEAR), planet);
        if (!gweElongations.isEmpty()) {
            binding.gweVenus.setText(elongationListToString(gweElongations, "\r\n", timeFormat));
        } else {
            binding.gweVenus.setText(getResources().getString(R.string.none));
        }

        // Mars
        planet = PlanetEnum.Mars;
        // Conjunctions
        List<Calendar> conjunctions = Planets.getConjunctionDates(curDay.get(Calendar.YEAR), planet);
        if (!conjunctions.isEmpty()) {
            binding.conjMars.setText(dateListToString(conjunctions, "\r\n", timeFormat));
        } else {
            binding.conjMars.setText(getResources().getString(R.string.none));
        }
        // Oppositions
        List<Calendar> oppositions = Planets.getOppositionDates(curDay.get(Calendar.YEAR), planet);
        if (!oppositions.isEmpty()) {
            binding.oppMars.setText(dateListToString(oppositions, "\r\n", timeFormat));
        } else {
            binding.oppMars.setText(getResources().getString(R.string.none));
        }

        // Jupiter
        planet = PlanetEnum.Jupiter;
        // Conjunctions
        conjunctions = Planets.getConjunctionDates(curDay.get(Calendar.YEAR), planet);
        if (!conjunctions.isEmpty()) {
            binding.conjJupiter.setText(dateListToString(conjunctions, "\r\n", timeFormat));
        } else {
            binding.conjJupiter.setText(getResources().getString(R.string.none));
        }
        // Oppositions
        oppositions = Planets.getOppositionDates(curDay.get(Calendar.YEAR), planet);
        if (!oppositions.isEmpty()) {
            binding.oppJupiter.setText(dateListToString(oppositions, "\r\n", timeFormat));
        } else {
            binding.oppJupiter.setText(getResources().getString(R.string.none));
        }

        // Saturn
        planet = PlanetEnum.Saturn;
        // Conjunctions
        conjunctions = Planets.getConjunctionDates(curDay.get(Calendar.YEAR), planet);
        if (!conjunctions.isEmpty()) {
            binding.conjSaturn.setText(dateListToString(conjunctions, "\r\n", timeFormat));
        } else {
            binding.conjSaturn.setText(getResources().getString(R.string.none));
        }
        // Oppositions
        oppositions = Planets.getOppositionDates(curDay.get(Calendar.YEAR), planet);
        if (!oppositions.isEmpty()) {
            binding.oppSaturn.setText(dateListToString(oppositions, "\r\n", timeFormat));
        } else {
            binding.oppSaturn.setText(getResources().getString(R.string.none));
        }

        // Uranus
        planet = PlanetEnum.Uranus;
        // Conjunctions
        conjunctions = Planets.getConjunctionDates(curDay.get(Calendar.YEAR), planet);
        if (!conjunctions.isEmpty()) {
            binding.conjUranus.setText(dateListToString(conjunctions, "\r\n", timeFormat));
        } else {
            binding.conjUranus.setText(getResources().getString(R.string.none));
        }
        // Oppositions
        oppositions = Planets.getOppositionDates(curDay.get(Calendar.YEAR), planet);
        if (!oppositions.isEmpty()) {
            binding.oppUranus.setText(dateListToString(oppositions, "\r\n", timeFormat));
        } else {
            binding.oppUranus.setText(getResources().getString(R.string.none));
        }

        // Neptune
        planet = PlanetEnum.Neptune;
        // Conjunctions
        conjunctions = Planets.getConjunctionDates(curDay.get(Calendar.YEAR), planet);
        if (!conjunctions.isEmpty()) {
            binding.conjNeptune.setText(dateListToString(conjunctions, "\r\n", timeFormat));
        } else {
            binding.conjNeptune.setText(getResources().getString(R.string.none));
        }
        // Oppositions
        oppositions = Planets.getOppositionDates(curDay.get(Calendar.YEAR), planet);
        if (!oppositions.isEmpty()) {
            binding.oppNeptune.setText(dateListToString(oppositions, "\r\n", timeFormat));
        } else {
            binding.oppNeptune.setText(getResources().getString(R.string.none));
        }

    }

    public static String dateListToString(List<Calendar> list, String breaking, DateFormat dateFormat) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (Calendar item : list) {
            if (first) {
                first = false;
            } else {
                sb.append(breaking);
            }
            sb.append(dateFormat.format(item.getTime()));
        }
        return sb.toString();
    }

    public String elongationListToString(List<Elongation> list, String breaking, DateFormat dateFormat) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        boolean useDMS = requireContext().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_dms", true);
        for (Elongation item : list) {
            if (first) {
                first = false;
            } else {
                sb.append(breaking);
            }
            if(useDMS){
                sb.append(dateFormat.format(item.date.getTime()) + " (" + new DMS(item.elongation).getString(2) + ")");
            }else{
                sb.append(dateFormat.format(item.date.getTime()) + " (" + Utility.decimalLongFormat.format(item.elongation) + "°" + ")");

            }


        }
        return sb.toString();
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}