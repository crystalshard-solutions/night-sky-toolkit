package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import static android.content.Context.MODE_PRIVATE;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.SatelliteSearchResult;
import com.crystalshard.nightskytoolkit.database.SatellitesTable;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.Map;

public class SatelliteSearchAdapter extends RecyclerView.Adapter<SatelliteSearchAdapter.MyViewHolder> {
    ArrayList<SatelliteSearchResult> dm;
    Activity activity;

    public SatelliteSearchAdapter(Activity activity, ArrayList<SatelliteSearchResult> dados) {
        this.dm = dados;
        this.activity = activity;

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.eventrow_satellite, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        SatelliteSearchResult event = dm.get(position);
        holder.name.setText(event.getName());
        String classification = event.getClassification();
        String key = SatellitesTable.tablesMap.entrySet().stream()
                .filter(entry -> classification.equals(entry.getValue()))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse("Não encontrado");
        holder.noradId.setText(event.getNoradId() + " "  + key);
        holder.satellite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.getSharedPreferences("satellite_info", MODE_PRIVATE).edit().putString("table", event.getTable()).apply();
                activity.getSharedPreferences("satellite_info", MODE_PRIVATE).edit().putString("noradId", event.getNoradId()).apply();
                NavController navController = Navigation.findNavController(v);
                navController.navigate(R.id.action_nav_satellites_search_to_nav_satellite_details);
            }
        });

    }

    @Override
    public int getItemCount() {
        return dm.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{
        TextView name, noradId;
        MaterialCardView satellite;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.name);
            noradId = itemView.findViewById(R.id.noradId);
            satellite = itemView.findViewById(R.id.satellite);

        }
    }

}
