package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.TableArrayItem;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.EclipseData;
import com.crystalshard.utils.Utility;

import java.util.List;

public class ShowersAdapter extends RecyclerView.Adapter<ShowersAdapter.MyViewHolder> {
    List<TableArrayItem> dm;

    public ShowersAdapter(List<TableArrayItem> dados) {
        this.dm = dados;

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.eventrow_shower, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        TableArrayItem event = dm.get(position);
        holder.name.setText(event.getText(0));
        holder.start.setText(event.getText(1));
        holder.peak.setText(event.getText(2));
        holder.end.setText(event.getText(3));
        holder.ra.setText(event.getText(4));
        holder.de.setText(event.getText(5));
        holder.zenith.setText(event.getText(6));
        holder.velocity.setText(event.getText(7));
        holder.moon.setText(event.getText(8));

    }

    @Override
    public int getItemCount() {
        return dm.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{
        TextView name, start, peak, end, ra, de, zenith, velocity, moon;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.name);
            start = itemView.findViewById(R.id.start);
            peak = itemView.findViewById(R.id.peak);
            end = itemView.findViewById(R.id.end);
            ra = itemView.findViewById(R.id.ra);
            de = itemView.findViewById(R.id.de);
            zenith = itemView.findViewById(R.id.zenith);
            velocity = itemView.findViewById(R.id.velocity);
            moon = itemView.findViewById(R.id.moon);

        }
    }

}
