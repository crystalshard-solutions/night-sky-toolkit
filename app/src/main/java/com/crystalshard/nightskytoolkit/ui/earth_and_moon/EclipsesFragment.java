package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import static android.content.Context.MODE_PRIVATE;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentEclipsesBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.EclipseData;
import com.crystalshard.tables.Eclipses;
import com.crystalshard.utils.Utility;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;


public class EclipsesFragment extends Fragment {

    public EclipsesFragment() {}
    private FragmentEclipsesBinding binding;
    Calendar utcDate, curDay;
    Double latitude, longitude;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentEclipsesBinding.inflate(inflater, container, false);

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

        List<EclipseData> solarEclipses = Eclipses.getSolarEclipses(requireActivity(), curDay.get(1));
        List<EclipseData> lunarEclipses = Eclipses.getLunarEclipses(requireActivity(), curDay.get(1));

        // Result on RecycleView
        binding.rvSolar.setLayoutManager(new LinearLayoutManager(getContext()));
        EclipsesAdapter adapter = new EclipsesAdapter(requireContext(), solarEclipses, true);
        binding.rvSolar.setAdapter(adapter);
        binding.rvLunar.setLayoutManager(new LinearLayoutManager(getContext()));
        EclipsesAdapter adapter2 = new EclipsesAdapter(requireContext(), lunarEclipses, false);
        binding.rvLunar.setAdapter(adapter2);
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}