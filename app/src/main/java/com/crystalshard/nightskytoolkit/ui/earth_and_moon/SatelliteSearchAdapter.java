package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.SatelliteSearchResult;
import java.util.ArrayList;
import java.util.Objects;

public class SatelliteSearchAdapter extends RecyclerView.Adapter<SatelliteSearchAdapter.MyViewHolder> {
    ArrayList<SatelliteSearchResult> dm;

    public SatelliteSearchAdapter(ArrayList<SatelliteSearchResult> dados) {
        this.dm = dados;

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
        holder.noradId.setText(event.getNoradId() + " " + event.getClassification());
        holder.satellite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(!Objects.equals(event.getTable(), "filler")){
                    Toast.makeText(v.getContext(), event.getTable(), Toast.LENGTH_SHORT).show();
                }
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
