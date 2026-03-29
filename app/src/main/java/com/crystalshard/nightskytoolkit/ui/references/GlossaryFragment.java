package com.crystalshard.nightskytoolkit.ui.references;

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
import androidx.recyclerview.widget.LinearLayoutManager;

import com.crystalshard.nightskytoolkit.contentprovider.GlossaryContentProvider;
import com.crystalshard.nightskytoolkit.data.GlossaryItem;
import com.crystalshard.nightskytoolkit.database.GlossaryTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentGlossaryBinding;
import com.crystalshard.utils.Utility;

import java.util.ArrayList;
import java.util.List;

public class GlossaryFragment extends Fragment {

    private FragmentGlossaryBinding binding;
    private GlossaryAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentGlossaryBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        loadGlossaryData();
    }

    private void loadGlossaryData() {
        List<Object> flattenedData = new ArrayList<>();

        // Lógica de Alfabeto: Substituindo o suporte ao Russo pelo foco em Português/Inglês
        String lang = Utility.GetLanguage(requireContext());
        String alphabet;

        if (lang.startsWith("pt")) {
            // Alfabeto Latino completo usado no Brasil/Portugal
            alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        } else {
            // Default para Inglês ou outros idiomas latinos
            alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        }

        String[] projection = {"name", GlossaryTable.COLUMN_ENTRY};

        // Iteração sobre o alfabeto escolhido
        int length = alphabet.length();
        int offset = 0;
        while (offset < length) {
            int codepoint = alphabet.codePointAt(offset);
            String letter = new String(Character.toChars(codepoint));
            offset += Character.charCount(codepoint);

            Uri uri = Uri.parse(GlossaryContentProvider.SEARCH_URI + letter);

            try (Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null)) {

                if (cursor != null && cursor.moveToFirst()) {
                    // Adicionamos a Letra (String) como cabeçalho se houver dados
                    flattenedData.add(letter);

                    do {
                        String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                        String entry = cursor.getString(cursor.getColumnIndexOrThrow(GlossaryTable.COLUMN_ENTRY));

                        // Adicionamos o objeto do termo técnico
                        flattenedData.add(new GlossaryItem(name, entry));
                    } while (cursor.moveToNext());
                }
            } catch (Exception e) {
                Toast.makeText(getContext(), "Erro ao processar letra: " + letter, Toast.LENGTH_SHORT).show();
            }
        }

        // Inicializa o adapter com a lista "achatada" (Letras + Itens)
        adapter = new GlossaryAdapter(flattenedData);
        binding.recyclerView.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}