package com.crystalshard.nightskytoolkit.ui.stars;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.TableItem;
import com.crystalshard.nightskytoolkit.databinding.FragmentConstellationsBinding;
import com.crystalshard.tables.ConstellationConstants;
import com.crystalshard.tables.Coordinate;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.EquatorialCoordinate;
import com.crystalshard.tables.General;
import com.crystalshard.tables.HMS;
import com.crystalshard.tables.HorizonCoordinate;
import com.crystalshard.utils.Utility;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

public class ConstellationsFragment extends Fragment {

    private FragmentConstellationsBinding binding;
    private ConstellationConstants constellationConstants = new ConstellationConstants();

    // Dados de Localização
    private double latitude;
    private double longitude;
    private double prefTimezone;

    // Controle de Atualização em Tempo Real
    private final Handler updateHandler = new Handler(Looper.getMainLooper());
    private int currentSelectedIndex = 0;

    // Array mapeado dos drawables (Substituindo o antigo)
    private final int[] constellationImages = new int[]{
            R.drawable.const_andromeda, R.drawable.const_antlia, R.drawable.const_apus,
            R.drawable.const_aquarius, R.drawable.const_aquila, R.drawable.const_ara,
            R.drawable.const_aries, R.drawable.const_auriga, R.drawable.const_bootes,
            R.drawable.const_caelum, R.drawable.const_camelopardalis, R.drawable.const_cancer,
            R.drawable.const_canesvenatici, R.drawable.const_canismajor, R.drawable.const_canisminor,
            R.drawable.const_capricornus, R.drawable.const_carina, R.drawable.const_cassiopeia,
            R.drawable.const_centaurus, R.drawable.const_cepheus, R.drawable.const_cetus,
            R.drawable.const_chamaeleon, R.drawable.const_circinus, R.drawable.const_columba,
            R.drawable.const_comaberenices, R.drawable.const_coronaaustralis, R.drawable.const_coronaborealis,
            R.drawable.const_corvus, R.drawable.const_crater, R.drawable.const_crux,
            R.drawable.const_cygnus, R.drawable.const_delphinus, R.drawable.const_dorado,
            R.drawable.const_draco, R.drawable.const_equuleus, R.drawable.const_eridanus,
            R.drawable.const_fornax, R.drawable.const_gemini, R.drawable.const_grus,
            R.drawable.const_hercules, R.drawable.const_horologium, R.drawable.const_hydra,
            R.drawable.const_hydrus, R.drawable.const_indus, R.drawable.const_lacerta,
            R.drawable.const_leo, R.drawable.const_leominor, R.drawable.const_lepus,
            R.drawable.const_libra, R.drawable.const_lupus, R.drawable.const_lynx,
            R.drawable.const_lyra, R.drawable.const_mensa, R.drawable.const_microscopium,
            R.drawable.const_monoceros, R.drawable.const_musca, R.drawable.const_norma,
            R.drawable.const_octans, R.drawable.const_ophiuchus, R.drawable.const_orion,
            R.drawable.const_pavo, R.drawable.const_pegasus, R.drawable.const_perseus,
            R.drawable.const_phoenix, R.drawable.const_pictor, R.drawable.const_pisces,
            R.drawable.const_piscisaustrinus, R.drawable.const_puppis, R.drawable.const_pyxis,
            R.drawable.const_reticulum, R.drawable.const_sagitta, R.drawable.const_sagittarius,
            R.drawable.const_scorpius, R.drawable.const_sculptor, R.drawable.const_scutum,
            R.drawable.const_serpens, R.drawable.const_sextans, R.drawable.const_taurus,
            R.drawable.const_telescopium, R.drawable.const_triangulum, R.drawable.const_triangulumaustrale,
            R.drawable.const_tucana, R.drawable.const_ursamajor, R.drawable.const_ursaminor,
            R.drawable.const_vela, R.drawable.const_virgo, R.drawable.const_volans,
            R.drawable.const_vulpecula
    };

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentConstellationsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Setup de Localização
        SharedPreferences prefs = requireActivity().getSharedPreferences("user_info", Context.MODE_PRIVATE);
        latitude = (double) prefs.getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) prefs.getFloat("prefLastKnownLongitude", 0.0F);

        String timezoneIdfull = prefs.getString("timezone", "UTC,0");
        try { prefTimezone = Double.parseDouble(timezoneIdfull.split(",")[1]); } catch (Exception ignored) {}

        // 2. Setup do Spinner
        setupSpinner();

        // 3. Configura o RecyclerView das Efemérides
        binding.rv.setLayoutManager(new LinearLayoutManager(requireContext()));
    }

    private void setupSpinner() {
        String[] constNames = new String[constellationConstants.constellations.length];
        for (int i = 0; i < constellationConstants.constellations.length; i++) {
            constNames[i] = getString(constellationConstants.constellations[i].name);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, constNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.objectSpinner.setAdapter(adapter);

        binding.objectSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                currentSelectedIndex = position;
                updateStaticDisplay(position);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    /**
     * Atualiza os dados que não mudam a cada segundo (Imagem, Ficha Técnica, Efemérides)
     */
    private void updateStaticDisplay(int pos) {
        // 1. Atualiza a Imagem
        binding.imgConstellation.setImageResource(constellationImages[pos]);

        // 2. Ficha Técnica
        binding.abreviation.setText(getString(constellationConstants.constellations[pos].abbreviation));
        binding.genetive.setText(getString(constellationConstants.constellations[pos].genitive));
        binding.meaning.setText(getString(constellationConstants.constellations[pos].meaning));
        binding.area.setText(Utility.decimalShortFormat.format(constellationConstants.constellations[pos].area) + " sq. deg.");
        binding.brightestStar.setText(getString(constellationConstants.constellations[pos].brightestStar));

        // 3. Efemérides (Nascer, Trânsito, Pôr)
        Calendar utcTime = DateTime.getUTCTime(new GregorianCalendar());
        Calendar eventDate = DateTime.getDatePart(utcTime);

        EquatorialCoordinate equCoord = new EquatorialCoordinate();
        equCoord.rightAscension = constellationConstants.constellations[pos].rightAscension;
        equCoord.declination = constellationConstants.constellations[pos].declination;

        // Horários Brutos
        String riseStr = General.calcRising(eventDate, prefTimezone, longitude, latitude, equCoord, equCoord, equCoord, -0.5667d);
        String transitStr = General.calcTransit(eventDate, prefTimezone, longitude, latitude, equCoord, equCoord, equCoord);
        String setStr = General.calcSetting(eventDate, prefTimezone, longitude, latitude, equCoord, equCoord, equCoord, -0.5667d);

        // Enriquecimento: Posição exata no momento do evento (Azimute e Altitude)
        Calendar riseTime = DateTime.getUTCTimeFromString(eventDate, riseStr, prefTimezone);
        if (riseTime != null) {
            HorizonCoordinate riseCoordinates = Coordinate.convertEquToHor(riseTime, longitude, latitude, equCoord);
            riseStr += "\nAz: " + Utility.decimalShortFormat.format(riseCoordinates.azimuth) + "°";
        }

        Calendar transitTime = DateTime.getUTCTimeFromString(eventDate, transitStr, prefTimezone);
        if (transitTime != null) {
            HorizonCoordinate transitCoordinates = Coordinate.convertEquToHor(transitTime, longitude, latitude, equCoord);
            transitStr += "\nAlt: " + Utility.decimalShortFormat.format(transitCoordinates.altitude) + "°";
        }

        Calendar setTime = DateTime.getUTCTimeFromString(eventDate, setStr, prefTimezone);
        if (setTime != null) {
            HorizonCoordinate setCoordinates = Coordinate.convertEquToHor(setTime, longitude, latitude, equCoord);
            setStr += "\nAz: " + Utility.decimalShortFormat.format(setCoordinates.azimuth) + "°";
        }

        // 4. Monta a lista e envia para o RecyclerView
        List<TableItem> ephemeridesList = new ArrayList<>();
        ephemeridesList.add(new TableItem(getString(R.string.rise), riseStr, false));
        ephemeridesList.add(new TableItem(getString(R.string.transit), transitStr, false));
        ephemeridesList.add(new TableItem(getString(R.string.set), setStr, false));

        binding.rv.setAdapter(new com.crystalshard.nightskytoolkit.ui.solar_system.EphemeridesAdapter(ephemeridesList));
    }

    /**
     * O Runnable que roda a cada 1 segundo atualizando o Relógio, Alt e Azi.
     */
    private final Runnable updateTimer = new Runnable() {
        @Override
        public void run() {
            if (binding == null) return; // Proteção de ciclo de vida

            Calendar currentTime = new GregorianCalendar();
            Calendar utcTime = DateTime.getUTCTime(currentTime);

            // 1. Posição Equatorial da Constelação Selecionada
            EquatorialCoordinate equPos = new EquatorialCoordinate();
            equPos.rightAscension = constellationConstants.constellations[currentSelectedIndex].rightAscension;
            equPos.declination = constellationConstants.constellations[currentSelectedIndex].declination;

            // 2. Converte para Horizontal (Alt/Azi em tempo real)
            HorizonCoordinate horPos = Coordinate.convertEquToHor(utcTime, longitude, latitude, equPos);

            // 3. Atualiza os cards de telemetria
            binding.currentAlt.setText(horPos.getAltitudeDMS().getString(2));
            binding.currentAzi.setText(horPos.getAzimuthDMS().getString(2));

            // 4. Atualiza o Footer
            String footerText = String.format("Lat: %.2f | Lon: %.2f\n%s",
                    latitude, longitude, Utility.dateTimeFormat.format(currentTime.getTime()));
            binding.location.setText(footerText);

            // Agenda a próxima execução
            updateHandler.postDelayed(this, 1000L);
        }
    };

    @Override
    public void onResume() {
        super.onResume();
        updateHandler.post(updateTimer); // Inicia o relógio
    }

    @Override
    public void onPause() {
        super.onPause();
        updateHandler.removeCallbacks(updateTimer); // Para o relógio para economizar bateria
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        updateHandler.removeCallbacks(updateTimer); // Previne memory leaks
        binding = null;
    }
}