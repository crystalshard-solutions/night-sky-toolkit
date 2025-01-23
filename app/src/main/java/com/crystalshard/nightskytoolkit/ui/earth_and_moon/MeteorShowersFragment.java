package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import static android.content.Context.MODE_PRIVATE;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.TableArrayItem;
import com.crystalshard.nightskytoolkit.databinding.FragmentMeteorShowersBinding;
import com.crystalshard.tables.Moon;
import com.crystalshard.units.Length;
import com.crystalshard.utils.Utility;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

public class MeteorShowersFragment extends Fragment {

    public MeteorShowersFragment() {}
    private FragmentMeteorShowersBinding binding;
    boolean useMetric;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentMeteorShowersBinding.inflate(inflater, container, false);

        useMetric = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_metric", true);


        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        int file;
        String line = null;
        String velocity;
        List<TableArrayItem> items = new ArrayList<>();
        // items.add(new TableArrayItem(new String[]{getResources().getString(R.string.shower_name), getResources().getString(R.string.start_date), getResources().getString(R.string.peak), getResources().getString(R.string.end_date), getResources().getString(R.string.ra), getResources().getString(R.string.decl), getResources().getString(R.string.zenith_hourly), getResources().getString(R.string.velocity), getResources().getString(R.string.moon_phase)}, true));
        // items.add(new TableArrayItem(new String[]{"", "", "", "", "", "", getResources().getString(R.string.rate), "(km/s)", ""}, true));
        if (Utility.GetLanguage(requireContext()).equals("en")) {
            file = R.raw.meteorshowers_en;
        } else {
            file = R.raw.meteorshowers_br;
        }
        InputStream inputStream = getResources().openRawResource(file);
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        Calendar currentDate = new GregorianCalendar();
        Calendar cal = new GregorianCalendar();
        cal.set(11, 0);
        cal.set(12, 0);
        cal.set(13, 0);
        cal.set(14, 0);
        do {
            try {
                line = bufferedReader.readLine();
                String[] lineArr = line.split(",");
                String showerName = lineArr[0];
                String startDate = lineArr[2];
                String endDate = lineArr[3];
                String peak = lineArr[4];
                int month = Integer.parseInt(lineArr[5]);
                int day = Integer.parseInt(lineArr[6]);
                double ra = Integer.parseInt(lineArr[7]) / 15.0d;
                int declination = Integer.parseInt(lineArr[8]);
                if (useMetric) {
                    velocity = lineArr[9] + " km/s";
                } else {
                    velocity = Utility.decimalShortFormat.format(Length.KMToMiles(Double.parseDouble(lineArr[9]))) + " mi/s";
                }
                String zhr = lineArr[10];
                if (currentDate.get(2) > month || (currentDate.get(2) == month && currentDate.get(5) > day)) {
                    cal.set(1, currentDate.get(1) + 1);
                } else {
                    cal.set(1, currentDate.get(1));
                }
                cal.set(2, month);
                cal.set(5, day);
                double moonPhase = Moon.getMoonPhase(cal);
                items.add(new TableArrayItem(new String[]{showerName, startDate, peak, endDate, Utility.decimalShortFormat.format(ra) + "h", declination + "°", zhr, velocity, (int) Math.round(100.0d * moonPhase) + "%"}, false));
            } catch (Exception ignored) {}
        } while (line != null);
        try {
            inputStream.close();
        } catch (IOException ignored) {}

        // Result on RecycleView
        binding.rv.setLayoutManager(new LinearLayoutManager(getContext()));
        ShowersAdapter adapter = new ShowersAdapter(items);
        binding.rv.setAdapter(adapter);

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}