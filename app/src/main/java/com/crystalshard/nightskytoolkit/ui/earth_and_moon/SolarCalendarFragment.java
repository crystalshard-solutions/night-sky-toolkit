package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import static android.content.Context.MODE_PRIVATE;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.SolarListData;
import com.crystalshard.nightskytoolkit.database.ZonesTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentSolarCalendarBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.SunriseSunset;
import com.crystalshard.utils.Utility;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

public class SolarCalendarFragment extends Fragment {

    public SolarCalendarFragment() {}
    private FragmentSolarCalendarBinding binding;
    Calendar utcDate, curDay;
    Double timezone;
    Double latitude, longitude;
    private static final String[] zones = ZonesTable.ZONES;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSolarCalendarBinding.inflate(inflater, container, false);
        GregorianCalendar currentTime = new GregorianCalendar();
        utcDate = DateTime.getUTCTime(currentTime);
        curDay = (Calendar) utcDate.clone();

        String timezoneIdfull = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getString("timezone", zones[28]); // 28 means UTC
        int index = timezoneIdfull.indexOf(',');
        String timezoneId = timezoneIdfull.substring(0, index);
        timezone = DateTime.getTimezone(timezoneId, curDay.getTime());
        latitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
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

        String[] monthNames = {getString(R.string.january), getString(R.string.february), getString(R.string.march), getString(R.string.april), getString(R.string.may), getString(R.string.june), getString(R.string.july), getString(R.string.august), getString(R.string.september), getString(R.string.october), getString(R.string.november), getString(R.string.december)};
        ArrayAdapter<String> yearAdapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, monthNames);
        yearAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.month.setAdapter(yearAdapter);
        binding.month.setSelection(utcDate.get(Calendar.MONTH));

        binding.month.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                curDay.set(2, binding.month.getSelectedItemPosition());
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
        Calendar currentDate = DateTime.getCurrentTimefromUTC(utcDate);
        binding.location.setText("Latitude: " + lat + ", Longitude: " + lon + "\n" + Utility.dateTimeFormatZoned.format(currentDate.getTime()));

    }


    public void updateDisplay(){
        curDay.set(5, 1);
        int month = curDay.get(2);

        final List<SolarListData> solarDataList = new ArrayList<>();
        for (int i = 0; i < 32; i++) {
            SolarListData solarData = new SolarListData();
            solarData.sunRise = SunriseSunset.getSunrise(curDay, timezone, longitude, latitude);
            solarData.sunSet = SunriseSunset.getSunset(curDay, timezone, longitude, latitude);
            solarData.astroTwilightEnds = SunriseSunset.getAstronomicalTwilightEnd(curDay, timezone, longitude, latitude);
            solarData.nauticalTwilightEnds = SunriseSunset.getNauticalTwilightEnd(curDay, timezone, longitude, latitude);
            solarData.civilTwilightEnds = SunriseSunset.getCivilTwilightEnd(curDay, timezone, longitude, latitude);
            solarData.astroTwilightStarts = SunriseSunset.getAstronomicalTwilightStart(curDay, timezone, longitude, latitude);
            solarData.nauticalTwilightStarts = SunriseSunset.getNauticalTwilightStart(curDay, timezone, longitude, latitude);
            solarData.civilTwilightStarts = SunriseSunset.getCivilTwilightStart(curDay, timezone, longitude, latitude);
            solarDataList.add(solarData);
            curDay.add(6, 1);
            if (curDay.get(2) != month) {

                break;
            }
        }

        // Result on RecycleView
        binding.rv.setLayoutManager(new LinearLayoutManager(getContext()));
        SolarCalendarAdapter adapter = new SolarCalendarAdapter(requireContext(), solarDataList);
        binding.rv.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}