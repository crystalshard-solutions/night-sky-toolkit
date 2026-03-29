package com.crystalshard.nightskytoolkit.ui.observation_log;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.ObservationLogContentProvider;
import com.crystalshard.nightskytoolkit.data.SpinnerElement;
import com.crystalshard.nightskytoolkit.database.OLLogItemTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentLogEntryBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.utils.Utility;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.TimeFormat;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

public class LogEntryFragment extends Fragment {

    private FragmentLogEntryBinding binding;
    private String logItemId = "0";
    private Calendar beginDate = new GregorianCalendar();
    private Calendar endDate = new GregorianCalendar();
    private double prefTimezone = 0.0;

    // Estado dos IDs de Equipamento (Garante o salvamento correto no SQLite)
    private int idTelescope = 0, idMount = 0, idEyepiece = 0, idBarlow = 0,
            idFilter = 0, idCamera = 0, idLocation = 0,
            idMisc1 = 0, idMisc2 = 0, idMisc3 = 0;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentLogEntryBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            logItemId = getArguments().getString("ID", "0");
        }

        prefTimezone = DateTime.getTimezone(new GregorianCalendar());

        setupDateTimePickers();
        setupAllEquipmentDropdowns();
        setupConditionsDropdown();

        // Se for edição, carrega os dados após os adapters estarem prontos
        if (!logItemId.equals("0")) {
            loadExistingEntry();
        }

        binding.btnSave.setOnClickListener(v -> saveEntry());
    }

    private void setupAllEquipmentDropdowns() {
        loadDropdown(ObservationLogContentProvider.TELESCOPE_ALL_URI, binding.layoutTelescope.spnTelescope, val -> idTelescope = val);
        loadDropdown(ObservationLogContentProvider.MOUNT_ALL_URI, binding.layoutMount.spnMount, val -> idMount = val);
        loadDropdown(ObservationLogContentProvider.EYEPIECE_ALL_URI, binding.layoutEyepiece.spnEyepiece, val -> idEyepiece = val);
        loadDropdown(ObservationLogContentProvider.BARLOW_ALL_URI, binding.layoutBarlow.spnBarlow, val -> idBarlow = val);
        loadDropdown(ObservationLogContentProvider.FILTER_ALL_URI, binding.layoutFilter.spnFilter, val -> idFilter = val);
        loadDropdown(ObservationLogContentProvider.CAMERA_ALL_URI, binding.layoutCamera.spnCamera, val -> idCamera = val);
        loadDropdown(ObservationLogContentProvider.LOCATION_ALL_URI, binding.layoutLocation.spnLocation, val -> idLocation = val);

        // Misc 1, 2 e 3 usam a mesma fonte de dados do Log
        loadDropdown(ObservationLogContentProvider.MISCEQUIPMENT_ALL_URI, binding.layoutMisc1.spnMisc, val -> idMisc1 = val);
        loadDropdown(ObservationLogContentProvider.MISCEQUIPMENT_ALL_URI, binding.layoutMisc2.spnMisc, val -> idMisc2 = val);
        loadDropdown(ObservationLogContentProvider.MISCEQUIPMENT_ALL_URI, binding.layoutMisc3.spnMisc, val -> idMisc3 = val);
    }

    private void loadDropdown(Uri uri, AutoCompleteTextView view, OnIdSelectedListener listener) {
        List<SpinnerElement> list = new ArrayList<>();
        list.add(new SpinnerElement(getString(R.string.none), 0));

        try (Cursor cursor = requireActivity().getContentResolver().query(uri, new String[]{"id", "name"}, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    list.add(new SpinnerElement(
                            cursor.getString(cursor.getColumnIndexOrThrow("name")),
                            cursor.getInt(cursor.getColumnIndexOrThrow("id"))
                    ));
                } while (cursor.moveToNext());
            }
        } catch (Exception e) { e.printStackTrace(); }

        ArrayAdapter<SpinnerElement> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, list);
        view.setAdapter(adapter);

        view.setOnItemClickListener((parent, v, position, id) -> {
            SpinnerElement selected = (SpinnerElement) parent.getItemAtPosition(position);
            listener.onIdSelected(selected.getId());
        });
    }

    private void setupConditionsDropdown() {
        String[] conditions = getResources().getStringArray(R.array.conditions_array);
        binding.spnConditions.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, conditions));
    }

    private void setupDateTimePickers() {
        binding.btnBeginDate.setOnClickListener(v -> showMaterialPicker(true));
        binding.btnEndDate.setOnClickListener(v -> showMaterialPicker(false));
        updateDateTimeDisplay();
    }

    private void showMaterialPicker(boolean isBegin) {
        MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker().build();
        datePicker.addOnPositiveButtonClickListener(selection -> {
            Calendar temp = new GregorianCalendar();
            temp.setTimeInMillis(selection);
            MaterialTimePicker timePicker = new MaterialTimePicker.Builder().setTimeFormat(TimeFormat.CLOCK_24H).build();
            timePicker.addOnPositiveButtonClickListener(v -> {
                Calendar target = isBegin ? beginDate : endDate;
                target.set(temp.get(Calendar.YEAR), temp.get(Calendar.MONTH), temp.get(Calendar.DAY_OF_MONTH),
                        timePicker.getHour(), timePicker.getMinute());
                updateDateTimeDisplay();
            });
            timePicker.show(getParentFragmentManager(), "TIME");
        });
        datePicker.show(getParentFragmentManager(), "DATE");
    }

    private void updateDateTimeDisplay() {
        binding.btnBeginDate.setText(getString(R.string.begin_date_label, Utility.dateTimeFormat.format(beginDate.getTime())));
        binding.btnEndDate.setText(getString(R.string.end_date_label, Utility.dateTimeFormat.format(endDate.getTime())));
    }

    private void loadExistingEntry() {
        Uri fetchUri = Uri.parse(ObservationLogContentProvider.LOGITEM_FETCH_URI + logItemId);
        try (Cursor cursor = requireActivity().getContentResolver().query(fetchUri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                // Dados de Texto
                binding.etTarget.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_TARGET)));
                binding.etNotes.setText(cursor.getString(cursor.getColumnIndexOrThrow("notes")));
                binding.spnConditions.setText(cursor.getString(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_CONDITIONS)), false);

                // Datas (JD -> Calendar)
                beginDate = DateTime.getZoneTime(DateTime.getDateFromJD(cursor.getDouble(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_BEGINDATEJD))), prefTimezone);
                endDate = DateTime.getZoneTime(DateTime.getDateFromJD(cursor.getDouble(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_ENDDATEJD))), prefTimezone);
                updateDateTimeDisplay();

                // Recuperação de todos os 10 IDs de Equipamento
                idTelescope = cursor.getInt(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_TELESCOPE));
                idMount = cursor.getInt(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_MOUNT));
                idEyepiece = cursor.getInt(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_EYEPIECE));
                idBarlow = cursor.getInt(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_BARLOW));
                idFilter = cursor.getInt(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_FILTER));
                idCamera = cursor.getInt(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_CAMERA));
                idLocation = cursor.getInt(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_LOCATION));
                idMisc1 = cursor.getInt(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_MISCEQUIPMENT));
                idMisc2 = cursor.getInt(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_MISCEQUIPMENT2));
                idMisc3 = cursor.getInt(cursor.getColumnIndexOrThrow(OLLogItemTable.COLUMN_MISCEQUIPMENT3));

                // Atualiza a visualização dos seletores com os nomes corretos vindos do banco
                setDropdownSelection(binding.layoutTelescope.spnTelescope, idTelescope);
                setDropdownSelection(binding.layoutMount.spnMount, idMount);
                setDropdownSelection(binding.layoutEyepiece.spnEyepiece, idEyepiece);
                setDropdownSelection(binding.layoutBarlow.spnBarlow, idBarlow);
                setDropdownSelection(binding.layoutFilter.spnFilter, idFilter);
                setDropdownSelection(binding.layoutCamera.spnCamera, idCamera);
                setDropdownSelection(binding.layoutLocation.spnLocation, idLocation);
                setDropdownSelection(binding.layoutMisc1.spnMisc, idMisc1);
                setDropdownSelection(binding.layoutMisc2.spnMisc, idMisc2);
                setDropdownSelection(binding.layoutMisc3.spnMisc, idMisc3);
            }
        }
    }

    private void setDropdownSelection(AutoCompleteTextView view, int id) {
        for (int i = 0; i < view.getAdapter().getCount(); i++) {
            SpinnerElement item = (SpinnerElement) view.getAdapter().getItem(i);
            if (item.getId() == id) {
                view.setText(item.toString(), false);
                break;
            }
        }
    }

    private void saveEntry() {
        String target = binding.etTarget.getText().toString().trim();
        if (target.isEmpty()) {
            binding.tilTarget.setError(getString(R.string.target_name_required_field));
            return;
        }

        ContentValues v = new ContentValues();
        v.put(OLLogItemTable.COLUMN_TARGET, target);
        v.put("notes", binding.etNotes.getText().toString());
        v.put(OLLogItemTable.COLUMN_CONDITIONS, binding.spnConditions.getText().toString());
        v.put(OLLogItemTable.COLUMN_BEGINDATEJD, DateTime.getJulianDay(DateTime.getUTCFromZoneTime(beginDate, prefTimezone)));
        v.put(OLLogItemTable.COLUMN_ENDDATEJD, DateTime.getJulianDay(DateTime.getUTCFromZoneTime(endDate, prefTimezone)));
        v.put(OLLogItemTable.COLUMN_TELESCOPE, idTelescope);
        v.put(OLLogItemTable.COLUMN_MOUNT, idMount);
        v.put(OLLogItemTable.COLUMN_EYEPIECE, idEyepiece);
        v.put(OLLogItemTable.COLUMN_BARLOW, idBarlow);
        v.put(OLLogItemTable.COLUMN_FILTER, idFilter);
        v.put(OLLogItemTable.COLUMN_CAMERA, idCamera);
        v.put(OLLogItemTable.COLUMN_LOCATION, idLocation);
        v.put(OLLogItemTable.COLUMN_MISCEQUIPMENT, idMisc1);
        v.put(OLLogItemTable.COLUMN_MISCEQUIPMENT2, idMisc2);
        v.put(OLLogItemTable.COLUMN_MISCEQUIPMENT3, idMisc3);

        try {
            if (logItemId.equals("0")) {
                requireActivity().getContentResolver().insert(ObservationLogContentProvider.LOGITEM_ADD_URI, v);
            } else {
                Uri updateUri = Uri.parse(ObservationLogContentProvider.LOGITEM_UPDATE_URI + logItemId);
                requireActivity().getContentResolver().update(updateUri, v, null, null);
            }
            Toast.makeText(getContext(), R.string.log_entry_save_successful, Toast.LENGTH_SHORT).show();
            requireActivity().getSupportFragmentManager().popBackStack();
        } catch (Exception e) {
            Toast.makeText(getContext(), R.string.log_entry_error_saving, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    private interface OnIdSelectedListener {
        void onIdSelected(int id);
    }
}