package com.crystalshard.nightskytoolkit.ui.observation_log;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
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
import androidx.appcompat.app.AlertDialog;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.ObservationLogContentProvider;
import com.crystalshard.nightskytoolkit.data.LogEntryModel;
import com.crystalshard.nightskytoolkit.data.SpinnerElement;
import com.crystalshard.nightskytoolkit.database.OLLogItemTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentViewLogEntriesBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.utils.Utility;
import com.google.android.material.datepicker.MaterialDatePicker;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

public class ViewLogEntriesFragment extends Fragment {

    private FragmentViewLogEntriesBinding binding;
    private LogEntriesAdapter adapter;
    private final List<LogEntryModel> entryList = new ArrayList<>();

    private String currentSearchType = OLLogItemTable.COLUMN_TARGET;
    private int selectedLocationId = 0;
    private long dateFromMs = 0, dateToMs = 0;
    private double prefTimezone = 0.0;
    private List<SpinnerElement> locationList = new ArrayList<>();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentViewLogEntriesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        prefTimezone = DateTime.getTimezone(new GregorianCalendar());

        setupRecyclerView();
        setupSearchTypeSpinner();
        setupLocationSpinner();
        setupDatePicker();

        binding.btnSearch.setOnClickListener(v -> performSearch());
        binding.fabAddEntry.setOnClickListener(v -> navigateToEntry("0"));

