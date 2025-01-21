package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.MoonListData;
import com.crystalshard.nightskytoolkit.data.SolarListData;
import com.crystalshard.tables.Constant;
import com.crystalshard.utils.DrawPhaseImageView;
import com.crystalshard.utils.Utility;

import java.util.List;

public class MoonCalendarAdapter extends RecyclerView.Adapter<MoonCalendarAdapter.MyViewHolder> {
    private final Context context;
    List<MoonListData> dm;
    double latitude;

    public MoonCalendarAdapter(Context context , List<MoonListData> dados, Double latitude) {
        this.context = context;
        this.dm = dados;
        this.latitude = latitude;

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.eventrow_lunar, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        DrawPhaseImageView moonImage = holder.moon;
        float density = context.getResources().getDisplayMetrics().density;
        int width = 70 * (int) density;

        moonImage.drawPhase = true;
        double sizeRatio = width / 200.0d;
        moonImage.radius = (int) Math.round(95.0d * sizeRatio);
        moonImage.centreX = width / 2;
        moonImage.centreY = width / 2;
        moonImage.phase = dm.get(position).phase;
        moonImage.darkLeft = dm.get(position).age < Constant.MOON_ORBITALPERIOD / 2.0d;
        if (latitude > 0.0d) {
            moonImage.darkLeft = !moonImage.darkLeft;
        }
        moonImage.invalidate();

        MoonListData event = dm.get(position);
        if(position < 9){
            holder.day.setText("0" + (position + 1));
        } else{
            holder.day.setText(String.valueOf(position + 1));
        }
        holder.row1.setText(context.getResources().getString(R.string.rise) + ": " + event.moonRise);
        holder.row2.setText(context.getResources().getString(R.string.set) + ": " + event.moonSet);
        holder.row3.setText(event.phaseText);

    }

    @Override
    public int getItemCount() {
        return dm.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{
        TextView day, row1, row2, row3;
        DrawPhaseImageView moon;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            day = itemView.findViewById(R.id.day);
            moon = itemView.findViewById(R.id.moon);
            row1 = itemView.findViewById(R.id.row1);
            row2 = itemView.findViewById(R.id.row2);
            row3 = itemView.findViewById(R.id.row3);
            Log.d("MyViewHolder", String.valueOf(moon));

        }
    }

}
