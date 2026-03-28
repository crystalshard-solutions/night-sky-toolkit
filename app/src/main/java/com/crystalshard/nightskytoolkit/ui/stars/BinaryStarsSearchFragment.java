package com.crystalshard.nightskytoolkit.ui.stars;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.BinaryStarsContentProvider;
import com.crystalshard.nightskytoolkit.data.BinaryStarSearchResult;
import com.crystalshard.nightskytoolkit.database.BinaryStarsTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentBinaryStarsSearchBinding;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.HMS;
import com.crystalshard.utils.Utility;

import java.util.ArrayList;
import java.util.List;

public class BinaryStarsSearchFragment extends Fragment {

    private FragmentBinaryStarsSearchBinding binding;
    private SharedPreferences sharedPrefs;
    private String currentSearchType = "name";
    private final double DOUBLE_NULL = -99999.0d;

    private static final String ALL_OBJECTS_URI = "content://com.crystalshard.contentprovider.binarystars/binarystars"; // Arrumei o z para s se você mudou no provider

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentBinaryStarsSearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        sharedPrefs = requireActivity().getSharedPreferences("user_info", Context.MODE_PRIVATE);
        binding.rvResults.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvResults.setAdapter(new BinaryStarsSearchAdapter(requireActivity(), new ArrayList<>()));

        setupSpinner();
        loadPreviousSearch();

