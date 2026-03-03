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
import com.crystalshard.nightskytoolkit.contentprovider.NEAContentProvider;
import com.crystalshard.nightskytoolkit.data.NEASearchResult;
import com.crystalshard.nightskytoolkit.database.NEATable;
import com.crystalshard.nightskytoolkit.databinding.FragmentNearEarthAsteroidsSearchBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.MinorPlanets;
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

public class NearEarthAsteroidsSearchFragment extends Fragment {

    public NearEarthAsteroidsSearchFragment() {}
    private FragmentNearEarthAsteroidsSearchBinding binding;
    boolean haveSearched = false;
    String lastSearchString;
    private double DOUBLE_NULL = -99999.0d;

    // Constantes de Tempo
    private static final String PREFS_NAME = "nea_update_prefs";
    private static final String KEY_LAST_UPDATE = "last_update_timestamp";
    private static final long ONE_HOUR_MS = 3600000L;
    private static final long ONE_MONTH_MS = 2592000000L;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentNearEarthAsteroidsSearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        updateLastUpdateDisplay();
        checkAndAutoUpdate();

        binding.searchBtn.setOnClickListener(v -> {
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
        });

        binding.updateBtn.setOnClickListener(v -> {
            SharedPreferences prefs = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            long lastUpdate = prefs.getLong(KEY_LAST_UPDATE, 0);
            long currentTime = System.currentTimeMillis();

            if (currentTime - lastUpdate < ONE_HOUR_MS) {
                long minutesLeft = (ONE_HOUR_MS - (currentTime - lastUpdate)) / 60000;
                Toast.makeText(requireContext(),
                        "Aguarde " + minutesLeft + " min. Muitas atualizações seguidas podem causar banimento do IP.",
                        Toast.LENGTH_LONG).show();
                return;
            }

            if (Utility.isNetworkAvailable(requireContext())) {
                updateData();
            } else {
                Toast.makeText(requireContext(), getResources().getString(R.string.no_network_connection_available), Toast.LENGTH_LONG).show();
            }
        });

