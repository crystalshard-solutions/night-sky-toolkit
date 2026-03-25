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
import com.crystalshard.nightskytoolkit.database.OLMountTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentEditMountBinding;

import java.util.Objects;

public class EditMountFragment extends Fragment {

    private FragmentEditMountBinding binding;
    private int equipmentId = 0;

    public EditMountFragment() {
        // Construtor vazio obrigatório
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentEditMountBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Prepara Spinner de Tipo de Montagem (Mecânica)
        String[] mountTypes = {"Equatorial Alemã (GEM)", "Alt-Azimutal (Alt-Az)", "Dobsoniana", "Equatorial de Forquilha", "Rastreador de Estrelas (Star Tracker)", "Outra"};
        ArrayAdapter<String> mountAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, mountTypes);
        binding.spinnerMountType.setAdapter(mountAdapter);

        // Prepara Spinner de Tipo de Rastreamento
        String[] trackingTypes = {"Manual", "Motor Único (RA)", "Motores Duplos (RA/Dec)", "GoTo (Computadorizada)", "Push-To", "Nenhum"};
        ArrayAdapter<String> trackingAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, trackingTypes);
        binding.spinnerTrackingType.setAdapter(trackingAdapter);

        if (getArguments() != null) {
            String idString = getArguments().getString("ID", "0");
            equipmentId = Integer.parseInt(idString);
        }

        if (equipmentId > 0) {
            loadExistingMount();
        }

        binding.btnSave.setOnClickListener(v -> saveMount());
    }

    private void loadExistingMount() {
        Uri fetchUri = Uri.parse(ObservationLogContentProvider.MOUNT_FETCH_URI.toString() + equipmentId);

        try (Cursor cursor = requireActivity().getContentResolver().query(fetchUri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {

                binding.editName.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLMountTable.COLUMN_NAME)));
                binding.editVendor.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLMountTable.COLUMN_VENDOR)));
                binding.editModel.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLMountTable.COLUMN_MODEL)));
                binding.editNotes.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLMountTable.COLUMN_NOTES)));

                // Sincroniza os Spinners
                String savedMountType = cursor.getString(cursor.getColumnIndexOrThrow(OLMountTable.COLUMN_MOUNTTYPE));
                setSpinnerSelection(binding.spinnerMountType, savedMountType);

                String savedTrackingType = cursor.getString(cursor.getColumnIndexOrThrow(OLMountTable.COLUMN_TRACKINGTYPE));
                setSpinnerSelection(binding.spinnerTrackingType, savedTrackingType);
            }
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao carregar os dados da Montagem.", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void saveMount() {
        String name = Objects.requireNonNull(binding.editName.getText()).toString().trim();

        if (name.isEmpty()) {
            binding.editName.setError("O nome é obrigatório.");
            binding.editName.requestFocus();
            return;
        }

        ContentValues values = new ContentValues();
        values.put(OLMountTable.COLUMN_NAME, name);
        values.put(OLMountTable.COLUMN_VENDOR, Objects.requireNonNull(binding.editVendor.getText()).toString().trim());
        values.put(OLMountTable.COLUMN_MODEL, Objects.requireNonNull(binding.editModel.getText()).toString().trim());
        values.put(OLMountTable.COLUMN_NOTES, Objects.requireNonNull(binding.editNotes.getText()).toString().trim());

        values.put(OLMountTable.COLUMN_MOUNTTYPE, binding.spinnerMountType.getSelectedItem().toString());
        values.put(OLMountTable.COLUMN_TRACKINGTYPE, binding.spinnerTrackingType.getSelectedItem().toString());

        try {
            if (equipmentId == 0) {
                requireActivity().getContentResolver().insert(ObservationLogContentProvider.MOUNT_ADD_URI, values);
                Toast.makeText(requireContext(), "Montagem salva!", Toast.LENGTH_SHORT).show();
            } else {
                Uri updateUri = Uri.parse(ObservationLogContentProvider.MOUNT_UPDATE_URI.toString() + equipmentId);
                requireActivity().getContentResolver().update(updateUri, values, null, null);
                Toast.makeText(requireContext(), "Montagem atualizada!", Toast.LENGTH_SHORT).show();
            }

            requireActivity().getSupportFragmentManager().popBackStack();

        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao salvar na base de dados.", Toast.LENGTH_LONG).show();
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