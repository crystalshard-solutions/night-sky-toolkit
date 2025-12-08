package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import static android.content.Context.MODE_PRIVATE;
import android.app.ProgressDialog;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.SatellitesContentProvider;
import com.crystalshard.nightskytoolkit.data.SatelliteSearchResult;
import com.crystalshard.nightskytoolkit.database.SatellitesTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentSatellitesSearchBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.utils.Utility;
import android.widget.Toast;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class SatellitesSearchFragment extends Fragment {

    private static final String DATABASE_NAME = "satellites.db";

    public SatellitesSearchFragment() {}
    private FragmentSatellitesSearchBinding binding;
    boolean haveSearched = false;
    String lastSearchString;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // ** MODIFICAÇÃO: Garante que o DB esteja no local correto antes de prosseguir. **
        copyDatabaseFromAssets();

        binding = FragmentSatellitesSearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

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
                    // Pega o nome da categoria selecionada (chave do tablesMap)
                    String selectedCategoryKey = parent.getItemAtPosition(position).toString();
                    String searchTable = SatellitesTable.tablesMap.get(selectedCategoryKey);

                    if(position != 0){
                        // Se não for "All", usa o valor mapeado (ex: "gps")
                        updatedDisplay(searchTable, null);
                    } else{
                        // Se for "All", usa o termo "all"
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

                        // Atualiza o display após reset, usando a categoria atualmente selecionada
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

        binding.updateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (Utility.isNetworkAvailable(requireContext())) {
                    updateData();
                } else {
                    Toast.makeText(requireContext(), getResources().getString(R.string.no_network_connection_available), Toast.LENGTH_LONG).show();
                }
            }
        });

        // ** MODIFICAÇÃO: Remoção da lógica de download automático inicial, pois a cópia do asset é a nova inicialização. **
        // A primeira exibição (após a cópia do DB em assets) deve apenas chamar o updatedDisplay para carregar todos os satélites.
        String selectedCategoryKey = String.valueOf(binding.categories.getSelectedItem());
        String searchTable = SatellitesTable.tablesMap.get(selectedCategoryKey);
        if(searchTable == null){
            searchTable = requireContext().getResources().getString(R.string.all);
        }
        updatedDisplay(searchTable, null);
    }

    // ... (restante do código 'updatedDisplay' e 'search' inalterado, pois a lógica de consulta já estava correta para tabela única) ...

    /**
     * @brief Modificação para consultar UMA ÚNICA TABELA, usando WHERE para filtrar a categoria.
     * @param table O valor da categoria a ser filtrada (ex: "gps", "noaa"). Se for "all", não há filtro.
     * @param uri URI de busca. Pode ser a URI de busca por texto.
     */
    public void updatedDisplay(String table, Uri uri){
        ArrayList<SatelliteSearchResult> searchResults = new ArrayList<>();
        if(uri == null){
            uri = SatellitesContentProvider.ALL_URI;
        }

        String[] projection = {SatellitesTable.COLUMN_NAME, SatellitesTable.COLUMN_CLASSIFICATION_TYPE, SatellitesTable.COLUMN_NORADID};
        String selection = null;
        String[] selectionArgs = null;

        if(!Objects.equals(table, requireContext().getResources().getString(R.string.all))){
            // Se uma categoria específica (ex: "gps") for selecionada, filtramos!
            selection = SatellitesTable.COLUMN_CLASSIFICATION_TYPE + " = ?";
            selectionArgs = new String[]{ table };
        }
        // Se 'table' for "all", selection e selectionArgs permanecem null, consultando todos os dados.

        // Executa APENAS UMA consulta no ContentProvider
        Cursor cursor = requireActivity().getContentResolver().query(
                uri,
                projection,
                selection, // Cláusula WHERE (ou null para todos)
                selectionArgs, // Argumentos (ou null para todos)
                SatellitesTable.COLUMN_NAME + " ASC" // Ordena diretamente no DB
        );

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_NAME));
                String noraId = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_NORADID));
                // O tipo é lido da coluna COLUMN_CLASSIFICATION_TYPE
                String classType = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_CLASSIFICATION_TYPE));
                searchResults.add(new SatelliteSearchResult(name, noraId, classType, classType));
            } while (cursor.moveToNext());
            cursor.close();
        }

        // Result on RecycleView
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
                try {
                    str = URLEncoder.encode(lastSearchString, "utf-8");
                } catch (Exception ignored) {}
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


    /**
     * @brief Função modificada para baixar TLEs e inserir todos em UMA ÚNICA TABELA.
     */
    public void updateData() {
        // Show a loading indicator (optional but recommended)
        ProgressDialog progressDialog = new ProgressDialog(requireContext());
        progressDialog.setMessage(requireContext().getResources().getString(R.string.downloading));
        progressDialog.setCancelable(false);
        progressDialog.show();

        // Create a background executor
        java.util.concurrent.ExecutorService executor = java.util.concurrent.Executors.newSingleThreadExecutor();

        // Create a handler to update the UI (dismiss dialog/show toast) after the background work is done
        android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());

        executor.execute(() -> {
            try {
                int recordCount = 0;
                Set<String> noradIDs = new HashSet<>();
                int epochYear;
                String[] urls = SatellitesTable.linksMap.values().toArray(new String[0]);
                String[] types = SatellitesTable.tablesMap.values().toArray(new String[0]);
                String[] satClasses = SatellitesTable.typesMap.values().toArray(new String[0]);

                // ** Limpeza Única do DB **
                requireActivity().getContentResolver().delete(SatellitesContentProvider.CONTENT_URI, null, null);

                for (int i2 = 0; i2 < urls.length; i2++) {
                    try {
                        // categoryType é o valor que será armazenado na coluna para filtragem.
                        String categoryType = types[i2];
                        String urlString = urls[i2];
                        String satClass = satClasses[i2];

                        URL url = new URL(urlString);
                        HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();

                        // Set timeouts to prevent hanging indefinitely
                        urlConnection.setConnectTimeout(15000);
                        urlConnection.setReadTimeout(15000);

                        try {
                            InputStream inputStream = new BufferedInputStream(urlConnection.getInputStream());
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8), 8);

                            while (true) {
                                String line = reader.readLine();
                                if (line == null) break;

                                if (!line.isEmpty() && !line.startsWith("1") && !line.startsWith("2")) {
                                    String name = null;
                                    try {
                                        name = line.trim();

                                        String line2 = reader.readLine();
                                        if (line2 == null) break;

                                        String noradID = line2.substring(2, 7).trim();
                                        if (noradIDs.contains(noradID)) {
                                            reader.readLine(); // Skip line 3 if duplicate
                                        } else {
                                            noradIDs.add(noradID);
                                            String classification = line2.substring(7, 8).trim();
                                            String intIdentifier = line2.substring(9, 17).trim();
                                            int epochYear2 = Integer.parseInt(line2.substring(18, 20).trim());
                                            double epochDay = Double.parseDouble(line2.substring(20, 32).trim());
                                            if (epochYear2 > 56) {
                                                epochYear = epochYear2 + 1900;
                                            } else {
                                                epochYear = epochYear2 + 2000;
                                            }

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

                                            String line3 = reader.readLine();
                                            if (line3 == null) break;

                                            double inclination = Double.parseDouble(line3.substring(8, 16).trim());
                                            double ascendingNode = Double.parseDouble(line3.substring(17, 25).trim());
                                            double eccentricity = Double.parseDouble("0." + line3.substring(26, 33).trim());
                                            double perigeeLongitude = Double.parseDouble(line3.substring(34, 42).trim());
                                            double meanAnomaly = Double.parseDouble(line3.substring(43, 51).trim());
                                            double meanMotion = Double.parseDouble(line3.substring(52, 63).trim());
                                            double revsAtEpoch = Double.parseDouble(line3.substring(63, 68).trim());

                                            ContentValues values = new ContentValues();
                                            values.put("id", Integer.valueOf(recordCount));
                                            values.put(SatellitesTable.COLUMN_NORADID, noradID);
                                            values.put(SatellitesTable.COLUMN_INTERNATIONALIDENTIFIER, intIdentifier);
                                            values.put("ascendingNode", Double.valueOf(ascendingNode));
                                            values.put(SatellitesTable.COLUMN_BSTAR, Double.valueOf(bstar));
                                            values.put(SatellitesTable.COLUMN_CLASS, satClass);
                                            values.put(SatellitesTable.COLUMN_CLASSIFICATION, classification);
                                            values.put("eccentricity", Double.valueOf(eccentricity));
                                            values.put(SatellitesTable.COLUMN_EPOCHJD, Double.valueOf(epochJD + (epochDay - 1.0d)));
                                            values.put(SatellitesTable.COLUMN_EPOCHREVNUMBER, Double.valueOf(revsAtEpoch));
                                            values.put(SatellitesTable.COLUMN_FIRSTDERIVATIVEMEANMOTION, Double.valueOf(firstDerivativeMeanMotion));
                                            values.put(SatellitesTable.COLUMN_SECONDDERIVATIVEMEANMOTION, Double.valueOf(secondDerivativeMeanMotion));
                                            values.put("inclination", Double.valueOf(inclination));
                                            values.put(SatellitesTable.COLUMN_MEANANOMALY, Double.valueOf(meanAnomaly));
                                            values.put(SatellitesTable.COLUMN_MEANMOTION, Double.valueOf(meanMotion));
                                            values.put("name", name);
                                            values.put(SatellitesTable.COLUMN_PERIGEELONGITUDE, Double.valueOf(perigeeLongitude));

                                            // Inserir a Categoria como uma Coluna
                                            values.put(SatellitesTable.COLUMN_CLASSIFICATION_TYPE, categoryType);

                                            // Insere na única tabela.
                                            requireActivity().getContentResolver().insert(SatellitesContentProvider.CONTENT_URI, values);
                                            recordCount++;
                                        }
                                    } catch (Exception e) {
                                        Log.e("DataParse", "Error parsing line: " + name + " (Line 1) or subsequent lines.", e);
                                    }
                                }
                            }
                        } finally {
                            // Ensure connection is disconnected
                            urlConnection.disconnect();
                        }
                    } catch (Exception e) {
                        Log.e("UpdateData", "Network Error: " + e.getMessage());
                    }
                }

                // UI Update on Main Thread
                handler.post(() -> {
                    progressDialog.dismiss();
                    Toast.makeText(requireContext(), "Update Complete", Toast.LENGTH_LONG).show();
                    // Opcionalmente, atualiza a exibição:
                    String selectedCategoryKey = String.valueOf(binding.categories.getSelectedItem());
                    String searchTable = SatellitesTable.tablesMap.get(selectedCategoryKey);
                    if(searchTable == null) searchTable = requireContext().getResources().getString(R.string.all);
                    updatedDisplay(searchTable, null);
                });

            } catch (Exception e) {
                handler.post(() -> {
                    progressDialog.dismiss();
                    Log.e("Update Failed", Objects.requireNonNull(e.getMessage()));
                    Toast.makeText(requireContext(), "Update Failed", Toast.LENGTH_LONG).show();
                });
            }
        });
    }

    /**
     * @brief Verifica se o banco de dados já existe no diretório de dados do aplicativo.
     * @return true se o arquivo satellites.db existir no diretório de dados.
     */
    private boolean checkDatabase() {
        File dbFile = requireContext().getDatabasePath(DATABASE_NAME);
        return dbFile.exists();
    }

    /**
     * @brief Copia o arquivo do banco de dados (satellites.db) da pasta assets para o diretório
     * de banco de dados do aplicativo, apenas se o DB ainda não existir no destino.
     */
    private void copyDatabaseFromAssets() {
        if (checkDatabase()) {
            return; // DB já existe, não precisa copiar.
        }

        // Garante que o diretório de destino exista
        File dbPath = requireContext().getDatabasePath(DATABASE_NAME);
        File parentDir = dbPath.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            Log.i("Database Null", "Database null, creating parent directory.");
            parentDir.mkdirs();
        }

        try (InputStream inputStream = requireContext().getAssets().open(DATABASE_NAME);
             OutputStream outputStream = new FileOutputStream(dbPath)) {

            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }

            outputStream.flush();
            Log.i("DatabaseCopy", "Database copied from assets to device successfully.");

        } catch (IOException e) {
            Log.e("DatabaseCopy", "Error copying database from assets.", e);
            // Mostrar um aviso para o usuário pode ser útil aqui
            Toast.makeText(requireContext(), "Erro ao inicializar o banco de dados.", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        haveSearched = false;
        binding = null;
    }
}