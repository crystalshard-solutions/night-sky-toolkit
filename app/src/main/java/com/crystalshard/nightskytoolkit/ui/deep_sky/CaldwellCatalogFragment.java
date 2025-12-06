package com.crystalshard.nightskytoolkit.ui.deep_sky;
//CaldwellCatalogFragment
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
import com.crystalshard.nightskytoolkit.contentprovider.CaldwellContentProvider;
import com.crystalshard.nightskytoolkit.contentprovider.SatellitesContentProvider;
import com.crystalshard.nightskytoolkit.data.CaldwellSearchResult;
import com.crystalshard.nightskytoolkit.data.SatelliteSearchResult;
import com.crystalshard.nightskytoolkit.database.CaldwellTable;
import com.crystalshard.nightskytoolkit.database.SatellitesTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentCaldwellCatalogBinding;
import com.crystalshard.nightskytoolkit.databinding.FragmentSatellitesSearchBinding;
import com.crystalshard.nightskytoolkit.ui.earth_and_moon.SatelliteSearchAdapter;

import android.widget.Toast;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;


public class CaldwellCatalogFragment extends Fragment {

    public CaldwellCatalogFragment() {}
    private FragmentCaldwellCatalogBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCaldwellCatalogBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ArrayList<CaldwellSearchResult> searchResultList = new ArrayList<>();
        Uri uri = CaldwellContentProvider.ALL_URI;
        String[] projection = {CaldwellTable.COLUMN_ID, CaldwellTable.COLUMN_NAME, CaldwellTable.COLUMN_OTHERDESIGNATIONS, CaldwellTable.COLUMN_TYPE};
        Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            do {
                String id = String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(CaldwellTable.COLUMN_ID)));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(CaldwellTable.COLUMN_NAME));
                String other = cursor.getString(cursor.getColumnIndexOrThrow(CaldwellTable.COLUMN_OTHERDESIGNATIONS));
                String type = cursor.getString(cursor.getColumnIndexOrThrow(CaldwellTable.COLUMN_TYPE));
                searchResultList.add(new CaldwellSearchResult(id, name, other, type));
            } while (cursor.moveToNext());
            cursor.close();
        } else {
            searchResultList.clear();
            searchResultList.add(new CaldwellSearchResult("noclick", getResources().getString(R.string.no_results_found), "", ""));
        }

        // Result on RecycleView
        binding.rv.setLayoutManager(new LinearLayoutManager(getContext()));
        CaldwellCatalogAdapter adapter = new CaldwellCatalogAdapter(requireActivity(), searchResultList);
        binding.rv.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}