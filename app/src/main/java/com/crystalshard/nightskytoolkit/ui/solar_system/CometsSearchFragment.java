package com.crystalshard.nightskytoolkit.ui.solar_system;

import android.app.ProgressDialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.CometsContentProvider;
import com.crystalshard.nightskytoolkit.contentprovider.SatellitesContentProvider;
import com.crystalshard.nightskytoolkit.data.CometSearchResult;
import com.crystalshard.nightskytoolkit.database.CometsTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentCometsSearchBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.utils.Utility;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Objects;

public class CometsSearchFragment extends Fragment {

    public CometsSearchFragment() {}
    private FragmentCometsSearchBinding binding;
    boolean haveSearched = false;
    String lastSearchString;
    private double DOUBLE_NULL = -99999.0d;

    // Constantes de Tempo
    private static final String PREFS_NAME = "comet_update_prefs";
    private static final String KEY_LAST_UPDATE = "last_update_timestamp";
    private static final long ONE_HOUR_MS = 3600000L; // 1 Hora (Cooldown do botão)
    private static final long ONE_MINUTE_MS = 60000L; // 1 Minuto (Cooldown do botão)
    private static final long ONE_MONTH_MS = 2592000000L; // 30 Dias (Auto-Update)

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCometsSearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Atualiza visualmente a data da última atualização
        updateLastUpdateDisplay();

        // 2. VERIFICAÇÃO AUTOMÁTICA DE 30 DIAS
        checkAndAutoUpdate();