        binding.searchBtn.setOnClickListener(v -> handleSearchAction());
    }

    private void setupSpinner() {
        List<String> options = new ArrayList<>();
        options.add(getString(R.string.find_object_by_name));
        options.add(getString(R.string.find_object_by_location));

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, options);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerSearchType.setAdapter(adapter);

        binding.spinnerSearchType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    currentSearchType = "name";
                    binding.layoutNameSearch.setVisibility(View.VISIBLE);
                    binding.layoutLocationSearch.setVisibility(View.GONE);
                } else {
                    currentSearchType = "location";
                    binding.layoutNameSearch.setVisibility(View.GONE);
                    binding.layoutLocationSearch.setVisibility(View.VISIBLE);
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void loadPreviousSearch() {
        boolean haveSearched = sharedPrefs.getBoolean("prefBinaryStarsHaveSearched", false);
        String lastSearchType = sharedPrefs.getString("prefBinaryStarsLastSearchType", "name");

        if (haveSearched) {
            if (lastSearchType.equals("name")) {
                binding.spinnerSearchType.setSelection(0);
                String lastSearchString = sharedPrefs.getString("prefBinaryStarsLastSearchString", "");
                binding.searchInput.setText(lastSearchString);
                if (!lastSearchString.isEmpty()) {
                    performSearch(BinaryStarsContentProvider.SEARCH_URI + lastSearchString);
                } else {
                    performSearch(ALL_OBJECTS_URI);
                }
            } else if (lastSearchType.equals("location")) {
                binding.spinnerSearchType.setSelection(1);
                String lastLocationSearch = sharedPrefs.getString("prefBinaryStarsLastLocationSearchString", "");
                if (!lastLocationSearch.isEmpty()) {
                    String[] vals = lastLocationSearch.split(",");
                    if (vals.length == 3) {
                        double raVal = Double.parseDouble(vals[0]);
                        double decVal = Double.parseDouble(vals[1]);
                        double radVal = Double.parseDouble(vals[2]);

                        HMS raHMS = new HMS(raVal);
                        binding.inputRaH.setText(String.valueOf(raHMS.getHour()));
                        binding.inputRaM.setText(String.valueOf(raHMS.getMin()));
                        binding.inputRaS.setText(Utility.decimalShortFormat.format(raHMS.getSec()));

                        DMS decDMS = new DMS(decVal);
                        binding.inputDecD.setText(String.valueOf(decDMS.getDeg()));
                        binding.inputDecM.setText(String.valueOf(decDMS.getMin()));
                        binding.inputDecS.setText(Utility.decimalShortFormat.format(decDMS.getSec()));

                        DMS radDMS = new DMS(radVal);
                        binding.inputRadD.setText(String.valueOf(radDMS.getDeg()));
                        binding.inputRadM.setText(String.valueOf(radDMS.getMin()));
                        binding.inputRadS.setText(Utility.decimalShortFormat.format(radDMS.getSec()));

                        performSearch(BinaryStarsContentProvider.SEARCHLOCATION_URI + lastLocationSearch);
                    }
                } else {
                    performSearch(ALL_OBJECTS_URI);
                }
            }
        } else {
            performSearch(ALL_OBJECTS_URI);
        }
    }

    private void handleSearchAction() {
        hideKeyboard();
        SharedPreferences.Editor editor = sharedPrefs.edit();
        editor.putBoolean("prefBinaryStarsHaveSearched", true);
        editor.putString("prefBinaryStarsLastSearchType", currentSearchType);

        if (currentSearchType.equals("name")) {
            String rawInput = binding.searchInput.getText().toString().trim();
            String searchString = rawInput.toUpperCase().replace(" ", "");

            if (searchString.isEmpty()) {
                editor.putString("prefBinaryStarsLastSearchString", "").apply();
                performSearch(ALL_OBJECTS_URI);
                return;
            }

            if (searchString.matches("^[-a-zA-Z0-9]*$")) {
                editor.putString("prefBinaryStarsLastSearchString", rawInput).apply();
                performSearch(BinaryStarsContentProvider.SEARCH_URI + searchString);
            } else {
                Toast.makeText(getContext(), R.string.search_is_invalid, Toast.LENGTH_SHORT).show();
            }

        } else {
            try {
                double ra = new HMS(
                        parseIntSafe(binding.inputRaH.getText().toString()),
                        parseIntSafe(binding.inputRaM.getText().toString()),
                        parseDoubleSafe(binding.inputRaS.getText().toString())
                ).getDecFormat();

                double dec = new DMS(
                        parseIntSafe(binding.inputDecD.getText().toString()),
                        parseIntSafe(binding.inputDecM.getText().toString()),
                        parseDoubleSafe(binding.inputDecS.getText().toString())
                ).getDecFormat();

                double radius = new DMS(
                        parseIntSafe(binding.inputRadD.getText().toString()),
                        parseIntSafe(binding.inputRadM.getText().toString()),
                        parseDoubleSafe(binding.inputRadS.getText().toString())
                ).getDecFormat();

                String locationQuery = ra + "," + dec + "," + radius;
                editor.putString("prefBinaryStarsLastLocationSearchString", locationQuery).apply();
                performSearch(BinaryStarsContentProvider.SEARCHLOCATION_URI + locationQuery);

            } catch (Exception e) {
                Toast.makeText(getContext(), R.string.enter_numeric_values, Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void performSearch(String uriString) {
        Uri uri = Uri.parse(uriString);
        String[] projection = {"id", "name", "otherdesignations", BinaryStarsTable.COLUMN_MAGA, BinaryStarsTable.COLUMN_MAGB};

        ArrayList<BinaryStarSearchResult> results = new ArrayList<>();

        try (Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, "id ASC")) {
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    String id = String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                    String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                    String other = cursor.getString(cursor.getColumnIndexOrThrow("otherdesignations"));

                    double magA = cursor.isNull(cursor.getColumnIndexOrThrow(BinaryStarsTable.COLUMN_MAGA)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(BinaryStarsTable.COLUMN_MAGA));
                    double magB = cursor.isNull(cursor.getColumnIndexOrThrow(BinaryStarsTable.COLUMN_MAGB)) ? DOUBLE_NULL : cursor.getDouble(cursor.getColumnIndexOrThrow(BinaryStarsTable.COLUMN_MAGB));

                    results.add(new BinaryStarSearchResult(id, name, other, magA, magB));
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (results.isEmpty()) {
            binding.rvResults.setVisibility(View.GONE);
            binding.txtEmptyState.setVisibility(View.VISIBLE);
        } else {
            binding.txtEmptyState.setVisibility(View.GONE);
            binding.rvResults.setVisibility(View.VISIBLE);
            binding.rvResults.setAdapter(new BinaryStarsSearchAdapter(requireActivity(), results));
        }
    }

    private void hideKeyboard() {
        View view = requireActivity().getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) requireActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    private int parseIntSafe(String val) {
        return val.isEmpty() ? 0 : Integer.parseInt(val);
    }

    private double parseDoubleSafe(String val) {
        return val.isEmpty() ? 0.0 : Double.parseDouble(val);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}