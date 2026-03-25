package com.crystalshard.nightskytoolkit.ui.equipment;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.crystalshard.nightskytoolkit.contentprovider.ObservationLogContentProvider;
import com.crystalshard.nightskytoolkit.database.OLFilterTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentEditFilterBinding;

import java.util.Objects;

public class EditFilterFragment extends Fragment {

    private FragmentEditFilterBinding binding;
    private int equipmentId = 0;

    public EditFilterFragment() {
        // Construtor vazio obrigatório
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentEditFilterBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String[] filterTypes = {"Banda Larga (LPR/UHC)", "Banda Estreita (OIII/H-alpha)", "Planetário/Cor", "Lunar/Densidade Neutra", "Solar", "Outro"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, filterTypes);
        binding.spinnerType.setAdapter(adapter);

        if (getArguments() != null) {
            String idString = getArguments().getString("ID", "0");
            equipmentId = Integer.parseInt(idString);
        }

        if (equipmentId > 0) {
            loadExistingFilter();
        }

        binding.btnSave.setOnClickListener(v -> saveFilter());
    }

    private void loadExistingFilter() {
        Uri fetchUri = Uri.parse(ObservationLogContentProvider.FILTER_FETCH_URI.toString() + equipmentId);

        try (Cursor cursor = requireActivity().getContentResolver().query(fetchUri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {

                binding.editName.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLFilterTable.COLUMN_NAME)));
                binding.editVendor.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLFilterTable.COLUMN_VENDOR)));
                binding.editModel.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLFilterTable.COLUMN_MODEL)));
                binding.editColor.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLFilterTable.COLUMN_FILTERCOLOR)));
                binding.editWratten.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLFilterTable.COLUMN_WRATTEN)));
                binding.editSchott.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLFilterTable.COLUMN_SCHOTT)));
                binding.editNotes.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLFilterTable.COLUMN_NOTES)));

                double diameter = cursor.getDouble(cursor.getColumnIndexOrThrow(OLFilterTable.COLUMN_EYEPIECEDIAMETER));
                if (diameter > 0) binding.editDiameter.setText(String.valueOf(diameter));

                String savedType = cursor.getString(cursor.getColumnIndexOrThrow(OLFilterTable.COLUMN_TYPE));
                setSpinnerSelection(binding.spinnerType, savedType);
            }
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao carregar os dados do Filtro.", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void saveFilter() {
        String name = Objects.requireNonNull(binding.editName.getText()).toString().trim();

        if (name.isEmpty()) {
            binding.editName.setError("O nome é obrigatório.");
            binding.editName.requestFocus();
            return;
        }

        ContentValues values = new ContentValues();
        values.put(OLFilterTable.COLUMN_NAME, name);
        values.put(OLFilterTable.COLUMN_VENDOR, Objects.requireNonNull(binding.editVendor.getText()).toString().trim());
        values.put(OLFilterTable.COLUMN_MODEL, Objects.requireNonNull(binding.editModel.getText()).toString().trim());
        values.put(OLFilterTable.COLUMN_TYPE, binding.spinnerType.getSelectedItem().toString());
        values.put(OLFilterTable.COLUMN_FILTERCOLOR, Objects.requireNonNull(binding.editColor.getText()).toString().trim());
        values.put(OLFilterTable.COLUMN_WRATTEN, Objects.requireNonNull(binding.editWratten.getText()).toString().trim());
        values.put(OLFilterTable.COLUMN_SCHOTT, Objects.requireNonNull(binding.editSchott.getText()).toString().trim());
        values.put(OLFilterTable.COLUMN_NOTES, Objects.requireNonNull(binding.editNotes.getText()).toString().trim());

        values.put(OLFilterTable.COLUMN_EYEPIECEDIAMETER, parseDoubleSafe(Objects.requireNonNull(binding.editDiameter.getText()).toString()));

        try {
            if (equipmentId == 0) {
                requireActivity().getContentResolver().insert(ObservationLogContentProvider.FILTER_ADD_URI, values);
                Toast.makeText(requireContext(), "Filtro guardado!", Toast.LENGTH_SHORT).show();
            } else {
                Uri updateUri = Uri.parse(ObservationLogContentProvider.FILTER_UPDATE_URI.toString() + equipmentId);
                requireActivity().getContentResolver().update(updateUri, values, null, null);
                Toast.makeText(requireContext(), "Filtro atualizado!", Toast.LENGTH_SHORT).show();
            }

            requireActivity().getSupportFragmentManager().popBackStack();

        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao gravar na base de dados.", Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }

    private void setSpinnerSelection(android.widget.Spinner spinner, String value) {
        if (value == null) return;
        ArrayAdapter<String> adapter = (ArrayAdapter<String>) spinner.getAdapter();
        for (int i = 0; i < adapter.getCount(); i++) {
            if (adapter.getItem(i).equals(value)) {
                spinner.setSelection(i);
                break;
            }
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