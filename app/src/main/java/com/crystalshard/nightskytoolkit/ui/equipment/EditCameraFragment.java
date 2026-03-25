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
import com.crystalshard.nightskytoolkit.database.OLCameraTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentEditCameraBinding;

import java.util.Objects;

public class EditCameraFragment extends Fragment {

    private FragmentEditCameraBinding binding;
    private int equipmentId = 0; // 0 significa "Nova Câmera"

    public EditCameraFragment() {
        // Construtor vazio obrigatório
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentEditCameraBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Define as categorias de câmeras mais comuns na astrofotografia
        String[] cameraTypes = {"CCD Dedicada", "CMOS Dedicada", "DSLR", "Mirrorless", "Planetária / Webcam", "Smartphone", "Outra"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, cameraTypes);
        binding.spinnerType.setAdapter(adapter);

        if (getArguments() != null) {
            String idString = getArguments().getString("ID", "0");
            equipmentId = Integer.parseInt(idString);
        }

        if (equipmentId > 0) {
            loadExistingCamera();
        }

        binding.btnSave.setOnClickListener(v -> saveCamera());
    }

    private void loadExistingCamera() {
        Uri fetchUri = Uri.parse(ObservationLogContentProvider.CAMERA_FETCH_URI.toString() + equipmentId);

        try (Cursor cursor = requireActivity().getContentResolver().query(fetchUri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {

                binding.editName.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLCameraTable.COLUMN_NAME)));
                binding.editVendor.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLCameraTable.COLUMN_VENDOR)));
                binding.editModel.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLCameraTable.COLUMN_MODEL)));
                binding.editNotes.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLCameraTable.COLUMN_NOTES)));

                // Sincroniza o Spinner com o tipo salvo no banco
                String savedType = cursor.getString(cursor.getColumnIndexOrThrow(OLCameraTable.COLUMN_TYPE));
                ArrayAdapter<String> adapter = (ArrayAdapter<String>) binding.spinnerType.getAdapter();
                for (int i = 0; i < adapter.getCount(); i++) {
                    if (adapter.getItem(i).equals(savedType)) {
                        binding.spinnerType.setSelection(i);
                        break;
                    }
                }
            }
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao carregar os dados da Câmera.", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void saveCamera() {
        String name = Objects.requireNonNull(binding.editName.getText()).toString().trim();

        if (name.isEmpty()) {
            binding.editName.setError("O nome é obrigatório.");
            binding.editName.requestFocus();
            return;
        }

        ContentValues values = new ContentValues();
        values.put(OLCameraTable.COLUMN_NAME, name);
        values.put(OLCameraTable.COLUMN_VENDOR, Objects.requireNonNull(binding.editVendor.getText()).toString().trim());
        values.put(OLCameraTable.COLUMN_MODEL, Objects.requireNonNull(binding.editModel.getText()).toString().trim());
        values.put(OLCameraTable.COLUMN_TYPE, binding.spinnerType.getSelectedItem().toString());
        values.put(OLCameraTable.COLUMN_NOTES, Objects.requireNonNull(binding.editNotes.getText()).toString().trim());

        try {
            if (equipmentId == 0) {
                // Modo Insert
                requireActivity().getContentResolver().insert(ObservationLogContentProvider.CAMERA_ADD_URI, values);
                Toast.makeText(requireContext(), "Câmera salva!", Toast.LENGTH_SHORT).show();
            } else {
                // Modo Update
                Uri updateUri = Uri.parse(ObservationLogContentProvider.CAMERA_UPDATE_URI.toString() + equipmentId);
                requireActivity().getContentResolver().update(updateUri, values, null, null);
                Toast.makeText(requireContext(), "Câmera atualizada!", Toast.LENGTH_SHORT).show();
            }

            // Retorna à lista de equipamentos
            requireActivity().getSupportFragmentManager().popBackStack();

        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao salvar no banco de dados.", Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}