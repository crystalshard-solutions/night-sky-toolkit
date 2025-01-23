package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import static android.content.Context.MODE_PRIVATE;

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
import com.crystalshard.nightskytoolkit.databinding.FragmentSatelliteDetailsBinding;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;


public class SatelliteDetailsFragment extends Fragment {

    public SatelliteDetailsFragment() {}

    private FragmentSatelliteDetailsBinding binding;
    private String table, noradId;


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSatelliteDetailsBinding.inflate(inflater, container, false);
        table = requireActivity().getSharedPreferences("satellite_info", MODE_PRIVATE).getString("table", null);
        noradId = requireActivity().getSharedPreferences("satellite_info", MODE_PRIVATE).getString("noradId", null);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.table.setText(table);
        binding.noradId.setText(noradId);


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


    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        requireActivity().getSharedPreferences("satellite_info", MODE_PRIVATE).edit().putString("table", null).apply();
        requireActivity().getSharedPreferences("satellite_info", MODE_PRIVATE).edit().putString("noradId", null).apply();
        binding = null;
    }
}