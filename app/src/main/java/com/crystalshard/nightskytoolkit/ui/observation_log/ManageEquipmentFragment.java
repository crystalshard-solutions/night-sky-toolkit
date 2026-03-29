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
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.ObservationLogContentProvider;
import com.crystalshard.nightskytoolkit.data.EquipmentCategory;
import com.crystalshard.nightskytoolkit.data.EquipmentItem;
import com.crystalshard.nightskytoolkit.database.OLLogItemTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentManageEquipmentBinding;
import com.crystalshard.nightskytoolkit.ui.equipment.EditBarlowFragment;
import com.crystalshard.nightskytoolkit.ui.equipment.EditCameraFragment;
import com.crystalshard.nightskytoolkit.ui.equipment.EditEyepieceFragment;
import com.crystalshard.nightskytoolkit.ui.equipment.EditFilterFragment;
import com.crystalshard.nightskytoolkit.ui.equipment.EditLocationFragment;
import com.crystalshard.nightskytoolkit.ui.equipment.EditMiscEquipmentFragment;
import com.crystalshard.nightskytoolkit.ui.equipment.EditMountFragment;
import com.crystalshard.nightskytoolkit.ui.equipment.EditTelescopeFragment;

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
        refreshData();
    }

    /**
     * Centraliza a carga de dados e a inicialização do Adapter.
     */
    private void refreshData() {
        loadAllEquipment();

        adapter = new GearCategoryAdapter(requireContext(), categoryList, new GearCategoryAdapter.OnGearItemClickListener() {
            @Override
            public void onGearItemClick(String itemType, int itemId) {
                navigateToEditFragment(itemType, itemId);
            }

            @Override
            public void onGearItemDelete(String itemType, int itemId, String itemName) {
                checkDependenciesAndDelete(itemType, itemId, itemName);
            }
        });

        binding.rvCategories.setAdapter(adapter);
    }

    /**
     * Verifica no ContentProvider se o item está sendo usado em alguma observação.
     */
    private void checkDependenciesAndDelete(String itemType, int itemId, String itemName) {
        Uri countUri = getLogCountUri(itemType, itemId);

        try (Cursor cursor = requireActivity().getContentResolver().query(countUri, null, null, null, null)) {
            int usageCount = (cursor != null) ? cursor.getCount() : 0;

            if (usageCount > 0) {
                showInUseWarning(itemName, usageCount);
            } else {
                showDeleteConfirmation(itemType, itemId, itemName);
            }
        } catch (Exception e) {
            Toast.makeText(getContext(), "Erro ao validar exclusão.", Toast.LENGTH_SHORT).show();
        }
    }

    private void showInUseWarning(String itemName, int count) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Item em uso")
                .setMessage("'" + itemName + "' está vinculado a " + count + " observações. Apague as observações do diário antes de remover este equipamento.")
                .setPositiveButton("Entendido", null)
                .show();
    }

    private void showDeleteConfirmation(String itemType, int itemId, String itemName) {
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.delete)
                .setMessage(getString(R.string.sure_want_delete) + " " + itemName + "?")
                .setPositiveButton(R.string.delete, (dialog, which) -> {
                    Uri deleteUri = getDeleteUri(itemType, itemId);
                    int rows = requireActivity().getContentResolver().delete(deleteUri, null, null);
                    if (rows > 0) {
                        Toast.makeText(getContext(), getString(R.string.deleted) + " " + itemName, Toast.LENGTH_SHORT).show();
                        refreshData();
                    }
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void navigateToEditFragment(String itemType, int itemId) {
        Fragment targetFragment = null;

        switch (itemType) {
            case OLLogItemTable.COLUMN_TELESCOPE: targetFragment = new EditTelescopeFragment(); break;
            case OLLogItemTable.COLUMN_CAMERA: targetFragment = new EditCameraFragment(); break;
            case OLLogItemTable.COLUMN_EYEPIECE: targetFragment = new EditEyepieceFragment(); break;
            case OLLogItemTable.COLUMN_BARLOW: targetFragment = new EditBarlowFragment(); break;
            case OLLogItemTable.COLUMN_FILTER: targetFragment = new EditFilterFragment(); break;
            case OLLogItemTable.COLUMN_MOUNT: targetFragment = new EditMountFragment(); break;
            case OLLogItemTable.COLUMN_LOCATION: targetFragment = new EditLocationFragment(); break;
            case OLLogItemTable.COLUMN_MISCEQUIPMENT: targetFragment = new EditMiscEquipmentFragment(); break;
        }

        if (targetFragment != null) {
            Bundle bundle = new Bundle();
            bundle.putString("ID", String.valueOf(itemId));
            targetFragment.setArguments(bundle);

            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.nav_host_fragment_content_main, targetFragment)
                    .addToBackStack(null)
                    .commit();
        }
    }

    private void loadAllEquipment() {
        if (categoryList == null) categoryList = new ArrayList<>();
        else categoryList.clear();

        categoryList.add(loadCategoryData(getString(R.string.telescopes), ObservationLogContentProvider.TELESCOPE_ALL_URI, OLLogItemTable.COLUMN_TELESCOPE));
        categoryList.add(loadCategoryData(getString(R.string.mounts), ObservationLogContentProvider.MOUNT_ALL_URI, OLLogItemTable.COLUMN_MOUNT));
        categoryList.add(loadCategoryData(getString(R.string.eyepieces), ObservationLogContentProvider.EYEPIECE_ALL_URI, OLLogItemTable.COLUMN_EYEPIECE));
        categoryList.add(loadCategoryData(getString(R.string.barlow_lenses), ObservationLogContentProvider.BARLOW_ALL_URI, OLLogItemTable.COLUMN_BARLOW));
        categoryList.add(loadCategoryData(getString(R.string.filters), ObservationLogContentProvider.FILTER_ALL_URI, OLLogItemTable.COLUMN_FILTER));
        categoryList.add(loadCategoryData(getString(R.string.cameras), ObservationLogContentProvider.CAMERA_ALL_URI, OLLogItemTable.COLUMN_CAMERA));
        categoryList.add(loadCategoryData(getString(R.string.misc_equipment), ObservationLogContentProvider.MISCEQUIPMENT_ALL_URI, OLLogItemTable.COLUMN_MISCEQUIPMENT));
        categoryList.add(loadCategoryData(getString(R.string.locations), ObservationLogContentProvider.LOCATION_ALL_URI, OLLogItemTable.COLUMN_LOCATION));
    }

    private EquipmentCategory loadCategoryData(String title, Uri contentUri, String itemType) {
        List<EquipmentItem> items = new ArrayList<>();
        try (Cursor cursor = requireActivity().getContentResolver().query(contentUri, new String[]{"id", "name"}, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    items.add(new EquipmentItem(cursor.getInt(0), cursor.getString(1), itemType));
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Erro ao carregar " + title, Toast.LENGTH_SHORT).show();
        }
        return new EquipmentCategory(title, itemType, items);
    }

    private Uri getLogCountUri(String type, int id) {
        String base;
        switch (type) {
            case OLLogItemTable.COLUMN_TELESCOPE: base = ObservationLogContentProvider.TELESCOPE_LOGCOUNT_URI.toString(); break;
            case OLLogItemTable.COLUMN_EYEPIECE: base = ObservationLogContentProvider.EYEPIECE_LOGCOUNT_URI.toString(); break;
            case OLLogItemTable.COLUMN_FILTER: base = ObservationLogContentProvider.FILTER_LOGCOUNT_URI.toString(); break;
            case OLLogItemTable.COLUMN_CAMERA: base = ObservationLogContentProvider.CAMERA_LOGCOUNT_URI.toString(); break;
            case OLLogItemTable.COLUMN_LOCATION: base = ObservationLogContentProvider.LOCATION_LOGCOUNT_URI.toString(); break;
            case OLLogItemTable.COLUMN_MOUNT: base = ObservationLogContentProvider.MOUNT_LOGCOUNT_URI.toString(); break;
            case OLLogItemTable.COLUMN_BARLOW: base = ObservationLogContentProvider.BARLOW_LOGCOUNT_URI.toString(); break;
            default: base = ObservationLogContentProvider.MISCEQUIPMENT_LOGCOUNT_URI.toString(); break;
        }
        return Uri.parse(base + id);
    }

    private Uri getDeleteUri(String type, int id) {
        String base;
        switch (type) {
            case OLLogItemTable.COLUMN_TELESCOPE: base = ObservationLogContentProvider.TELESCOPE_DELETE_URI.toString(); break;
            case OLLogItemTable.COLUMN_EYEPIECE: base = ObservationLogContentProvider.EYEPIECE_DELETE_URI.toString(); break;
            case OLLogItemTable.COLUMN_FILTER: base = ObservationLogContentProvider.FILTER_DELETE_URI.toString(); break;
            case OLLogItemTable.COLUMN_CAMERA: base = ObservationLogContentProvider.CAMERA_DELETE_URI.toString(); break;
            case OLLogItemTable.COLUMN_LOCATION: base = ObservationLogContentProvider.LOCATION_DELETE_URI.toString(); break;
            case OLLogItemTable.COLUMN_MOUNT: base = ObservationLogContentProvider.MOUNT_DELETE_URI.toString(); break;
            case OLLogItemTable.COLUMN_BARLOW: base = ObservationLogContentProvider.BARLOW_DELETE_URI.toString(); break;
            default: base = ObservationLogContentProvider.MISCEQUIPMENT_DELETE_URI.toString(); break;
        }
        return Uri.parse(base + id);
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshData();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}