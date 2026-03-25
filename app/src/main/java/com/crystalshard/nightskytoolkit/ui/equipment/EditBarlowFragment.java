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
import com.crystalshard.nightskytoolkit.database.OLBarlowTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentEditBarlowBinding;

import java.util.Objects;

public class EditBarlowFragment extends Fragment {

    private FragmentEditBarlowBinding binding;
    private int equipmentId = 0; // 0 significa "Nova Barlow"

    public EditBarlowFragment() {
        // Construtor vazio obrigatório
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentEditBarlowBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Verifica se recebemos um ID para edição nos argumentos
        if (getArguments() != null) {
            String idString = getArguments().getString("ID", "0");
            equipmentId = Integer.parseInt(idString);
        }

        // Se o ID for maior que zero, carregamos os dados existentes do banco
        if (equipmentId > 0) {
            loadExistingBarlow();
        }

        // Configura o clique do botão Salvar
        binding.btnSave.setOnClickListener(v -> saveBarlow());
    }

    /**
     * Consulta o ContentProvider para buscar os dados da Barlow atual.
     */
    private void loadExistingBarlow() {
        // Constrói a URI de busca: content://.../barlowfetch/ID
        Uri fetchUri = Uri.parse(ObservationLogContentProvider.BARLOW_FETCH_URI.toString() + equipmentId);

        try (Cursor cursor = requireActivity().getContentResolver().query(fetchUri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {

                // Preenche os campos de texto básicos
                binding.editName.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLBarlowTable.COLUMN_NAME)));
                binding.editVendor.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLBarlowTable.COLUMN_VENDOR)));
                binding.editModel.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLBarlowTable.COLUMN_MODEL)));

                // Trata os números de ponto flutuante de forma segura (Abertura, Distância Focal, Ocular)
                // Não mostramos "0.0" se o campo estiver vazio no banco.
                double magnification = cursor.getDouble(cursor.getColumnIndexOrThrow(OLBarlowTable.COLUMN_MAGNIFICATION));
                if (magnification > 0) binding.editMagnification.setText(String.valueOf(magnification));

                double diameter = cursor.getDouble(cursor.getColumnIndexOrThrow(OLBarlowTable.COLUMN_DIAMETER));
                if (diameter > 0) binding.editDiameter.setText(String.valueOf(diameter));

                binding.editNotes.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLBarlowTable.COLUMN_NOTES)));
            }
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao carregar os dados da Barlow.", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    /**
     * Coleta os dados do formulário, valida e salva no banco de dados.
     */
    private void saveBarlow() {
        String name = Objects.requireNonNull(binding.editName.getText()).toString().trim();

        // Validação Mínima: O nome identificador é obrigatório para salvar
        if (name.isEmpty()) {
            binding.editName.setError("O nome é obrigatório.");
            binding.editName.requestFocus();
            return;
        }

        ContentValues values = new ContentValues();
        values.put(OLBarlowTable.COLUMN_NAME, name);
        values.put(OLBarlowTable.COLUMN_VENDOR, Objects.requireNonNull(binding.editVendor.getText()).toString().trim());
        values.put(OLBarlowTable.COLUMN_MODEL, Objects.requireNonNull(binding.editModel.getText()).toString().trim());
        values.put(OLBarlowTable.COLUMN_NOTES, Objects.requireNonNull(binding.editNotes.getText()).toString().trim());

        // Converte os textos numéricos para Double de forma segura usando o helper
        values.put(OLBarlowTable.COLUMN_MAGNIFICATION, parseDoubleSafe(Objects.requireNonNull(binding.editMagnification.getText()).toString()));
        values.put(OLBarlowTable.COLUMN_DIAMETER, parseDoubleSafe(Objects.requireNonNull(binding.editDiameter.getText()).toString()));

        try {
            if (equipmentId == 0) {
                // Modo de Criação (Insert)
                requireActivity().getContentResolver().insert(ObservationLogContentProvider.BARLOW_ADD_URI, values);
                Toast.makeText(requireContext(), "Lente Barlow salva!", Toast.LENGTH_SHORT).show();
            } else {
                // Modo de Edição (Update)
                // Constrói a URI de atualização: content://.../barlowupdate/ID
                Uri updateUri = Uri.parse(ObservationLogContentProvider.BARLOW_UPDATE_URI.toString() + equipmentId);
                requireActivity().getContentResolver().update(updateUri, values, null, null);
                Toast.makeText(requireContext(), "Lente Barlow atualizada!", Toast.LENGTH_SHORT).show();
            }

            // Fecha a tela atual e volta para o inventário (popBackStack)
            requireActivity().getSupportFragmentManager().popBackStack();

        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro fatal ao salvar no banco de dados.", Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }

    /**
     * Helper para converter String em Double sem travar o app se o texto estiver vazio ou inválido.
     */
    private double parseDoubleSafe(String val) {
        if (val == null || val.trim().isEmpty()) return 0.0;
        try {
            return Double.parseDouble(val.trim());
        } catch (NumberFormatException e) {
            return 0.0; // Retorna 0.0 se o usuário digitou texto inválido
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // Evita vazamento de memória do ViewBinding
    }
}