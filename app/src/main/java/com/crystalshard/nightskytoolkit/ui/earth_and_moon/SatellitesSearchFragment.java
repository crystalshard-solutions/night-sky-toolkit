package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.SatellitesContentProvider;
import com.crystalshard.nightskytoolkit.data.SatelliteSearchResult;
import com.crystalshard.nightskytoolkit.database.SatellitesTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentSatellitesSearchBinding;
import android.widget.Toast;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;


public class SatellitesSearchFragment extends Fragment {

    public SatellitesSearchFragment() {}

    private FragmentSatellitesSearchBinding binding;

    boolean haveSearched = false;
    String lastSearchString;


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSatellitesSearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String[] categories = SatellitesTable.tablesMap.keySet().toArray(new String[0]);
        Arrays.sort(categories);
        String[] allCategories = new String[categories.length+1];
        allCategories[0] = requireContext().getResources().getString(R.string.all);
        System.arraycopy(categories, 0, allCategories, 1, categories.length);
        ArrayAdapter<String> sadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, allCategories);
        sadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.categories.setAdapter(sadapter);


        binding.categories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if(!haveSearched){
                    if(position != 0){
                        updatedDisplay(SatellitesTable.tablesMap.get(parent.getItemAtPosition(position).toString()), null);
                    } else{
                        updatedDisplay(requireContext().getResources().getString(R.string.all), null);
                    }
                } else {
                    search();
                }


            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        binding.searchBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(!binding.searchInput.getText().toString().isEmpty()){
                    if(!haveSearched){
                        binding.searchBtn.setText(requireContext().getResources().getString(R.string.reset_search));
                        binding.searchInput.setEnabled(false);
                        search();
                    } else {
                        binding.searchBtn.setText(requireContext().getResources().getString(R.string.search));
                        haveSearched = false;
                        binding.searchInput.setEnabled(true);
                        String searchTable = SatellitesTable.tablesMap.get(String.valueOf(binding.categories.getSelectedItem()));
                        if(searchTable == null){
                            searchTable = requireContext().getResources().getString(R.string.all);
                        }
                        updatedDisplay(searchTable, null);
                    }
                }

            }

        });

    }

    public void updatedDisplay(String table, Uri uri){
        ArrayList<SatelliteSearchResult> searchResults = new ArrayList<>();
        if(uri == null){
            uri = SatellitesContentProvider.ALL_URI;
        }
        String[] projection = {SatellitesTable.COLUMN_NAME, SatellitesTable.COLUMN_CLASSIFICATION_TYPE, SatellitesTable.COLUMN_NORADID};
        if(!Objects.equals(table, requireContext().getResources().getString(R.string.all))){
            SatellitesTable.setTable(table);
            Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    String name = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_NAME));
                    String noraId = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_NORADID));
                    String classType = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_CLASSIFICATION_TYPE));
                    searchResults.add(new SatelliteSearchResult(name, noraId, classType, table));
                } while (cursor.moveToNext());
                cursor.close();
            }
        } else {
            String[] tableValues = SatellitesTable.tablesMap.values().toArray(new String[0]);
            for(String t : tableValues){
                SatellitesTable.setTable(t);
                Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null);
                if (cursor != null && cursor.moveToFirst()) {
                    do {
                        String name = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_NAME));
                        String noradId = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_NORADID));
                        String classType = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_CLASSIFICATION_TYPE));
                        searchResults.add(new SatelliteSearchResult(name, noradId, classType, t));
                    } while (cursor.moveToNext());
                    cursor.close();
                }
            }
        }
        searchResults.sort(Comparator.comparing(SatelliteSearchResult::getName));
        if(searchResults.size() > 10){
            searchResults.add(new SatelliteSearchResult("", "", "", "filler"));
        }

        // Result on RecycleView
        binding.rv.setLayoutManager(new LinearLayoutManager(getContext()));
        SatelliteSearchAdapter adapter = new SatelliteSearchAdapter(requireActivity(), searchResults);
        binding.rv.setAdapter(adapter);

    }

    public void search(){
        lastSearchString = String.valueOf(binding.searchInput.getText()).trim().toUpperCase();

        if (!lastSearchString.matches("^[-a-zA-Z0-9]*$")) {
            Toast.makeText(requireActivity(), requireContext().getResources().getString(R.string.search_is_invalid), Toast.LENGTH_SHORT).show();
            binding.searchInput.setEnabled(true);
            binding.searchBtn.setText(requireContext().getResources().getString(R.string.search));
        } else {
            haveSearched = true;
            Uri uri = null;
            if (!lastSearchString.isEmpty()) {
                String str = "";
                try {
                    str = URLEncoder.encode(lastSearchString, "utf-8");
                } catch (Exception ignored) {
                }
                uri = Uri.parse(SatellitesContentProvider.SEARCH_URI + str);
            }
            String searchTable = SatellitesTable.tablesMap.get(String.valueOf(binding.categories.getSelectedItem()));
            if(searchTable == null){
                searchTable = requireContext().getResources().getString(R.string.all);
            }
            updatedDisplay(searchTable, uri);
        }
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        haveSearched = false;
        binding = null;
    }
}