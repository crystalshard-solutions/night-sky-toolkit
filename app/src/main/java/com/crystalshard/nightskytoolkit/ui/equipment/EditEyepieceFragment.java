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
import com.crystalshard.nightskytoolkit.database.OLEyepieceTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentEditEyepieceBinding;

import java.util.Objects;

public class EditEyepieceFragment extends Fragment {

    private FragmentEditEyepieceBinding binding;
    private int equipmentId = 0; // 0 significa "Nova Ocular"

    public EditEyepieceFragment() {
        // Construtor vazio obrigatório
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentEditEyepieceBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Prepara os Spinners
        String[] opticalDesigns = {"Plössl", "Kellner", "Orthoscopic", "Erfle", "Nagler", "Aspheric", "Outro"};
        ArrayAdapter<String> designAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, opticalDesigns);
        binding.spinnerDesignType.setAdapter(designAdapter);

        String[] focalTypes = {"Fixo", "Zoom"};
        ArrayAdapter<String> focalAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, focalTypes);
        binding.spinnerFocalType.setAdapter(focalAdapter);

        if (getArguments() != null) {
            String idString = getArguments().getString("ID", "0");
            equipmentId = Integer.parseInt(idString);
        }

        if (equipmentId > 0) {
            loadExistingEyepiece();
        }

        binding.btnSave.setOnClickListener(v -> saveEyepiece());
    }

    private void loadExistingEyepiece() {
        Uri fetchUri = Uri.parse(ObservationLogContentProvider.EYEPIECE_FETCH_URI.toString() + equipmentId);

        try (Cursor cursor = requireActivity().getContentResolver().query(fetchUri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {

                binding.editName.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLEyepieceTable.COLUMN_NAME)));
                binding.editVendor.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLEyepieceTable.COLUMN_VENDOR)));
                binding.editModel.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLEyepieceTable.COLUMN_MODEL)));
                binding.editNotes.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLEyepieceTable.COLUMN_NOTES)));

                // Numéricos
                double focalLength = cursor.getDouble(cursor.getColumnIndexOrThrow(OLEyepieceTable.COLUMN_FOCALLENGTH));
                if (focalLength > 0) binding.editFocalLength.setText(String.valueOf(focalLength));

                double maxFocalLength = cursor.getDouble(cursor.getColumnIndexOrThrow(OLEyepieceTable.COLUMN_MAXFOCALLENGTH));
                if (maxFocalLength > 0) binding.editMaxFocalLength.setText(String.valueOf(maxFocalLength));

                double afov = cursor.getDouble(cursor.getColumnIndexOrThrow(OLEyepieceTable.COLUMN_FIELDOFVIEW));
                if (afov > 0) binding.editAFOV.setText(String.valueOf(afov));

                double diameter = cursor.getDouble(cursor.getColumnIndexOrThrow(OLEyepieceTable.COLUMN_DIAMETER));
                if (diameter > 0) binding.editDiameter.setText(String.valueOf(diameter));

                // Spinners
                String savedDesign = cursor.getString(cursor.getColumnIndexOrThrow(OLEyepieceTable.COLUMN_TYPE));
                setSpinnerSelection(binding.spinnerDesignType, savedDesign);

                String savedFocalType = cursor.getString(cursor.getColumnIndexOrThrow(OLEyepieceTable.COLUMN_FOCALTYPE));
                setSpinnerSelection(binding.spinnerFocalType, savedFocalType);
            }
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao carregar a Ocular.", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void saveEyepiece() {
        String name = Objects.requireNonNull(binding.editName.getText()).toString().trim();

        if (name.isEmpty()) {
            binding.editName.setError("O nome é obrigatório.");
            binding.editName.requestFocus();
            return;
        }

        ContentValues values = new ContentValues();
        values.put(OLEyepieceTable.COLUMN_NAME, name);
        values.put(OLEyepieceTable.COLUMN_VENDOR, Objects.requireNonNull(binding.editVendor.getText()).toString().trim());
        values.put(OLEyepieceTable.COLUMN_MODEL, Objects.requireNonNull(binding.editModel.getText()).toString().trim());
        values.put(OLEyepieceTable.COLUMN_NOTES, Objects.requireNonNull(binding.editNotes.getText()).toString().trim());

        values.put(OLEyepieceTable.COLUMN_TYPE, binding.spinnerDesignType.getSelectedItem().toString());
        values.put(OLEyepieceTable.COLUMN_FOCALTYPE, binding.spinnerFocalType.getSelectedItem().toString());

        values.put(OLEyepieceTable.COLUMN_FOCALLENGTH, parseDoubleSafe(Objects.requireNonNull(binding.editFocalLength.getText()).toString()));
        values.put(OLEyepieceTable.COLUMN_MAXFOCALLENGTH, parseDoubleSafe(Objects.requireNonNull(binding.editMaxFocalLength.getText()).toString()));
        values.put(OLEyepieceTable.COLUMN_FIELDOFVIEW, parseDoubleSafe(Objects.requireNonNull(binding.editAFOV.getText()).toString()));
        values.put(OLEyepieceTable.COLUMN_DIAMETER, parseDoubleSafe(Objects.requireNonNull(binding.editDiameter.getText()).toString()));

        try {
            if (equipmentId == 0) {
                requireActivity().getContentResolver().insert(ObservationLogContentProvider.EYEPIECE_ADD_URI, values);
                Toast.makeText(requireContext(), "Ocular salva!", Toast.LENGTH_SHORT).show();
            } else {
                Uri updateUri = Uri.parse(ObservationLogContentProvider.EYEPIECE_UPDATE_URI.toString() + equipmentId);
                requireActivity().getContentResolver().update(updateUri, values, null, null);
                Toast.makeText(requireContext(), "Ocular atualizada!", Toast.LENGTH_SHORT).show();
            }

            requireActivity().getSupportFragmentManager().popBackStack();

        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao salvar no banco de dados.", Toast.LENGTH_LONG).show();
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