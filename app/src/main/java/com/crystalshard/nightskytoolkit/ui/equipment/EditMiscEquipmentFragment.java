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
import com.crystalshard.nightskytoolkit.database.OLMiscEquipmentTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentEditMiscEquipmentBinding;

import java.util.Objects;

public class EditMiscEquipmentFragment extends Fragment {

    private FragmentEditMiscEquipmentBinding binding;
    private int equipmentId = 0;

    public EditMiscEquipmentFragment() {
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentEditMiscEquipmentBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String[] equipmentTypes = {
                "Alimentação (Bateria/Fonte)",
                "Aquecedor de Orvalho (Dew Heater)",
                "Focalizador Eletrônico",
                "Luneta Guia (Guide Scope)",
                "Guia Fora de Eixo (OAG)",
                "Redutor/Aplanador Focal",
                "Laser/Buscadora",
                "Outro"
        };
        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, equipmentTypes);
        binding.spinnerEquipmentType.setAdapter(typeAdapter);

        if (getArguments() != null) {
            String idString = getArguments().getString("ID", "0");
            equipmentId = Integer.parseInt(idString);
        }

        if (equipmentId > 0) {
            loadExistingEquipment();
        }

        binding.btnSave.setOnClickListener(v -> saveEquipment());
    }

    private void loadExistingEquipment() {
        Uri fetchUri = Uri.parse(ObservationLogContentProvider.MISCEQUIPMENT_FETCH_URI.toString() + equipmentId);

        try (Cursor cursor = requireActivity().getContentResolver().query(fetchUri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {

                binding.editName.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLMiscEquipmentTable.COLUMN_NAME)));
                binding.editVendor.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLMiscEquipmentTable.COLUMN_VENDOR)));
                binding.editModel.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLMiscEquipmentTable.COLUMN_MODEL)));
                binding.editNotes.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLMiscEquipmentTable.COLUMN_NOTES)));

                String savedType = cursor.getString(cursor.getColumnIndexOrThrow(OLMiscEquipmentTable.COLUMN_EQUIPMENTTYPE));
                setSpinnerSelection(binding.spinnerEquipmentType, savedType);
            }
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao carregar os dados do acessório.", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void saveEquipment() {
        String name = Objects.requireNonNull(binding.editName.getText()).toString().trim();

        if (name.isEmpty()) {
            binding.editName.setError("O nome é obrigatório.");
            binding.editName.requestFocus();
            return;
        }

        ContentValues values = new ContentValues();
        values.put(OLMiscEquipmentTable.COLUMN_NAME, name);
        values.put(OLMiscEquipmentTable.COLUMN_VENDOR, Objects.requireNonNull(binding.editVendor.getText()).toString().trim());
        values.put(OLMiscEquipmentTable.COLUMN_MODEL, Objects.requireNonNull(binding.editModel.getText()).toString().trim());
        values.put(OLMiscEquipmentTable.COLUMN_EQUIPMENTTYPE, binding.spinnerEquipmentType.getSelectedItem().toString());
        values.put(OLMiscEquipmentTable.COLUMN_NOTES, Objects.requireNonNull(binding.editNotes.getText()).toString().trim());

        try {
            if (equipmentId == 0) {
                requireActivity().getContentResolver().insert(ObservationLogContentProvider.MISCEQUIPMENT_ADD_URI, values);
                Toast.makeText(requireContext(), "Acessório salvo!", Toast.LENGTH_SHORT).show();
            } else {
                Uri updateUri = Uri.parse(ObservationLogContentProvider.MISCEQUIPMENT_UPDATE_URI.toString() + equipmentId);
                requireActivity().getContentResolver().update(updateUri, values, null, null);
                Toast.makeText(requireContext(), "Acessório atualizado!", Toast.LENGTH_SHORT).show();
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

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}