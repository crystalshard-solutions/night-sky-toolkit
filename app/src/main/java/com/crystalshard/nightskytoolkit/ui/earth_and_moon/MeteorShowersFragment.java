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
import com.crystalshard.nightskytoolkit.databinding.FragmentMeteorShowersBinding;
import com.crystalshard.tables.Moon;
import com.crystalshard.units.Length;
import com.crystalshard.utils.Utility;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

public class MeteorShowersFragment extends Fragment {

    private FragmentMeteorShowersBinding binding;
    private boolean useMetric;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentMeteorShowersBinding.inflate(inflater, container, false);
        useMetric = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_metric", true);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        int file = Utility.GetLanguage(requireContext()).equals("en") ? R.raw.meteorshowers_en : R.raw.meteorshowers_br;
        List<MeteorShowersAdapter.MeteorShowerModel> items = new ArrayList<>();

        Calendar currentDate = new GregorianCalendar();
        Calendar cal = new GregorianCalendar();
        cal.set(Calendar.HOUR_OF_DAY, 0); cal.set(Calendar.MINUTE, 0); cal.set(Calendar.SECOND, 0);

        try (InputStream inputStream = getResources().openRawResource(file);
             BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream))) {

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] lineArr = line.split(",");
                if (lineArr.length < 11) continue;

                String showerName = lineArr[0];
                String startDate = lineArr[2];
                String endDate = lineArr[3];
                String peak = lineArr[4];
                int month = Integer.parseInt(lineArr[5]) - 1;
                int day = Integer.parseInt(lineArr[6]);


                double ra = Double.parseDouble(lineArr[7]) / 15.0d;
                String declination = lineArr[8] + "°";

                String velocity = useMetric ? lineArr[9] + " km/s" :
                        Utility.decimalShortFormat.format(Length.KMToMiles(Double.parseDouble(lineArr[9]))) + " mi/s";
                String zhr = lineArr[10];

                // Lógica de Ano: Se o mês/dia já passou neste ano, o próximo pico é no ano que vem.
                if (currentDate.get(Calendar.MONTH) > month ||
                        (currentDate.get(Calendar.MONTH) == month && currentDate.get(Calendar.DAY_OF_MONTH) > day)) {
                    cal.set(Calendar.YEAR, currentDate.get(Calendar.YEAR) + 1);
                } else {
                    cal.set(Calendar.YEAR, currentDate.get(Calendar.YEAR));
                }

                cal.set(Calendar.MONTH, month);
                cal.set(Calendar.DAY_OF_MONTH, day);

                int moonPhase = (int) Math.round(100.0d * Moon.getMoonPhase(cal));
                String formattedRa = Utility.decimalShortFormat.format(ra) + "h";

                // O pulo do gato: cal.clone() garante que a data gravada não seja sobrescrita no próximo loop
                items.add(new MeteorShowersAdapter.MeteorShowerModel(
                        showerName, startDate, endDate, peak, formattedRa, declination, zhr, velocity, moonPhase, (Calendar) cal.clone()
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ORDENAÇÃO CRONOLÓGICA
        // Compara o peakCalendar de cada item. O evento com data mais próxima do presente sobe para o topo.
        items.sort((item1, item2) -> item1.peakCalendar.compareTo(item2.peakCalendar));

        binding.rv.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rv.setAdapter(new MeteorShowersAdapter(items));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}