package com.crystalshard.nightskytoolkit.ui.stars;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentBrightestStarsBinding;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.HMS;
import com.crystalshard.utils.Utility;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class BrightestStarsFragment extends Fragment {

    private FragmentBrightestStarsBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentBrightestStarsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.title.setText(getString(R.string.submenu_brightest_stars));

        int file = Utility.GetLanguage(requireContext()).equals("en") ? R.raw.brightstars_en : R.raw.brightstars_br;
        List<BrightStarsAdapter.BrightStarModel> items = new ArrayList<>();

        try (InputStream inputStream = getResources().openRawResource(file);
             BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream))) {

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                // O -1 garante que colunas vazias no final não sejam ignoradas
                String[] lineArr = line.split(",", -1);

                if (lineArr.length < 12) continue;

                String catalogName = lineArr[4].trim();
                if (catalogName.isEmpty()) catalogName = lineArr[3].trim();

                String commonName = lineArr[5].trim();

                HMS ra = new HMS(Double.parseDouble(lineArr[6]));
                DMS dec = new DMS(Double.parseDouble(lineArr[7]));

                double distanceLy = Double.parseDouble(lineArr[8]) * 3.262d; // Parsecs para Anos-Luz
                double magApp = Double.parseDouble(lineArr[9]);
                double magAbs = Double.parseDouble(lineArr[10]);
                String spectrum = lineArr[11].trim();

                String formattedRa = ra.getString(2);
                String formattedDec = dec.getString(2);

                String distStr = Utility.decimalShortFormat.format(distanceLy) + " AL";

                items.add(new BrightStarsAdapter.BrightStarModel(
                        commonName, catalogName,
                        Utility.decimalShortFormat.format(magApp),
                        Utility.decimalShortFormat.format(magAbs),
                        distStr, formattedRa, formattedDec, spectrum
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        binding.rv.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rv.setAdapter(new BrightStarsAdapter(items));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}