        updatedDisplay(null);
    }

    private void checkAndAutoUpdate() {
        SharedPreferences prefs = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        long lastUpdate = prefs.getLong(KEY_LAST_UPDATE, 0);
        long currentTime = System.currentTimeMillis();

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
        ArrayList<NEASearchResult> searchResults = new ArrayList<>();

        if(uri == null){
            uri = NEAContentProvider.ALL_URI;
        }

        String[] projection = {
                NEATable.COLUMN_ID, NEATable.COLUMN_NAME, NEATable.COLUMN_PERIHELIONJD,
                NEATable.COLUMN_PERIHELIONLONGITUDE, NEATable.COLUMN_ASCENDINGNODE, NEATable.COLUMN_INCLINATION,
                NEATable.COLUMN_PERIOD, NEATable.COLUMN_ABSOLUTEMAGNITUDE, NEATable.COLUMN_SLOPEPARAMETER,
                NEATable.COLUMN_ECCENTRICITY, NEATable.COLUMN_SEMIMAJORAXIS
        };

        try {
            Cursor cursor = requireActivity().getContentResolver().query(
                    uri, projection, null, null, NEATable.COLUMN_NAME + " ASC"
            );

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    String id = String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(NEATable.COLUMN_ID)));
                    String name = cursor.getString(cursor.getColumnIndexOrThrow(NEATable.COLUMN_NAME));
                    double perihelionJD = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_PERIHELIONJD)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_PERIHELIONJD));
                    double perihelionLongitude = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_PERIHELIONLONGITUDE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_PERIHELIONLONGITUDE));
                    double ascendingNode = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_ASCENDINGNODE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_ASCENDINGNODE));
                    double inclination = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_INCLINATION)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_INCLINATION));
                    double period = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_PERIOD)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_PERIOD));
                    double absMag = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_ABSOLUTEMAGNITUDE)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_ABSOLUTEMAGNITUDE));
                    double slopeParam = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_SLOPEPARAMETER)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_SLOPEPARAMETER));
                    double eccentricity = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_ECCENTRICITY)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_ECCENTRICITY));
                    double semimajorAxis = cursor.isNull(cursor.getColumnIndexOrThrow(NEATable.COLUMN_SEMIMAJORAXIS)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(NEATable.COLUMN_SEMIMAJORAXIS));

                    searchResults.add(new NEASearchResult(id, name, perihelionJD, perihelionLongitude, ascendingNode, inclination, period, absMag, slopeParam, eccentricity, semimajorAxis));
                } while (cursor.moveToNext());
                cursor.close();
            }
        } catch (Exception e) {
            Log.e("DisplayError", "Erro ao ler banco de dados NEA: " + e.getMessage());
        }

        binding.rv.setLayoutManager(new LinearLayoutManager(getContext()));
        // Adaptador será injetado aqui posteriormente
        NearEarthAsteroidsSearchAdapter adapter = new NearEarthAsteroidsSearchAdapter(requireActivity(), searchResults);
        binding.rv.setAdapter(adapter);
    }

    public void search(){
        lastSearchString = String.valueOf(binding.searchInput.getText()).trim().toUpperCase();

        if (!lastSearchString.matches("^[- a-zA-Z0-9]*$")) {
            Toast.makeText(requireActivity(), requireContext().getResources().getString(R.string.search_is_invalid), Toast.LENGTH_SHORT).show();
            binding.searchInput.setEnabled(true);
            binding.searchBtn.setText(requireContext().getResources().getString(R.string.search));
        } else {
            haveSearched = true;
            Uri uri = null;
            if (!lastSearchString.isEmpty()) {
                String str = "";
                try { str = URLEncoder.encode(lastSearchString, "utf-8"); } catch (Exception ignored) {}
                uri = Uri.parse(NEAContentProvider.SEARCH_URI + str);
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
                String urlString = "https://www.minorplanetcenter.net/iau/MPCORB/NEA.txt";
                resolver.delete(NEAContentProvider.CONTENT_URI, null, null);

                HttpURLConnection urlConnection = null;
                try {
                    URL url = new URL(urlString);
                    urlConnection = (HttpURLConnection) url.openConnection();
                    urlConnection.setConnectTimeout(15000);
                    urlConnection.setReadTimeout(15000);

                    InputStream inputStream = new BufferedInputStream(urlConnection.getInputStream());
                    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));

                    while (true) {
                        String line = reader.readLine();
                        if (line == null) break;

                        if (line.length() > 100) {
                            try {
                                double absoluteMagnitude = Double.parseDouble(line.substring(8, 13).trim());
                                double slopeParameter = Double.parseDouble(line.substring(14, 19).trim());

                                String yearStr = line.substring(20, 21);
                                int year = 0;
                                if (yearStr.equals("I")) year = 1800;
                                else if (yearStr.equals("J")) year = 1900;
                                else if (yearStr.equals("K")) year = 2000;

                                int fullYear = year + Integer.parseInt(line.substring(21, 23));
                                int month = getNumber(line.substring(23, 24)) - 1;
                                int day = getNumber(line.substring(24, 25));

                                Calendar cal = new GregorianCalendar();
                                cal.set(Calendar.YEAR, fullYear);
                                cal.set(Calendar.MONTH, month);
                                cal.set(Calendar.DAY_OF_MONTH, day);
                                cal.set(Calendar.HOUR_OF_DAY, 0);
                                cal.set(Calendar.MINUTE, 0);
                                cal.set(Calendar.SECOND, 0);

                                double meanAnomalyEpochJD = DateTime.getJulianDay(cal);
                                double meanAnomaly = Double.parseDouble(line.substring(26, 35).trim());
                                double perihelionLongitude = Double.parseDouble(line.substring(38, 47).trim());
                                double ascendingNode = Double.parseDouble(line.substring(48, 57).trim());
                                double inclination = Double.parseDouble(line.substring(59, 68).trim());
                                double eccentricity = Double.parseDouble(line.substring(70, 79).trim());
                                double semimajorAxis = Double.parseDouble(line.substring(92, 103).trim());
                                double period = Math.sqrt(semimajorAxis * semimajorAxis * semimajorAxis);

                                Calendar periDate = MinorPlanets.getPerihelionDate(DateTime.getDateFromJD(meanAnomalyEpochJD), meanAnomaly, 365.2422d * period);
                                double perihelionJD = DateTime.getJulianDay(periDate);
                                String name = line.substring(166, Math.min(194, line.length())).trim();

                                ContentValues values = new ContentValues();
                                values.put(NEATable.COLUMN_ID, recordCount);
                                values.put(NEATable.COLUMN_SEMIMAJORAXIS, semimajorAxis);
                                values.put(NEATable.COLUMN_NAME, name);
                                values.put(NEATable.COLUMN_PERIHELIONJD, perihelionJD);
                                values.put(NEATable.COLUMN_PERIHELIONLONGITUDE, perihelionLongitude);
                                values.put(NEATable.COLUMN_ECCENTRICITY, eccentricity);
                                values.put(NEATable.COLUMN_ASCENDINGNODE, ascendingNode);
                                values.put(NEATable.COLUMN_INCLINATION, inclination);
                                values.put(NEATable.COLUMN_PERIOD, period);
                                values.put(NEATable.COLUMN_ABSOLUTEMAGNITUDE, absoluteMagnitude);
                                values.put(NEATable.COLUMN_SLOPEPARAMETER, slopeParameter);

                                resolver.insert(NEAContentProvider.CONTENT_URI, values);
                                recordCount++;

                            } catch (Exception e) {
                                Log.e("DataParse", "Skip NEA: " + line);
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

            handler.post(() -> {
                if (progressDialog.isShowing()) progressDialog.dismiss();
                if (finalError != null) {
                    Toast.makeText(requireContext(), "Erro: " + finalError, Toast.LENGTH_LONG).show();
                } else {
                    saveLastUpdate();
                    updateLastUpdateDisplay();
                    Toast.makeText(requireContext(), "Sucesso! " + finalRecordCount + " asteroides.", Toast.LENGTH_LONG).show();
                    if (isAdded()) {
                        updatedDisplay(null);
                    }
                }
            });
        });
    }

    private int getNumber(String packed) {
        if (packed.matches("\\d")) return Integer.parseInt(packed);
        if (packed.equals("A")) return 10;
        if (packed.equals("B")) return 11;
        if (packed.equals("C")) return 12;
        if (packed.equals("D")) return 13;
        if (packed.equals("E")) return 14;
        if (packed.equals("F")) return 15;
        if (packed.equals("G")) return 16;
        if (packed.equals("H")) return 17;
        if (packed.equals("I") || packed.equals("J")) return 18;
        if (packed.equals("K")) return 20;
        if (packed.equals("L")) return 21;
        if (packed.equals("M")) return 22;
        if (packed.equals("N")) return 23;
        if (packed.equals("O")) return 24;
        if (packed.equals("P")) return 25;
        if (packed.equals("Q")) return 26;
        if (packed.equals("R")) return 27;
        if (packed.equals("S")) return 28;
        if (packed.equals("T")) return 29;
        if (packed.equals("U")) return 30;
        if (packed.equals("V")) return 31;
        return 0;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        haveSearched = false;
        binding = null;
    }
}