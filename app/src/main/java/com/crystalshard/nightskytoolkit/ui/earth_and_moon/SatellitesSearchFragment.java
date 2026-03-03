package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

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
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.SatellitesContentProvider;
import com.crystalshard.nightskytoolkit.data.SatelliteSearchResult;
import com.crystalshard.nightskytoolkit.database.SatellitesTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentSatellitesSearchBinding;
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
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

public class SatellitesSearchFragment extends Fragment {

    public SatellitesSearchFragment() {}
    private FragmentSatellitesSearchBinding binding;
    boolean haveSearched = false;
    String lastSearchString;

    // Constantes de Tempo
    private static final String PREFS_NAME = "satellite_update_prefs";
    private static final String KEY_LAST_UPDATE = "last_update_timestamp";
    private static final long ONE_HOUR_MS = 3600000L; // 1 Hora (Cooldown do botão)
    private static final long ONE_MONTH_MS = 2592000000L; // 30 Dias (Auto-Update)

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSatellitesSearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Atualiza visualmente a data da última atualização
        updateLastUpdateDisplay();

        // 2. VERIFICAÇÃO AUTOMÁTICA DE 30 DIAS
        checkAndAutoUpdate();

        // Configuração do Spinner (Categorias)
        String[] categories = SatellitesTable.tablesMap.keySet().toArray(new String[0]);
        Arrays.sort(categories);
        String[] allCategories = new String[categories.length+1];
        allCategories[0] = requireContext().getResources().getString(R.string.all);
        System.arraycopy(categories, 0, allCategories, 1, categories.length);
        ArrayAdapter<String> sadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, allCategories);
        sadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.categories.setAdapter(sadapter);

        binding.categories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if(!haveSearched){
                    String selectedCategoryKey = parent.getItemAtPosition(position).toString();
                    String searchTable = SatellitesTable.tablesMap.get(selectedCategoryKey);

                    if(position != 0){
                        updatedDisplay(searchTable, null);
                    } else{
                        updatedDisplay(requireContext().getResources().getString(R.string.all), null);
                    }
                } else {
                    search();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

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

                        String selectedCategoryKey = String.valueOf(binding.categories.getSelectedItem());
                        String searchTable = SatellitesTable.tablesMap.get(selectedCategoryKey);
                        if(searchTable == null){
                            searchTable = requireContext().getResources().getString(R.string.all);
                        }
                        updatedDisplay(searchTable, null);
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

        // Carregamento inicial da lista
        String selectedCategoryKey = String.valueOf(binding.categories.getSelectedItem());
        String searchTable = SatellitesTable.tablesMap.get(selectedCategoryKey);
        if(searchTable == null){
            searchTable = requireContext().getResources().getString(R.string.all);
        }
        updatedDisplay(searchTable, null);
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

    public void updatedDisplay(String table, Uri uri){
        ArrayList<SatelliteSearchResult> searchResults = new ArrayList<>();
        if(uri == null){
            uri = SatellitesContentProvider.ALL_URI;
        }

        String[] projection = {SatellitesTable.COLUMN_NAME, SatellitesTable.COLUMN_CLASSIFICATION_TYPE, SatellitesTable.COLUMN_NORADID};
        String selection = null;
        String[] selectionArgs = null;

        if(!Objects.equals(table, requireContext().getResources().getString(R.string.all))){
            selection = SatellitesTable.COLUMN_CLASSIFICATION_TYPE + " = ?";
            selectionArgs = new String[]{ table };
        }

        try {
            Cursor cursor = requireActivity().getContentResolver().query(
                    uri, projection, selection, selectionArgs, SatellitesTable.COLUMN_NAME + " ASC"
            );

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    String name = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_NAME));
                    String noraId = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_NORADID));
                    String classType = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_CLASSIFICATION_TYPE));
                    searchResults.add(new SatelliteSearchResult(name, noraId, classType, classType));
                } while (cursor.moveToNext());
                cursor.close();
            }
        } catch (Exception e) {
            Log.e("DisplayError", "Erro ao ler banco de dados: " + e.getMessage());
        }

        binding.rv.setLayoutManager(new LinearLayoutManager(getContext()));
        SatelliteSearchAdapter adapter = new SatelliteSearchAdapter(requireActivity(), searchResults);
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
                uri = Uri.parse(SatellitesContentProvider.SEARCH_URI + str);
            }
            String selectedCategoryKey = String.valueOf(binding.categories.getSelectedItem());
            String searchTable = SatellitesTable.tablesMap.get(selectedCategoryKey);
            if(searchTable == null){
                searchTable = requireContext().getResources().getString(R.string.all);
            }
            updatedDisplay(searchTable, uri);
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
                Set<String> noradIDs = new HashSet<>();
                int epochYear;

                String[] urls = SatellitesTable.linksMap.values().toArray(new String[0]);
                String[] types = SatellitesTable.tablesMap.values().toArray(new String[0]);
                String[] satClasses = SatellitesTable.typesMap.values().toArray(new String[0]);

                resolver.delete(SatellitesContentProvider.CONTENT_URI, null, null);

                for (int i2 = 0; i2 < urls.length; i2++) {
                    HttpURLConnection urlConnection = null;
                    try {
                        String categoryType = types[i2];
                        String urlString = urls[i2];
                        String satClass = satClasses[i2];

                        URL url = new URL(urlString);
                        urlConnection = (HttpURLConnection) url.openConnection();
                        urlConnection.setConnectTimeout(15000);
                        urlConnection.setReadTimeout(15000);

                        if (urlConnection.getResponseCode() != HttpURLConnection.HTTP_OK) {
                            continue;
                        }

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
                                    if (line2.length() < 60 || line3.length() < 60) continue;

                                    String noradID = line2.substring(2, 7).trim();

                                    if (noradIDs.contains(noradID)) {
                                        continue;
                                    } else {
                                        noradIDs.add(noradID);

                                        String classification = line2.substring(7, 8).trim();
                                        String intIdentifier = line2.substring(9, 17).trim();
                                        int epochYear2 = Integer.parseInt(line2.substring(18, 20).trim());
                                        double epochDay = Double.parseDouble(line2.substring(20, 32).trim());

                                        if (epochYear2 > 56) epochYear = epochYear2 + 1900;
                                        else epochYear = epochYear2 + 2000;

                                        Calendar epoch = new GregorianCalendar();
                                        epoch.set(1, epochYear);
                                        epoch.set(2, 0);
                                        epoch.set(6, 1);
                                        epoch.set(11, 0);
                                        epoch.set(12, 0);
                                        epoch.set(13, 0);
                                        epoch.set(14, 0);
                                        double epochJD = DateTime.getJulianDay(epoch);

                                        double firstDerivativeMeanMotion = Double.parseDouble(line2.substring(33, 43).trim());
                                        double secondDerivativeMeanMotion = Utility.getDoubleFromFortranString(line2.substring(44, 52));
                                        double bstar = Utility.getDoubleFromFortranString(line2.substring(53, 61));

                                        double inclination = Double.parseDouble(line3.substring(8, 16).trim());
                                        double ascendingNode = Double.parseDouble(line3.substring(17, 25).trim());
                                        double eccentricity = Double.parseDouble("0." + line3.substring(26, 33).trim());
                                        double perigeeLongitude = Double.parseDouble(line3.substring(34, 42).trim());
                                        double meanAnomaly = Double.parseDouble(line3.substring(43, 51).trim());
                                        double meanMotion = Double.parseDouble(line3.substring(52, 63).trim());
                                        double revsAtEpoch = Double.parseDouble(line3.substring(63, 68).trim());

                                        ContentValues values = new ContentValues();
                                        values.put(SatellitesTable.COLUMN_ID, Integer.valueOf(recordCount));
                                        values.put(SatellitesTable.COLUMN_NORADID, noradID);
                                        values.put(SatellitesTable.COLUMN_INTERNATIONALIDENTIFIER, intIdentifier);
                                        values.put(SatellitesTable.COLUMN_ASCENDINGNODE, Double.valueOf(ascendingNode));
                                        values.put(SatellitesTable.COLUMN_BSTAR, Double.valueOf(bstar));
                                        values.put(SatellitesTable.COLUMN_CLASS, satClass);
                                        values.put(SatellitesTable.COLUMN_CLASSIFICATION, classification);
                                        values.put(SatellitesTable.COLUMN_ECCENTRICITY, Double.valueOf(eccentricity));
                                        values.put(SatellitesTable.COLUMN_EPOCHJD, Double.valueOf(epochJD + (epochDay - 1.0d)));
                                        values.put(SatellitesTable.COLUMN_EPOCHREVNUMBER, Double.valueOf(revsAtEpoch));
                                        values.put(SatellitesTable.COLUMN_FIRSTDERIVATIVEMEANMOTION, Double.valueOf(firstDerivativeMeanMotion));
                                        values.put(SatellitesTable.COLUMN_SECONDDERIVATIVEMEANMOTION, Double.valueOf(secondDerivativeMeanMotion));
                                        values.put(SatellitesTable.COLUMN_INCLINATION, Double.valueOf(inclination));
                                        values.put(SatellitesTable.COLUMN_MEANANOMALY, Double.valueOf(meanAnomaly));
                                        values.put(SatellitesTable.COLUMN_MEANMOTION, Double.valueOf(meanMotion));
                                        values.put(SatellitesTable.COLUMN_NAME, name);
                                        values.put(SatellitesTable.COLUMN_PERIGEELONGITUDE, Double.valueOf(perigeeLongitude));
                                        values.put(SatellitesTable.COLUMN_CLASSIFICATION_TYPE, categoryType);

                                        resolver.insert(SatellitesContentProvider.CONTENT_URI, values);
                                        recordCount++;
                                    }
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
                        String selectedCategoryKey = String.valueOf(binding.categories.getSelectedItem());
                        String searchTable = SatellitesTable.tablesMap.get(selectedCategoryKey);
                        if(searchTable == null) searchTable = requireContext().getResources().getString(R.string.all);
                        updatedDisplay(searchTable, null);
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