package com.crystalshard.nightskytoolkit.ui.equipment;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.crystalshard.nightskytoolkit.contentprovider.ObservationLogContentProvider;
import com.crystalshard.nightskytoolkit.database.OLLocationTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentEditLocationBinding;

import java.util.Objects;

public class EditLocationFragment extends Fragment {

    private FragmentEditLocationBinding binding;
    private int locationId = 0;

    public EditLocationFragment() {
        // Construtor vazio obrigatório
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentEditLocationBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            String idString = getArguments().getString("ID", "0");
            locationId = Integer.parseInt(idString);
        }

        if (locationId > 0) {
            loadExistingLocation();
        }

        binding.btnSave.setOnClickListener(v -> saveLocation());
    }

    private void loadExistingLocation() {
        Uri fetchUri = Uri.parse(ObservationLogContentProvider.LOCATION_FETCH_URI.toString() + locationId);

        try (Cursor cursor = requireActivity().getContentResolver().query(fetchUri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {

                binding.editName.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLLocationTable.COLUMN_NAME)));
                binding.editNotes.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLLocationTable.COLUMN_NOTES)));

                // Coordenadas podem ser negativas ou zero (quebradas)
                double latitude = cursor.getDouble(cursor.getColumnIndexOrThrow(OLLocationTable.COLUMN_LATITUDE));
                binding.editLatitude.setText(String.valueOf(latitude));

                double longitude = cursor.getDouble(cursor.getColumnIndexOrThrow(OLLocationTable.COLUMN_LONGITUDE));
                binding.editLongitude.setText(String.valueOf(longitude));

                double altitude = cursor.getDouble(cursor.getColumnIndexOrThrow(OLLocationTable.COLUMN_ALTITUDE));
                binding.editAltitude.setText(String.valueOf(altitude));
            }
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao carregar os dados do Local.", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void saveLocation() {
        String name = Objects.requireNonNull(binding.editName.getText()).toString().trim();

        if (name.isEmpty()) {
            binding.editName.setError("O nome é obrigatório.");
            binding.editName.requestFocus();
            return;
        }

        ContentValues values = new ContentValues();
        values.put(OLLocationTable.COLUMN_NAME, name);
        values.put(OLLocationTable.COLUMN_NOTES, Objects.requireNonNull(binding.editNotes.getText()).toString().trim());

        // Atribui as coordenadas validadas
        values.put(OLLocationTable.COLUMN_LATITUDE, parseDoubleSafe(Objects.requireNonNull(binding.editLatitude.getText()).toString()));
        values.put(OLLocationTable.COLUMN_LONGITUDE, parseDoubleSafe(Objects.requireNonNull(binding.editLongitude.getText()).toString()));
        values.put(OLLocationTable.COLUMN_ALTITUDE, parseDoubleSafe(Objects.requireNonNull(binding.editAltitude.getText()).toString()));

        try {
            if (locationId == 0) {
                requireActivity().getContentResolver().insert(ObservationLogContentProvider.LOCATION_ADD_URI, values);
                Toast.makeText(requireContext(), "Local salvo!", Toast.LENGTH_SHORT).show();
            } else {
                Uri updateUri = Uri.parse(ObservationLogContentProvider.LOCATION_UPDATE_URI.toString() + locationId);
                requireActivity().getContentResolver().update(updateUri, values, null, null);
                Toast.makeText(requireContext(), "Local atualizado!", Toast.LENGTH_SHORT).show();
            }

            requireActivity().getSupportFragmentManager().popBackStack();

        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao salvar na base de dados.", Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }

    private double parseDoubleSafe(String val) {
        if (val == null || val.trim().isEmpty()) return 0.0;
        try {
            return Double.parseDouble(val.trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}