        // Prioridade: 1. Restaurar busca anterior | 2. Se não houver, carregar tudo
        if (!loadSearchState()) {
            loadAllEntries();
        }
    }

    private void loadAllEntries() {
        // Usamos o URI que traz todos os registros
        Uri allUri = ObservationLogContentProvider.LOGITEM_ALL_URI;
        executeQuery(allUri);
    }

    private void setupRecyclerView() {
        adapter = new LogEntriesAdapter(requireContext(), entryList, prefTimezone, locationList, new LogEntriesAdapter.OnLogClickListener() {
            @Override
            public void onEdit(String id) {
                navigateToEntry(id);
            }

            @Override
            public void onDelete(LogEntryModel item, int position) {
                confirmDelete(item, position);
            }
        });
        binding.rvLogEntries.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvLogEntries.setAdapter(adapter);
    }

    private void setupSearchTypeSpinner() {
        String[] types = {
                getString(R.string.find_by_target),
                getString(R.string.find_by_location),
                getString(R.string.find_by_date)
        };
        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, types);
        binding.spnSearchType.setAdapter(typeAdapter);

        binding.spnSearchType.setOnItemClickListener((parent, view, position, id) -> {
            binding.tilTargetSearch.setVisibility(View.GONE);
            binding.tilLocationSearch.setVisibility(View.GONE);
            binding.btnDateRangeSearch.setVisibility(View.GONE);

            switch (position) {
                case 0:
                    binding.tilTargetSearch.setVisibility(View.VISIBLE);
                    currentSearchType = OLLogItemTable.COLUMN_TARGET;
                    break;
                case 1:
                    binding.tilLocationSearch.setVisibility(View.VISIBLE);
                    currentSearchType = OLLogItemTable.COLUMN_LOCATION;
                    break;
                case 2:
                    binding.btnDateRangeSearch.setVisibility(View.VISIBLE);
                    currentSearchType = "date";
                    break;
            }
        });
    }

    private void setupLocationSpinner() {
        locationList.clear();
        locationList.add(new SpinnerElement(getString(R.string.none), 0));

        try (Cursor cursor = requireActivity().getContentResolver().query(ObservationLogContentProvider.LOCATION_ALL_URI, new String[]{"id", "name"}, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    locationList.add(new SpinnerElement(cursor.getString(1), cursor.getInt(0)));
                } while (cursor.moveToNext());
            }
        } catch (Exception e) { e.printStackTrace(); }

        ArrayAdapter<SpinnerElement> locAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, locationList);
        binding.spnLocationSearch.setAdapter(locAdapter);
        binding.spnLocationSearch.setOnItemClickListener((parent, view, position, id) -> {
            selectedLocationId = locationList.get(position).getId();
        });
    }

    private void setupDatePicker() {
        binding.btnDateRangeSearch.setOnClickListener(v -> {
            MaterialDatePicker<Pair<Long, Long>> picker = MaterialDatePicker.Builder.dateRangePicker()
                    .setTitleText(getString(R.string.find_by_date))
                    .build();

            picker.addOnPositiveButtonClickListener(selection -> {
                dateFromMs = selection.first;
                dateToMs = selection.second;
                binding.btnDateRangeSearch.setText(picker.getHeaderText());
            });
            picker.show(getChildFragmentManager(), "DATE_RANGE");
        });
    }

    private void performSearch() {
        Uri searchUri;
        String searchVal;

        if (currentSearchType.equals(OLLogItemTable.COLUMN_TARGET)) {
            searchVal = binding.etTargetSearch.getText().toString().trim();
            if (searchVal.isEmpty()) {
                Toast.makeText(getContext(), R.string.search_cannot_be_blank, Toast.LENGTH_SHORT).show();
                return;
            }
            searchUri = Uri.parse(ObservationLogContentProvider.LOGITEM_BYTARGET_URI + searchVal.replace(" ", "%20"));
        } else if (currentSearchType.equals(OLLogItemTable.COLUMN_LOCATION)) {
            searchVal = String.valueOf(selectedLocationId);
            searchUri = Uri.parse(ObservationLogContentProvider.LOGITEM_BYLOCATION_URI + searchVal);
        } else {
            if (dateFromMs == 0 || dateToMs == 0) {
                Toast.makeText(getContext(), "Selecione um período", Toast.LENGTH_SHORT).show();
                return;
            }
            Calendar cFrom = new GregorianCalendar(); cFrom.setTimeInMillis(dateFromMs);
            Calendar cTo = new GregorianCalendar(); cTo.setTimeInMillis(dateToMs);
            double fromJD = DateTime.getJulianDay(DateTime.getUTCFromZoneTime(cFrom, prefTimezone));
            double toJD = DateTime.getJulianDay(DateTime.getUTCFromZoneTime(cTo, prefTimezone));
            searchVal = Utility.decimalLongFormat.format(fromJD) + "-" + Utility.decimalLongFormat.format(toJD);
            searchUri = Uri.parse(ObservationLogContentProvider.LOGITEM_BYDATE_URI + searchVal);
        }

        saveSearchState(searchVal);
        executeQuery(searchUri);
    }

    private void executeQuery(Uri uri) {
        entryList.clear();
        String[] projection = {"id", OLLogItemTable.COLUMN_BEGINDATEJD, OLLogItemTable.COLUMN_LOCATION, OLLogItemTable.COLUMN_TARGET};

        // Ordenação pelo mais recente: COLUMN_BEGINDATEJD em ordem decrescente (DESC)
        String sortOrder = OLLogItemTable.COLUMN_BEGINDATEJD + " DESC";

        try (Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, sortOrder)) {
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    entryList.add(new LogEntryModel(
                            String.valueOf(cursor.getInt(0)),
                            cursor.getString(3),
                            cursor.getDouble(1),
                            cursor.getInt(2)
                    ));
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        adapter.notifyDataSetChanged();

        // Feedback visual se realmente não houver nada no banco de dados
        if (entryList.isEmpty()) {
            binding.rvLogEntries.setVisibility(View.GONE);
            // Aqui você poderia mostrar uma view de "Lista Vazia" se tiver no XML
        } else {
            binding.rvLogEntries.setVisibility(View.VISIBLE);
        }
    }

    private void confirmDelete(LogEntryModel item, int position) {
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.delete)
                .setMessage(getString(R.string.sure_want_delete) + " " + item.getTarget() + "?")
                .setPositiveButton(R.string.delete, (dialog, which) -> {
                    Uri deleteUri = Uri.parse(ObservationLogContentProvider.LOGITEM_DELETE_URI + item.getId());
                    requireActivity().getContentResolver().delete(deleteUri, null, null);
                    entryList.remove(position);
                    adapter.notifyItemRemoved(position);
                    Toast.makeText(getContext(), getString(R.string.deleted) + " " + item.getTarget(), Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void navigateToEntry(String id) {
        LogEntryFragment fragment = new LogEntryFragment();
        Bundle b = new Bundle();
        b.putString("ID", id);
        fragment.setArguments(b);

        requireActivity().getSupportFragmentManager().beginTransaction()
                .replace(R.id.nav_host_fragment_content_main, fragment)
                .addToBackStack(null)
                .commit();
    }

    private void saveSearchState(String val) {
        SharedPreferences prefs = requireActivity().getSharedPreferences("log_search_prefs", MODE_PRIVATE);
        prefs.edit()
                .putString("last_type", currentSearchType)
                .putString("last_val", val)
                .putBoolean("have_searched", true)
                .apply();
    }

    private boolean loadSearchState() {
        SharedPreferences prefs = requireActivity().getSharedPreferences("log_search_prefs", MODE_PRIVATE);
        if (prefs.getBoolean("have_searched", false)) {
            currentSearchType = prefs.getString("last_type", OLLogItemTable.COLUMN_TARGET);
            String lastVal = prefs.getString("last_val", "");

            // Configura a UI visualmente para refletir o tipo de busca salva
            if (currentSearchType.equals(OLLogItemTable.COLUMN_TARGET)) {
                binding.spnSearchType.setText(getString(R.string.find_by_target), false);
                binding.tilTargetSearch.setVisibility(View.VISIBLE);
                binding.etTargetSearch.setText(lastVal);
                executeQuery(Uri.parse(ObservationLogContentProvider.LOGITEM_BYTARGET_URI + lastVal.replace(" ", "%20")));
            } else if (currentSearchType.equals(OLLogItemTable.COLUMN_LOCATION)) {
                binding.spnSearchType.setText(getString(R.string.find_by_location), false);
                binding.tilLocationSearch.setVisibility(View.VISIBLE);
                selectedLocationId = Integer.parseInt(lastVal);
                executeQuery(Uri.parse(ObservationLogContentProvider.LOGITEM_BYLOCATION_URI + lastVal));
            } else {
                binding.spnSearchType.setText(getString(R.string.find_by_date), false);
                binding.btnDateRangeSearch.setVisibility(View.VISIBLE);
                executeQuery(Uri.parse(ObservationLogContentProvider.LOGITEM_BYDATE_URI + lastVal));
            }
            return true;
        }
        return false;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}