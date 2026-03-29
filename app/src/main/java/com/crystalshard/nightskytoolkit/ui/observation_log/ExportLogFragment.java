package com.crystalshard.nightskytoolkit.ui.observation_log;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.ObservationLogContentProvider;
import com.crystalshard.nightskytoolkit.database.OLLogItemTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentExportLogBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.utils.Utility;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;

public class ExportLogFragment extends Fragment {

    private FragmentExportLogBinding binding;
    private double prefTimezone;
    private String exportContent = "";

    // Launcher para Exportar (Criar arquivo)
    private final ActivityResultLauncher<String> createDocumentLauncher =
            registerForActivityResult(new ActivityResultContracts.CreateDocument("text/plain"), uri -> {
                if (uri != null) writeFileToUri(uri);
            });

    // Launcher para Importar (Abrir arquivo)
    private final ActivityResultLauncher<String[]> openDocumentLauncher =
            registerForActivityResult(new ActivityResultContracts.OpenDocument(), uri -> {
                if (uri != null) readFileFromUri(uri);
            });

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentExportLogBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        prefTimezone = DateTime.getTimezone(new GregorianCalendar());

        binding.btnExport.setOnClickListener(v -> prepareExportData());
        binding.btnImport.setOnClickListener(v -> openDocumentLauncher.launch(new String[]{"text/plain"}));
    }

    // --- LÓGICA DE EXPORTAÇÃO ---

    private void prepareExportData() {
        Map<Integer, String> telescopes = loadEquipmentMap(ObservationLogContentProvider.TELESCOPE_ALL_URI);
        Map<Integer, String> mounts = loadEquipmentMap(ObservationLogContentProvider.MOUNT_ALL_URI);
        Map<Integer, String> eyepieces = loadEquipmentMap(ObservationLogContentProvider.EYEPIECE_ALL_URI);
        Map<Integer, String> filters = loadEquipmentMap(ObservationLogContentProvider.FILTER_ALL_URI);
        Map<Integer, String> barlows = loadEquipmentMap(ObservationLogContentProvider.BARLOW_ALL_URI);
        Map<Integer, String> cameras = loadEquipmentMap(ObservationLogContentProvider.CAMERA_ALL_URI);
        Map<Integer, String> misc = loadEquipmentMap(ObservationLogContentProvider.MISCEQUIPMENT_ALL_URI);
        Map<Integer, String> locations = loadEquipmentMap(ObservationLogContentProvider.LOCATION_ALL_URI);

        StringBuilder sb = new StringBuilder();
        sb.append("NIGHT SKY TOOLKIT - OBSERVATION LOG REPORT\n");
        sb.append("Generated on: ").append(Utility.dateTimeFormat.format(new GregorianCalendar().getTime())).append("\n");
        sb.append("------------------------------------------\n\n");

        try (Cursor cursor = requireActivity().getContentResolver().query(
                ObservationLogContentProvider.LOGITEM_ALL_URI, null, null, null, OLLogItemTable.COLUMN_BEGINDATEJD + " DESC")) {

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    String targetName = cursor.getString(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_TARGET));
                    sb.append("TARGET: ").append(targetName.toUpperCase()).append("\n");

                    double startJD = cursor.getDouble(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_BEGINDATEJD));
                    Calendar start = DateTime.getZoneTime(DateTime.getDateFromJD(startJD), prefTimezone);
                    sb.append("Date: ").append(Utility.dateTimeFormat.format(start.getTime())).append("\n");

                    sb.append("Conditions: ").append(cursor.getString(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_CONDITIONS))).append("\n");

                    appendExportLine(sb, "Telescope", cursor.getInt(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_TELESCOPE)), telescopes);
                    appendExportLine(sb, "Mount", cursor.getInt(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_MOUNT)), mounts);
                    appendExportLine(sb, "Eyepiece", cursor.getInt(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_EYEPIECE)), eyepieces);
                    appendExportLine(sb, "Location", cursor.getInt(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_LOCATION)), locations);

                    sb.append("Notes: ").append(cursor.getString(cursor.getColumnIndexOrThrow("notes"))).append("\n");
                    sb.append("\n------------------------------------------\n\n");
                } while (cursor.moveToNext());
            }
        } catch (Exception e) { e.printStackTrace(); }

        this.exportContent = sb.toString();
        createDocumentLauncher.launch("observations_" + System.currentTimeMillis() + ".txt");
    }

    private void writeFileToUri(Uri uri) {
        try (OutputStream os = requireActivity().getContentResolver().openOutputStream(uri)) {
            if (os != null) {
                os.write(exportContent.getBytes(StandardCharsets.UTF_8));
                Toast.makeText(getContext(), "File saved!", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    // --- LÓGICA DE IMPORTAÇÃO ---

    private void readFileFromUri(Uri uri) {
        // Carregamos mapas invertidos (Nome -> ID) para reconstruir as chaves estrangeiras do banco
        Map<String, Integer> telescopes = loadReverseEquipmentMap(ObservationLogContentProvider.TELESCOPE_ALL_URI);
        Map<String, Integer> mounts = loadReverseEquipmentMap(ObservationLogContentProvider.MOUNT_ALL_URI);
        Map<String, Integer> eyepieces = loadReverseEquipmentMap(ObservationLogContentProvider.EYEPIECE_ALL_URI);
        Map<String, Integer> locations = loadReverseEquipmentMap(ObservationLogContentProvider.LOCATION_ALL_URI);

        try (InputStream is = requireActivity().getContentResolver().openInputStream(uri);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {

            String line;
            ContentValues values = null;
            int count = 0;
            boolean isValidFile = false;

            while ((line = reader.readLine()) != null) {
                if (line.contains("NIGHT SKY TOOLKIT - OBSERVATION LOG REPORT")) {
                    isValidFile = true;
                    continue;
                }

                if (!isValidFile) break;

                if (line.startsWith("TARGET: ")) {
                    if (values != null) saveImportedEntry(values);
                    values = new ContentValues();
                    values.put(OLLogItemTable.COLUMN_TARGET, line.replace("TARGET: ", "").trim());
                    count++;
                } else if (values != null) {
                    if (line.startsWith("Date: ")) {
                        String dateStr = line.replace("Date: ", "").trim();
                        try {
                            Calendar cal = new GregorianCalendar();
                            cal.setTime(Utility.dateTimeFormat.parse(dateStr));
                            double jd = DateTime.getJulianDay(DateTime.getUTCFromZoneTime(cal, prefTimezone));
                            values.put(OLLogItemTable.COLUMN_BEGINDATEJD, jd);
                            values.put(OLLogItemTable.COLUMN_ENDDATEJD, jd); // Simplificado para importação
                        } catch (Exception e) { e.printStackTrace(); }
                    } else if (line.startsWith("Conditions: ")) {
                        values.put(OLLogItemTable.COLUMN_CONDITIONS, line.replace("Conditions: ", "").trim());
                    } else if (line.startsWith("Telescope: ")) {
                        values.put(OLLogItemTable.COLUMN_TELESCOPE, telescopes.getOrDefault(line.replace("Telescope: ", "").trim(), 0));
                    } else if (line.startsWith("Mount: ")) {
                        values.put(OLLogItemTable.COLUMN_MOUNT, mounts.getOrDefault(line.replace("Mount: ", "").trim(), 0));
                    } else if (line.startsWith("Eyepiece: ")) {
                        values.put(OLLogItemTable.COLUMN_EYEPIECE, eyepieces.getOrDefault(line.replace("Eyepiece: ", "").trim(), 0));
                    } else if (line.startsWith("Location: ")) {
                        values.put(OLLogItemTable.COLUMN_LOCATION, locations.getOrDefault(line.replace("Location: ", "").trim(), 0));
                    } else if (line.startsWith("Notes: ")) {
                        values.put("notes", line.replace("Notes: ", "").trim());
                    }
                }
            }
            // Salva o último item do arquivo
            if (values != null) saveImportedEntry(values);

            if (isValidFile) {
                Toast.makeText(getContext(), count + " entries imported!", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(getContext(), "Invalid file format!", Toast.LENGTH_LONG).show();
            }

        } catch (Exception e) {
            Toast.makeText(getContext(), "Error reading file.", Toast.LENGTH_SHORT).show();
        }
    }

    private void saveImportedEntry(ContentValues v) {
        try {
            requireActivity().getContentResolver().insert(ObservationLogContentProvider.LOGITEM_ADD_URI, v);
        } catch (Exception e) { e.printStackTrace(); }
    }

    // --- HELPERS DE MAPEAMENTO ---

    private Map<Integer, String> loadEquipmentMap(Uri uri) {
        Map<Integer, String> map = new HashMap<>();
        try (Cursor c = requireActivity().getContentResolver().query(uri, new String[]{"id", "name"}, null, null, null)) {
            if (c != null && c.moveToFirst()) {
                do { map.put(c.getInt(0), c.getString(1)); } while (c.moveToNext());
            }
        } catch (Exception e) { e.printStackTrace(); }
        return map;
    }

    private Map<String, Integer> loadReverseEquipmentMap(Uri uri) {
        Map<String, Integer> map = new HashMap<>();
        try (Cursor c = requireActivity().getContentResolver().query(uri, new String[]{"id", "name"}, null, null, null)) {
            if (c != null && c.moveToFirst()) {
                do { map.put(c.getString(1).trim(), c.getInt(0)); } while (c.moveToNext());
            }
        } catch (Exception e) { e.printStackTrace(); }
        return map;
    }

    private void appendExportLine(StringBuilder sb, String label, int id, Map<Integer, String> map) {
        if (id > 0 && map.containsKey(id)) {
            sb.append(label).append(": ").append(map.get(id)).append("\n");
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}