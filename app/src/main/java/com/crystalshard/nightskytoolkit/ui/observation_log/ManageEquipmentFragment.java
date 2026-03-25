package com.crystalshard.nightskytoolkit.ui.observation_log;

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

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.ui.equipment.EditBarlowFragment;
import com.crystalshard.nightskytoolkit.ui.equipment.EditCameraFragment;
import com.crystalshard.nightskytoolkit.ui.equipment.EditEyepieceFragment;
import com.crystalshard.nightskytoolkit.ui.equipment.EditFilterFragment;
import com.crystalshard.nightskytoolkit.ui.equipment.EditLocationFragment;
import com.crystalshard.nightskytoolkit.ui.equipment.EditMiscEquipmentFragment;
import com.crystalshard.nightskytoolkit.ui.equipment.EditMountFragment;
import com.crystalshard.nightskytoolkit.ui.equipment.EditTelescopeFragment;
import com.crystalshard.nightskytoolkit.ui.observation_log.GearCategoryAdapter;
import com.crystalshard.nightskytoolkit.contentprovider.ObservationLogContentProvider;
import com.crystalshard.nightskytoolkit.data.EquipmentCategory;
import com.crystalshard.nightskytoolkit.data.EquipmentItem;
import com.crystalshard.nightskytoolkit.database.OLLogItemTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentManageEquipmentBinding;

import java.util.ArrayList;
import java.util.List;

public class ManageEquipmentFragment extends Fragment {

    private FragmentManageEquipmentBinding binding;
    private GearCategoryAdapter adapter;
    private List<EquipmentCategory> categoryList;

    public ManageEquipmentFragment() {
        // Construtor vazio obrigatório
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentManageEquipmentBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.rvCategories.setLayoutManager(new LinearLayoutManager(requireContext()));

        loadAllEquipment();

        // Passamos o Listener (callback) na criação do Adapter
        adapter = new GearCategoryAdapter(requireContext(), categoryList, (itemType, itemId) -> {
            navigateToEditFragment(itemType, itemId);
        });

        binding.rvCategories.setAdapter(adapter);
    }

    // Adicione este novo método que gerencia a transição das telas
    private void navigateToEditFragment(String itemType, int itemId) {
        Fragment targetFragment = null;

        // Mapeia o tipo da coluna para o Fragmento correto que criamos
        switch (itemType) {
            case OLLogItemTable.COLUMN_TELESCOPE:
                targetFragment = new EditTelescopeFragment();
                break;
            case OLLogItemTable.COLUMN_CAMERA:
                targetFragment = new EditCameraFragment();
                break;
            case OLLogItemTable.COLUMN_EYEPIECE:
                targetFragment = new EditEyepieceFragment();
                break;
            case OLLogItemTable.COLUMN_BARLOW:
                targetFragment = new EditBarlowFragment();
                break;
            case OLLogItemTable.COLUMN_FILTER:
                targetFragment = new EditFilterFragment();
                break;
            case OLLogItemTable.COLUMN_MOUNT:
                targetFragment = new EditMountFragment();
                break;
            case OLLogItemTable.COLUMN_LOCATION:
                targetFragment = new EditLocationFragment();
                break;
            case OLLogItemTable.COLUMN_MISCEQUIPMENT:
                targetFragment = new EditMiscEquipmentFragment();
                break;
        }

        if (targetFragment != null) {
            // Prepara a "mochila" com o ID do equipamento (0 para novo, ID real para edição)
            Bundle bundle = new Bundle();
            bundle.putString("ID", String.valueOf(itemId));
            targetFragment.setArguments(bundle);

            // IMPORTANTE: Substitua R.id.fragment_container pelo ID do contêiner da sua MainActivity
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.nav_host_fragment_content_main, targetFragment) // <-- Ajuste o R.id.fragment_container se necessário
                    .addToBackStack(null) // Permite que o botão "Voltar" do Android retorne para a lista
                    .commit();
        }
    }
    /**
     * Mapeia todas as URIs do ContentProvider e constrói a lista principal.
     */
    private void loadAllEquipment() {
        if (categoryList == null) {
            categoryList = new ArrayList<>();
        } else {
            categoryList.clear();
        }

        categoryList.add(loadCategoryData(getString(R.string.telescopes), ObservationLogContentProvider.TELESCOPE_ALL_URI, OLLogItemTable.COLUMN_TELESCOPE));
        categoryList.add(loadCategoryData(getString(R.string.mounts), ObservationLogContentProvider.MOUNT_ALL_URI, OLLogItemTable.COLUMN_MOUNT));
        categoryList.add(loadCategoryData(getString(R.string.eyepieces), ObservationLogContentProvider.EYEPIECE_ALL_URI, OLLogItemTable.COLUMN_EYEPIECE));
        categoryList.add(loadCategoryData(getString(R.string.barlow_lenses), ObservationLogContentProvider.BARLOW_ALL_URI, OLLogItemTable.COLUMN_BARLOW));
        categoryList.add(loadCategoryData(getString(R.string.filters), ObservationLogContentProvider.FILTER_ALL_URI, OLLogItemTable.COLUMN_FILTER));
        categoryList.add(loadCategoryData(getString(R.string.cameras), ObservationLogContentProvider.CAMERA_ALL_URI, OLLogItemTable.COLUMN_CAMERA));
        categoryList.add(loadCategoryData(getString(R.string.misc_equipment), ObservationLogContentProvider.MISCEQUIPMENT_ALL_URI, OLLogItemTable.COLUMN_MISCEQUIPMENT));
        categoryList.add(loadCategoryData(getString(R.string.locations), ObservationLogContentProvider.LOCATION_ALL_URI, OLLogItemTable.COLUMN_LOCATION));
    }

    /**
     * Consulta o ContentProvider para uma URI específica e retorna uma categoria populada.
     */
    private EquipmentCategory loadCategoryData(String title, Uri contentUri, String itemType) {
        List<EquipmentItem> items = new ArrayList<>();
        String[] projection = {"id", "name"};
        Cursor cursor = null;

        try {
            cursor = requireActivity().getContentResolver().query(contentUri, projection, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                int nameIndex = cursor.getColumnIndexOrThrow("name");
                int idIndex = cursor.getColumnIndexOrThrow("id");

                do {
                    String name = cursor.getString(nameIndex);
                    int id = cursor.getInt(idIndex);
                    items.add(new EquipmentItem(id, name, itemType));
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao carregar " + title + ": " + e.getMessage(), Toast.LENGTH_SHORT).show();
        } finally {
            if (cursor != null) {
                cursor.close(); // Previne memory leaks garantindo o fechamento do cursor
            }
        }

        return new EquipmentCategory(title, itemType, items);
    }

    @Override
    public void onResume() {
        super.onResume();
        // Dispara uma atualização silenciosa. Se o usuário editou um telescópio
        // em outra tela e voltou, a lista reflete a mudança imediatamente.
        if (adapter != null) {
            loadAllEquipment();
            adapter.notifyDataSetChanged();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // Evita vazamento de memória do ViewBinding
    }
}