package com.crystalshard.nightskytoolkit.ui.deep_sky;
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
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.MessierContentProvider;
import com.crystalshard.nightskytoolkit.data.MessierSearchResult;
import com.crystalshard.nightskytoolkit.database.MessierTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentMessierCatalogBinding;
import java.util.ArrayList;

public class MessierCatalogFragment extends Fragment {

    public MessierCatalogFragment() {}
    private FragmentMessierCatalogBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentMessierCatalogBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ArrayList<MessierSearchResult> searchResultList = new ArrayList<>();
        Uri uri = MessierContentProvider.ALL_URI;
        String[] projection = {MessierTable.COLUMN_ID, MessierTable.COLUMN_NAME, MessierTable.COLUMN_OTHERDESIGNATIONS, MessierTable.COLUMN_TYPE};
        Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            do {
                String id = String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_ID)));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_NAME));
                String other = cursor.getString(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_OTHERDESIGNATIONS));
                String type = cursor.getString(cursor.getColumnIndexOrThrow(MessierTable.COLUMN_TYPE));
                searchResultList.add(new MessierSearchResult(id, name, other, type));
            } while (cursor.moveToNext());
            cursor.close();
        } else {
            searchResultList.clear();
            searchResultList.add(new MessierSearchResult("noclick", getResources().getString(R.string.no_results_found), "", ""));
        }

        // Result on RecycleView
        binding.rv.setLayoutManager(new LinearLayoutManager(getContext()));
        MessierCatalogAdapter adapter = new MessierCatalogAdapter(requireActivity(), searchResultList);
        binding.rv.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}