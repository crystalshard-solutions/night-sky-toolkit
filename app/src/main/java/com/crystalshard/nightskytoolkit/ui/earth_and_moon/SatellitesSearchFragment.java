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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;


public class SatellitesSearchFragment extends Fragment {

    public SatellitesSearchFragment() {}

    private FragmentSatellitesSearchBinding binding;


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
        allCategories[0] = "All";
        System.arraycopy(categories, 0, allCategories, 1, categories.length);
        ArrayAdapter<String> sadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, allCategories);
        sadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.categories.setAdapter(sadapter);


        binding.categories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if(position != 0){
                    updatedDisplay(SatellitesTable.tablesMap.get(parent.getItemAtPosition(position).toString()));
                } else{
                    updatedDisplay("All");
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

    }

    public void updatedDisplay(String table){
        ArrayList<SatelliteSearchResult> searchResults = new ArrayList<>();
        Uri uri = SatellitesContentProvider.ALL_URI;
        String[] projection = {SatellitesTable.COLUMN_NAME, SatellitesTable.COLUMN_CLASSIFICATION_TYPE, SatellitesTable.COLUMN_NORADID};
        if(!Objects.equals(table, "All")){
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
        } else{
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
        SatelliteSearchAdapter adapter = new SatelliteSearchAdapter(searchResults);
        binding.rv.setAdapter(adapter);

    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}