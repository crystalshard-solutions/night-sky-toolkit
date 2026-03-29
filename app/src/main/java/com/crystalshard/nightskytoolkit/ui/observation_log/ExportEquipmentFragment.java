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

import com.crystalshard.nightskytoolkit.contentprovider.ObservationLogContentProvider;
import com.crystalshard.nightskytoolkit.database.OLLogItemTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentExportEquipmentBinding;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class ExportEquipmentFragment extends Fragment {

    private FragmentExportEquipmentBinding binding;
    private String exportContent = "";

    private final ActivityResultLauncher<String> createDocumentLauncher =
            registerForActivityResult(new ActivityResultContracts.CreateDocument("text/plain"), uri -> {
                if (uri != null) writeFile(uri);
            });

    private final ActivityResultLauncher<String[]> openDocumentLauncher =
            registerForActivityResult(new ActivityResultContracts.OpenDocument(), uri -> {
                if (uri != null) readFile(uri);
            });

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentExportEquipmentBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.btnExport.setOnClickListener(v -> prepareExport());
        binding.btnImport.setOnClickListener(v -> openDocumentLauncher.launch(new String[]{"text/plain"}));
    }

    private void prepareExport() {
        StringBuilder sb = new StringBuilder();
        sb.append("NIGHT SKY TOOLKIT - EQUIPMENT BACKUP\n");
        sb.append("====================================\n\n");

        // Exportamos cada categoria sequencialmente
        exportCategory(sb, "[TELESCOPES]", ObservationLogContentProvider.TELESCOPE_ALL_URI);
        exportCategory(sb, "[MOUNTS]", ObservationLogContentProvider.MOUNT_ALL_URI);
        exportCategory(sb, "[EYEPIECES]", ObservationLogContentProvider.EYEPIECE_ALL_URI);
        exportCategory(sb, "[BARLOWS]", ObservationLogContentProvider.BARLOW_ALL_URI);
        exportCategory(sb, "[FILTERS]", ObservationLogContentProvider.FILTER_ALL_URI);
        exportCategory(sb, "[CAMERAS]", ObservationLogContentProvider.CAMERA_ALL_URI);
        exportCategory(sb, "[MISC]", ObservationLogContentProvider.MISCEQUIPMENT_ALL_URI);
        exportCategory(sb, "[LOCATIONS]", ObservationLogContentProvider.LOCATION_ALL_URI);

        exportContent = sb.toString();
        createDocumentLauncher.launch("equipment_backup_" + System.currentTimeMillis() + ".txt");
    }

    private void exportCategory(StringBuilder sb, String header, Uri uri) {
        try (Cursor c = requireActivity().getContentResolver().query(uri, null, null, null, null)) {
            if (c != null && c.moveToFirst()) {
                sb.append(header).append("\n");
                String[] cols = c.getColumnNames();
                do {
                    for (String col : cols) {
                        if (col.equalsIgnoreCase("id")) continue; // Não exportamos o ID original para evitar conflitos na re-importação
                        String val = c.getString(c.getColumnIndexOrThrow(col));
                        if (val != null) {
                            sb.append(col).append(": ").append(val).append("\n");
                        }
                    }
                    sb.append("---\n"); // Separador de itens
                } while (c.moveToNext());
                sb.append("\n");
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void readFile(Uri uri) {
        try (InputStream is = requireActivity().getContentResolver().openInputStream(uri);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {

            String line;
            String currentSection = "";
            ContentValues values = new ContentValues();
            int totalImported = 0;
            boolean isValid = false;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                if (line.contains("NIGHT SKY TOOLKIT - EQUIPMENT BACKUP")) {
                    isValid = true;
                    continue;
                }

                // Detecta mudança de seção
                if (line.startsWith("[")) {
                    currentSection = line;
                    continue;
                }

                // Detecta fim de um item e salva
                if (line.equals("---")) {
                    if (values.size() > 0 && !currentSection.isEmpty()) {
                        saveItem(currentSection, values);
                        values = new ContentValues();
                        totalImported++;
                    }
                    continue;
                }

                // Processa chave: valor
                if (line.contains(": ")) {
                    String[] parts = line.split(": ", 2);
                    if (parts.length == 2) {
                        values.put(parts[0].trim(), parts[1].trim());
                    }
                }
            }

            if (isValid) {
                Toast.makeText(getContext(), totalImported + " items imported successfully!", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(getContext(), "Invalid equipment file!", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            Toast.makeText(getContext(), "Error importing equipment.", Toast.LENGTH_SHORT).show();
        }
    }

    private void saveItem(String section, ContentValues v) {
        Uri uri = null;
        switch (section) {
            case "[TELESCOPES]": uri = ObservationLogContentProvider.TELESCOPE_ADD_URI; break;
            case "[MOUNTS]": uri = ObservationLogContentProvider.MOUNT_ADD_URI; break;
            case "[EYEPIECES]": uri = ObservationLogContentProvider.EYEPIECE_ADD_URI; break;
            case "[BARLOWS]": uri = ObservationLogContentProvider.BARLOW_ADD_URI; break;
            case "[FILTERS]": uri = ObservationLogContentProvider.FILTER_ADD_URI; break;
            case "[CAMERAS]": uri = ObservationLogContentProvider.CAMERA_ADD_URI; break;
            case "[MISC]": uri = ObservationLogContentProvider.MISCEQUIPMENT_ADD_URI; break;
            case "[LOCATIONS]": uri = ObservationLogContentProvider.LOCATION_ADD_URI; break;
        }
        if (uri != null) {
            try {
                requireActivity().getContentResolver().insert(uri, v);
            } catch (Exception e) { e.printStackTrace(); }
        }
    }

    private void writeFile(Uri uri) {
        try (OutputStream os = requireActivity().getContentResolver().openOutputStream(uri)) {
            if (os != null) {
                os.write(exportContent.getBytes(StandardCharsets.UTF_8));
                Toast.makeText(getContext(), "Backup saved!", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}