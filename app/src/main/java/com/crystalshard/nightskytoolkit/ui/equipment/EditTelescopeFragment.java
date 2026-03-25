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

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.ObservationLogContentProvider;
import com.crystalshard.nightskytoolkit.database.OLTelescopeTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentEditTelescopeBinding;

public class EditTelescopeFragment extends Fragment {

    private FragmentEditTelescopeBinding binding;
    private int equipmentId = 0; // 0 significa "Novo Equipamento"

    public EditTelescopeFragment() {}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentEditTelescopeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Configura as opções do Spinner (Refrator, Refletor, etc.)
        // Você pode substituir este array por um resource <string-array> no strings.xml
        String[] opticalTypes = {"Refrator", "Refletor Newtoniano", "Catadióptrico (SCT/Maksutov)", "Outro"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, opticalTypes);
        binding.spinnerType.setAdapter(adapter);

        // Verifica se recebemos um ID para edição
        if (getArguments() != null) {
            String idString = getArguments().getString("ID", "0");
            equipmentId = Integer.parseInt(idString);
        }

        if (equipmentId > 0) {
            loadExistingTelescope();
        }

        binding.btnSave.setOnClickListener(v -> saveTelescope());
    }

    private void loadExistingTelescope() {
        Uri fetchUri = Uri.parse(ObservationLogContentProvider.TELESCOPE_FETCH_URI.toString() + equipmentId);

        try (Cursor cursor = requireActivity().getContentResolver().query(fetchUri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {

                binding.editName.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLTelescopeTable.COLUMN_NAME)));
                binding.editVendor.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLTelescopeTable.COLUMN_VENDOR)));
                binding.editModel.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLTelescopeTable.COLUMN_MODEL)));

                // Trata números (Abertura, Distância Focal, Ocular)
                double aperture = cursor.getDouble(cursor.getColumnIndexOrThrow(OLTelescopeTable.COLUMN_APERTURE));
                if (aperture > 0) binding.editAperture.setText(String.valueOf(aperture));

                double focalLength = cursor.getDouble(cursor.getColumnIndexOrThrow(OLTelescopeTable.COLUMN_FOCALLENGTH));
                if (focalLength > 0) binding.editFocalLength.setText(String.valueOf(focalLength));

                double epDiameter = cursor.getDouble(cursor.getColumnIndexOrThrow(OLTelescopeTable.COLUMN_EYEPIECEDIAMETER));
                if (epDiameter > 0) binding.editEyepieceDiameter.setText(String.valueOf(epDiameter));

                binding.editNotes.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLTelescopeTable.COLUMN_NOTES)));

                // Define o valor do Spinner com base no texto salvo
                String savedType = cursor.getString(cursor.getColumnIndexOrThrow(OLTelescopeTable.COLUMN_TYPE));
                ArrayAdapter<String> adapter = (ArrayAdapter<String>) binding.spinnerType.getAdapter();
                for (int i = 0; i < adapter.getCount(); i++) {
                    if (adapter.getItem(i).equals(savedType)) {
                        binding.spinnerType.setSelection(i);
                        break;
                    }
                }
            }
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao carregar os dados.", Toast.LENGTH_SHORT).show();
        }
    }

    private void saveTelescope() {
        String name = binding.editName.getText().toString().trim();

        // Validação mínima de sanidade
        if (name.isEmpty()) {
            binding.editName.setError("O nome é obrigatório.");
            binding.editName.requestFocus();
            return;
        }

        ContentValues values = new ContentValues();
        values.put(OLTelescopeTable.COLUMN_NAME, name);
        values.put(OLTelescopeTable.COLUMN_VENDOR, binding.editVendor.getText().toString().trim());
        values.put(OLTelescopeTable.COLUMN_MODEL, binding.editModel.getText().toString().trim());
        values.put(OLTelescopeTable.COLUMN_TYPE, binding.spinnerType.getSelectedItem().toString());
        values.put(OLTelescopeTable.COLUMN_NOTES, binding.editNotes.getText().toString().trim());

        // Converte os textos para Double de forma segura. Se estiver vazio, salva 0.0
        values.put(OLTelescopeTable.COLUMN_APERTURE, parseDoubleSafe(binding.editAperture.getText().toString()));
        values.put(OLTelescopeTable.COLUMN_FOCALLENGTH, parseDoubleSafe(binding.editFocalLength.getText().toString()));
        values.put(OLTelescopeTable.COLUMN_EYEPIECEDIAMETER, parseDoubleSafe(binding.editEyepieceDiameter.getText().toString()));

        // Os campos do app antigo que optamos por não poluir a interface, definimos com valores padrão
        values.put(OLTelescopeTable.COLUMN_ISFIXEDMAG, 0);
        values.put(OLTelescopeTable.COLUMN_FIXEDMAGNIFICATION, 0.0);
        values.put(OLTelescopeTable.COLUMN_FIXEDFIELDOFVIEW, 0.0);

        try {
            if (equipmentId == 0) {
                // Modo de Criação (Insert)
                requireActivity().getContentResolver().insert(ObservationLogContentProvider.TELESCOPE_ADD_URI, values);
                Toast.makeText(requireContext(), "Telescópio salvo!", Toast.LENGTH_SHORT).show();
            } else {
                // Modo de Edição (Update)
                Uri updateUri = Uri.parse(ObservationLogContentProvider.TELESCOPE_UPDATE_URI.toString() + equipmentId);
                requireActivity().getContentResolver().update(updateUri, values, null, null);
                Toast.makeText(requireContext(), "Telescópio atualizado!", Toast.LENGTH_SHORT).show();
            }

            // Fecha a tela e volta para a lista
            requireActivity().getSupportFragmentManager().popBackStack();

        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao salvar no banco de dados.", Toast.LENGTH_LONG).show();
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