        binding.searchBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(!binding.searchInput.getText().toString().isEmpty()){
                    if(!haveSearched){
                        binding.searchBtn.setText(requireContext().getResources().getString(R.string.reset_search));
                        binding.searchInput.setEnabled(false);
                        search();
                    } else {
                        binding.searchBtn.setText(requireContext().getResources().getString(R.string.search));
                        haveSearched = false;
                        binding.searchInput.setEnabled(true);
                        binding.searchInput.setText("");

                        updatedDisplay(null);
                    }
                }
            }
        });

        // 3. Lógica do Botão Update com Cooldown de 1 hora
        binding.updateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences prefs = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
                long lastUpdate = prefs.getLong(KEY_LAST_UPDATE, 0);
                long currentTime = System.currentTimeMillis();

                // Se passou menos de 1 hora desde a última atualização...
                if (currentTime - lastUpdate < ONE_HOUR_MS) {
                    long minutesLeft = (ONE_HOUR_MS - (currentTime - lastUpdate)) / 60000;
                    Toast.makeText(requireContext(),
                            "Aguarde " + minutesLeft + " min. Muitas atualizações seguidas podem causar banimento do IP.",
                            Toast.LENGTH_LONG).show();
                    return; // Bloqueia
                }

                // Se passou mais de 1h, permite atualizar
                if (Utility.isNetworkAvailable(requireContext())) {
                    updateData();
                } else {
                    Toast.makeText(requireContext(), getResources().getString(R.string.no_network_connection_available), Toast.LENGTH_LONG).show();
                }
            }
        });

        updatedDisplay(null);
    }

    /**
     * Verifica se os dados têm mais de 30 dias. Se sim, atualiza automaticamente.
     */
    private void checkAndAutoUpdate() {
        SharedPreferences prefs = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        long lastUpdate = prefs.getLong(KEY_LAST_UPDATE, 0);
        long currentTime = System.currentTimeMillis();

        // Se nunca atualizou (0) OU se passou mais de 30 dias
        if (lastUpdate == 0 || (currentTime - lastUpdate > ONE_MONTH_MS)) {
            if (Utility.isNetworkAvailable(requireContext())) {
                Toast.makeText(requireContext(), "Dados desatualizados (>30 dias). Atualizando automaticamente...", Toast.LENGTH_LONG).show();
                updateData();
            }
        }
    }

    private void updateLastUpdateDisplay() {
        if (getActivity() == null) return;

        SharedPreferences prefs = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        long lastUpdateMillis = prefs.getLong(KEY_LAST_UPDATE, 0);

        if (lastUpdateMillis == 0) {
            binding.updateDate.setText("Last Update: Never");
        } else {
            Date date = new Date(lastUpdateMillis);
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
            binding.updateDate.setText("Last Update: " + sdf.format(date));
        }
    }

    private void saveLastUpdate() {
        if (getActivity() == null) return;

        SharedPreferences prefs = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putLong(KEY_LAST_UPDATE, System.currentTimeMillis());
        editor.apply();
    }

    public void updatedDisplay(Uri uri){
        ArrayList<CometSearchResult> searchResults = new ArrayList<>();

        if(uri == null){
            uri = CometsContentProvider.ALL_URI;
        }

        String[] projection = {CometsTable.COLUMN_NAME, CometsTable.COLUMN_COMETTYPE, CometsTable.COLUMN_ID};
        String selection = null;
        String[] selectionArgs = null;

        try {
            Cursor cursor = requireActivity().getContentResolver().query(
                    uri, projection, selection, selectionArgs, CometsTable.COLUMN_NAME + " ASC"
            );

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    String name = cursor.getString(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_NAME));
                    String id = cursor.getString(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_ID));
                    String type = cursor.getString(cursor.getColumnIndexOrThrow(CometsTable.COLUMN_COMETTYPE));
                    searchResults.add(new CometSearchResult(name, type, id));
                } while (cursor.moveToNext());
                cursor.close();
            }
        } catch (Exception e) {
            Log.e("DisplayError", "Erro ao ler banco de dados: " + e.getMessage());
        }

        binding.rv.setLayoutManager(new LinearLayoutManager(getContext()));
        CometsSearchAdapter adapter = new CometsSearchAdapter(requireActivity(), searchResults);
        binding.rv.setAdapter(adapter);
    }

    public void search(){
        lastSearchString = String.valueOf(binding.searchInput.getText()).trim().toUpperCase();

        if (!lastSearchString.matches("^[-a-zA-Z0-9]*$")) {
            Toast.makeText(requireActivity(), requireContext().getResources().getString(R.string.search_is_invalid), Toast.LENGTH_SHORT).show();
            binding.searchInput.setEnabled(true);
            binding.searchBtn.setText(requireContext().getResources().getString(R.string.search));
        } else {
            haveSearched = true;
            Uri uri = null;
            if (!lastSearchString.isEmpty()) {
                String str = "";
                try { str = URLEncoder.encode(lastSearchString, "utf-8"); } catch (Exception ignored) {}
                uri = Uri.parse(CometsContentProvider.SEARCH_URI + str);
            }
            updatedDisplay(uri);
        }
    }

    public void updateData() {
        if (!isAdded() || getActivity() == null) return;

        ProgressDialog progressDialog = new ProgressDialog(requireContext());
        progressDialog.setMessage(requireContext().getResources().getString(R.string.downloading));
        progressDialog.setCancelable(false);
        progressDialog.show();

        java.util.concurrent.ExecutorService executor = java.util.concurrent.Executors.newSingleThreadExecutor();
        android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());

        executor.execute(() -> {
            String errorMessage = null;
            int recordCount = 0;

            try {
                android.content.ContentResolver resolver = requireActivity().getApplicationContext().getContentResolver();

                String urlString = "https://www.minorplanetcenter.net/iau/Ephemerides/Comets/Soft00Cmt.txt";
                resolver.delete(CometsContentProvider.CONTENT_URI, null, null);

                HttpURLConnection urlConnection = null;
                try {
                    URL url = new URL(urlString);
                    urlConnection = (HttpURLConnection) url.openConnection();
                    urlConnection.setConnectTimeout(15000);
                    urlConnection.setReadTimeout(15000);

//                    if (urlConnection.getResponseCode() != HttpURLConnection.HTTP_OK) continue;

                    InputStream inputStream = new BufferedInputStream(urlConnection.getInputStream());
                    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));

                    while (true) {
                        String line = reader.readLine();
                        if (line == null) break;

                        if (!line.trim().isEmpty() && !line.startsWith("1") && !line.startsWith("2")) {
                            String name = line.trim();
                            String line2 = reader.readLine();
                            if (line2 == null) break;
                            String line3 = reader.readLine();
                            if (line3 == null) break;

                            try {
                                String type = line2.substring(4, 5).trim();
                                String cometType = getResources().getString(R.string.unknown);
                                if (type.equals("P")) {
                                    cometType = "Periodic";
                                } else if (type.equals("C")) {
                                    cometType = "Non-periodic";
                                } else if (type.equals("D")) {
                                    cometType = "Disappeared";
                                }
                                double perihelionJD = DOUBLE_NULL;
                                try {
                                    Calendar cal = new GregorianCalendar();
                                    cal.set(1, Integer.parseInt(line2.substring(14, 18).trim()));
                                    cal.set(2, Integer.parseInt(line2.substring(19, 21).trim()) - 1);
                                    double dayval = Double.parseDouble(line2.substring(22, 29).trim());
                                    int day = (int) Math.floor(dayval);
                                    double dayval2 = (dayval - day) * 24.0d;
                                    int hour = (int) Math.floor(dayval2);
                                    double dayval3 = (dayval2 - hour) * 60.0d;
                                    int minute = (int) Math.floor(dayval3);
                                    int second = (int) Math.floor((dayval3 - minute) * 60.0d);
                                    cal.set(5, day);
                                    cal.set(11, hour);
                                    cal.set(12, minute);
                                    cal.set(13, second);
                                    perihelionJD = DateTime.getJulianDay(cal);
                                } catch (Exception ignored) {
                                }
                                double perihelionDistance = Double.parseDouble(line2.substring(30, 39).trim());
                                double eccentricity = Double.parseDouble(line2.substring(41, 49).trim());
                                double perihelionLongitude = Double.parseDouble(line2.substring(51, 59).trim());
                                double ascendingNode = Double.parseDouble(line2.substring(61, 69).trim());
                                double inclination = Double.parseDouble(line2.substring(71, 79).trim());
                                double absoluteMagnitude = Double.parseDouble(line2.substring(91, 95).trim());
                                double slopeParameter = Double.parseDouble(line2.substring(96, 101).trim());
                                double period = DOUBLE_NULL;
                                double sma = perihelionDistance / (1.0d - eccentricity);
                                try {
                                    period = Math.sqrt(sma * sma * sma);
                                } catch (Exception ignored) {
                                }
                                String name2 = line2.substring(102, 158).trim();
                                ContentValues values = new ContentValues();
                                values.put(CometsTable.COLUMN_ID, Integer.valueOf(recordCount));
                                values.put(CometsTable.COLUMN_COMETTYPE, cometType);
                                values.put(CometsTable.COLUMN_NAME, name2);
                                values.put(CometsTable.COLUMN_PERIHELIONJD, Double.valueOf(perihelionJD));
                                values.put(CometsTable.COLUMN_PERIHELIONDISTANCE, Double.valueOf(perihelionDistance));
                                values.put(CometsTable.COLUMN_PERIHELIONLONGITUDE, Double.valueOf(perihelionLongitude));
                                values.put(CometsTable.COLUMN_ECCENTRICITY, Double.valueOf(eccentricity));
                                values.put(CometsTable.COLUMN_ASCENDINGNODE, Double.valueOf(ascendingNode));
                                values.put(CometsTable.COLUMN_INCLINATION, Double.valueOf(inclination));
                                values.put(CometsTable.COLUMN_PERIOD, Double.valueOf(period));
                                values.put(CometsTable.COLUMN_ABSOLUTEMAGNITUDE, Double.valueOf(absoluteMagnitude));
                                values.put(CometsTable.COLUMN_SLOPEPARAMETER, Double.valueOf(slopeParameter));
                                values.put(CometsTable.COLUMN_PERTURBEDEPOCHJD, Double.valueOf(DOUBLE_NULL));
                                resolver.insert(CometsContentProvider.CONTENT_URI, values);
                                recordCount++;

                            } catch (Exception e) {
                                Log.e("DataParse", "Skip sat: " + name);
                            }
                        }
                    }
                    reader.close();
                } catch (Exception e) {
                    Log.e("UpdateData", "URL Error: " + e.getMessage());
                } finally {
                    if (urlConnection != null) urlConnection.disconnect();
                }
            } catch (Exception e) {
                errorMessage = e.getMessage();
                Log.e("UpdateFatal", "Fatal", e);
            }

            final String finalError = errorMessage;
            final int finalRecordCount = recordCount;

            // --- ATUALIZAÇÃO DA UI APÓS O DOWNLOAD ---
            handler.post(() -> {
                if (progressDialog.isShowing()) progressDialog.dismiss();
                if (finalError != null) {
                    Toast.makeText(requireContext(), "Erro: " + finalError, Toast.LENGTH_LONG).show();
                } else {
                    // Sucesso: Salva a data e atualiza a tela
                    saveLastUpdate();
                    updateLastUpdateDisplay();

                    Toast.makeText(requireContext(), "Sucesso! " + finalRecordCount + " satélites.", Toast.LENGTH_LONG).show();
                    if (isAdded()) {
                        updatedDisplay(null);
                    }
                }
            });
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        haveSearched = false;
        binding = null;
    }
}