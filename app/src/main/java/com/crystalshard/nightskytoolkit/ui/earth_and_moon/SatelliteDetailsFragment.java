package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import static android.content.Context.MODE_PRIVATE;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.contentprovider.SatellitesContentProvider;
import com.crystalshard.nightskytoolkit.data.SatelliteDetailsResult;
import com.crystalshard.nightskytoolkit.data.SatelliteSearchResult;
import com.crystalshard.nightskytoolkit.database.SatellitesTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentSatelliteDetailsBinding;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.DateTime;
import com.crystalshard.utils.Utility;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.Map;
import java.util.Objects;


public class SatelliteDetailsFragment extends Fragment {

    public SatelliteDetailsFragment() {}

    private FragmentSatelliteDetailsBinding binding;
    ArrayList<SatelliteDetailsResult> searchResults = new ArrayList<>();
    private String table, noradId;
    Double latitude, longitude;
    boolean suspendUpdate = false;
    boolean useDMS;
    Handler handler = new Handler(Looper.getMainLooper());


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSatelliteDetailsBinding.inflate(inflater, container, false);

        table = requireActivity().getSharedPreferences("satellite_info", MODE_PRIVATE).getString("table", null);
        noradId = requireActivity().getSharedPreferences("satellite_info", MODE_PRIVATE).getString("noradId", null);
        latitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);
        useDMS = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_dms", true);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        suspendUpdate = false;
        updatedDisplay();
        binding.name.setText(searchResults.get(0).getName());
        for (Map.Entry<String, String> entry : SatellitesTable.tablesMap.entrySet()){
            if(Objects.equals(table, entry.getValue())){
                binding.type.setText(entry.getKey());
            }
        }
        binding.noradId.setText(searchResults.get(0).getNoradId());
        binding.identifier.setText(searchResults.get(0).getInternationalIdentifier());
        Calendar epochDate = Utility.convertStringToCalendar(searchResults.get(0).getEpoch());
        binding.epoch.setText(Utility.dateTimeFormat.format(DateTime.getUTCTime(epochDate).getTime()));

        if(useDMS){
            binding.inclination.setText(new DMS(searchResults.get(0).getInclination()).getString(0));
            binding.ascnode.setText(new DMS(searchResults.get(0).getAscendingNode()).getString(0));
            binding.agrperigee.setText(new DMS(searchResults.get(0).getPerigeeLongitude()).getString(0));
            binding.meanAnomaly.setText(new DMS(searchResults.get(0).getMeanAnomaly()).getString(0));
        }else{
            binding.inclination.setText(searchResults.get(0).getInclination() + "°");
            binding.ascnode.setText(searchResults.get(0).getAscendingNode() + "°");
            binding.agrperigee.setText(searchResults.get(0).getPerigeeLongitude() + "°");
            binding.meanAnomaly.setText(searchResults.get(0).getMeanAnomaly() + "°");
        }

        binding.meanMotion.setText(String.valueOf(searchResults.get(0).getMeanMotion()));
        binding.eccentricity.setText(String.valueOf(searchResults.get(0).getEccentricity()));


        // Info field
        int latint = (int) (latitude * 1000);
        float lat = (float) latint / 1000;
        int lonint = (int) (longitude * 1000);
        float lon = (float) lonint / 1000;
        GregorianCalendar currentTime = new GregorianCalendar();
        binding.location.setText("Latitude: " + lat + ", Longitude: " + lon + "\n" + Utility.dateTimeFormatZoned.format(currentTime.getTime()));
        handler.postDelayed(runnable, 500);

    }



    private final Runnable runnable = new Runnable() {
        public void run() {
            if (!suspendUpdate) {
                // Info field
                int latint = (int) (latitude * 1000);
                float lat = (float) latint / 1000;
                int lonint = (int) (longitude * 1000);
                float lon = (float) lonint / 1000;
                GregorianCalendar currentTime = new GregorianCalendar();
                binding.location.setText("Latitude: " + lat + ", Longitude: " + lon + "\n" + Utility.dateTimeFormatZoned.format(currentTime.getTime()));
            }
            handler.postDelayed(this, 100);
        }
    };


    public void updatedDisplay(){
        Uri uri;
        String str = "";
        try {
            str = URLEncoder.encode(noradId, "utf-8");
        } catch (Exception ignored) {}
        uri = Uri.parse(SatellitesContentProvider.SEARCHTYPE_URI + str);
        searchResults = new ArrayList<>();
        String[] projection = {SatellitesTable.COLUMN_NAME, SatellitesTable.COLUMN_INTERNATIONALIDENTIFIER, SatellitesTable.COLUMN_EPOCH, SatellitesTable.COLUMN_MEANMOTION, SatellitesTable.COLUMN_ECCENTRICITY, SatellitesTable.COLUMN_INCLINATION, SatellitesTable.COLUMN_ASCENDINGNODE, SatellitesTable.COLUMN_PERIGEELONGITUDE, SatellitesTable.COLUMN_MEANANOMALY, SatellitesTable.COLUMN_EPHEMERIS_TYPE, SatellitesTable.COLUMN_CLASSIFICATION_TYPE, SatellitesTable.COLUMN_NORADID, SatellitesTable.COLUMN_EPOCHREVNUMBER, SatellitesTable.COLUMN_BSTAR, SatellitesTable.COLUMN_FIRSTDERIVATIVEMEANMOTION, SatellitesTable.COLUMN_SECONDDERIVATIVEMEANMOTION};
        SatellitesTable.setTable(table);
        Cursor cursor = requireActivity().getContentResolver().query(uri, projection, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_NAME));
                String identifier = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_INTERNATIONALIDENTIFIER));
                String epoch = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_EPOCH));
                double meanMotion = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_MEANMOTION)));
                double eccentricity = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_ECCENTRICITY)));
                double inclination = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_INCLINATION)));
                double ascNode = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_ASCENDINGNODE)));
                double peregee = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_PERIGEELONGITUDE)));
                double meanAnomaly = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_MEANANOMALY)));
                int ephemeis = Integer.parseInt(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_EPHEMERIS_TYPE)));
                String classification = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_CLASSIFICATION_TYPE));
                String noradID = cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_NORADID));
                double epochVNo = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_EPOCHREVNUMBER)));
                double bstar = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_BSTAR)));
                double dot = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_FIRSTDERIVATIVEMEANMOTION)));
                double dDot = Double.parseDouble(cursor.getString(cursor.getColumnIndexOrThrow(SatellitesTable.COLUMN_SECONDDERIVATIVEMEANMOTION)));

                searchResults.add(new SatelliteDetailsResult(name, identifier, epoch, meanMotion, eccentricity, inclination, ascNode, peregee, meanAnomaly, ephemeis, classification, noradID, epochVNo, bstar, dot, dDot));
            } while (cursor.moveToNext());
            cursor.close();
        }

    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        suspendUpdate = true;
        handler.removeCallbacks(runnable);
        binding = null;
    }
}