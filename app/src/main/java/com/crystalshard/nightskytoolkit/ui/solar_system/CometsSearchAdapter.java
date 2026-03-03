package com.crystalshard.nightskytoolkit.ui.solar_system;

import static android.content.Context.MODE_PRIVATE;

import android.app.Activity;
import android.util.Log;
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
import com.crystalshard.nightskytoolkit.data.CometSearchResult;
import com.crystalshard.nightskytoolkit.data.SatelliteSearchResult;
import java.util.ArrayList;

public class CometsSearchAdapter extends RecyclerView.Adapter<CometsSearchAdapter.MyViewHolder> {
    ArrayList<CometSearchResult> dm;
    Activity activity;

    public CometsSearchAdapter(Activity activity, ArrayList<CometSearchResult> dados) {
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

        CometSearchResult event = dm.get(position);
        String name2 = event.getName();
        holder.name.setText(name2);
        holder.noradId.setText(event.getType());
        holder.satellite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.getSharedPreferences("comet_info", MODE_PRIVATE).edit().putString("cometName", name2).apply();
                NavController navController = Navigation.findNavController(v);
                navController.navigate(R.id.action_nav_comets_search_to_nav_comet_details);
            }
        });

    }

    @Override
    public int getItemCount() {
        return dm.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{
        TextView name, noradId;
        LinearLayout satellite;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.name);
            noradId = itemView.findViewById(R.id.noradId);
            satellite = itemView.findViewById(R.id.satellite);

        }
    }

}
